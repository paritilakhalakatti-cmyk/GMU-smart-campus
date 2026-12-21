package com.gmu.smartcampus;

import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.*;
import android.widget.*;
import android.text.TextWatcher;
import android.text.Editable;
import java.util.*;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(18, 19, 22);
    private static final int PANEL = Color.rgb(34, 35, 39);
    private static final int COPPER = Color.rgb(198, 132, 75);
    private static final int WHITE = Color.rgb(245, 242, 237);
    LinearLayout mainLayout;
    ArrayList<Student> students = new ArrayList<>();

    static class Student {
        String name, usn, department;
        int attendance, marks;
        Student(String n, String u, String d, int a, int m) {
            name=n; usn=u; department=d; attendance=a; marks=m;
        }
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        generateStudents();
        dashboard();
    }

    void generateStudents() {
        String[] departments={"CSE","ECE","EEE","ISE","AIML","ME"};
        for(int i=1;i<=4000;i++) {
            String usn=String.format(Locale.US,"GMU26%04d",i);
            students.add(new Student("Student "+i,usn,
                departments[(i-1)%departments.length],
                60+(i%41),40+(i%61)));
        }
    }

    TextView text(String value,int size) {
        TextView t=new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(WHITE);
        t.setPadding(12,10,12,10);
        return t;
    }

    Button button(String value) {
        Button b=new Button(this); b.setText(value);
        b.setTextColor(WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(COPPER));
        return b;
    }

    void setup(String title) {
        ScrollView scroll=new ScrollView(this);
        mainLayout=new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(14,14,14,24);
        mainLayout.setBackgroundColor(BG);
        scroll.addView(mainLayout); setContentView(scroll);
        TextView heading=text("GM UNIVERSITY\n"+title,23);
        heading.setTextColor(COPPER); heading.setTypeface(null,Typeface.BOLD);
        heading.setGravity(Gravity.CENTER); heading.setPadding(12,20,12,20);
        mainLayout.addView(heading);
        Button back=button("← Dashboard");
        back.setOnClickListener(v->dashboard());
        mainLayout.addView(back);
    }

    void addCard(String value) {
        TextView t=text(value,16); t.setBackgroundColor(PANEL);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,6,0,6); mainLayout.addView(t,p);
    }

    void addMenu(String title, Runnable action) {
        Button b=button(title); mainLayout.addView(b);
        b.setOnClickListener(v->action.run());
    }

    void dashboard() {
        setup("SMART CAMPUS MANAGEMENT");
        addCard("Welcome to GM University");
        addCard("Total Students: "+students.size());
        addMenu("Student Management",this::studentPage);
        addMenu("Attendance Dashboard",this::attendancePage);
        addMenu("Parent Dashboard",this::parentDashboard);
        addMenu("Faculty Management",()->module("Faculty Management",
            "Faculty profiles, departments, office hours and communication."));
        addMenu("Smart Library & Academic Resources",()->module("Smart Library",
            "Digital notes, PDFs, books, issue records and resource repository."));
        addMenu("Events and Hackathons",()->module("Events and Hackathons",
            "Event calendar, registrations, workshops, seminars and hackathons."));
        addMenu("Placement Management",()->module("Placement Management",
            "Placement notices, eligible drives, applications and training."));
        addMenu("Campus and Bus Routes",()->module("Campus and Bus Routes",
            "Campus locations, bus routes and transport notices."));
        addMenu("Timetable & Exam Seating",()->module("Timetable and Exams",
            "Timetable planning, exam schedule and seating arrangement. Conflict detection requires configured scheduling data."));
        addMenu("Elective Allocation",()->module("Elective Allocation",
            "Student preferences, CGPA-based allocation and waitlist workflow."));
        addMenu("Complaints & Maintenance Tickets",()->module("Maintenance",
            "Register complaints, set priority, assign technician, track SLA and ticket status."));
        addMenu("Preventive Maintenance & Inventory",()->module("Inventory",
            "Maintenance schedules, stock records and reorder alerts."));
        addMenu("Lost and Found",()->module("Lost and Found",
            "Report lost or found campus items and track claims."));
        addMenu("Communication & Emergency Alerts",()->module("Communication",
            "Campus notices, emergency broadcasts, discussion forums and calendar."));
        addMenu("Fees, Canteen & Event Payments",()->module("Payments",
            "Payment screens and transaction history. A live gateway needs provider credentials and integration."));
        addMenu("Analytics & Reports",()->module("Analytics",
            "Campus summaries and report planning. PDF/Excel export can be added in a connected build."));
        addMenu("Multi-campus & Audit",()->module("Administration",
            "Campus configuration, role-based access and audit trail."));
    }

    void studentPage() {
        setup("STUDENT MANAGEMENT");
        EditText search=new EditText(this); search.setSingleLine(true);
        search.setHint("Search student or USN"); mainLayout.addView(search);
        Button add=button("Add New Student"); mainLayout.addView(add);
        add.setOnClickListener(v->addStudentDialog());
        LinearLayout results=new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL); mainLayout.addView(results);
        Runnable display=()->{
            results.removeAllViews();
            String q=search.getText().toString().toLowerCase(Locale.ROOT);
            int shown=0;
            for(Student s:students) if(s.name.toLowerCase(Locale.ROOT).contains(q)
                ||s.usn.toLowerCase(Locale.ROOT).contains(q)) {
                TextView row=text(s.name+"\nUSN: "+s.usn+"\nDepartment: "+s.department
                    +"\nAttendance: "+s.attendance+"% | Marks: "+s.marks,14);
                row.setBackgroundColor(PANEL); results.addView(row);
                if(++shown>=100) break;
            }
            if(shown==0) results.addView(text("No student found.",14));
        };
        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int st,int c,int a){}
            public void onTextChanged(CharSequence s,int st,int before,int count){display.run();}
            public void afterTextChanged(Editable e){}
        });
        display.run();
    }

    void addStudentDialog() {
        LinearLayout form=new LinearLayout(this); form.setOrientation(LinearLayout.VERTICAL);
        EditText name=new EditText(this); name.setHint("Student name");
        EditText usn=new EditText(this); usn.setHint("Student USN");
        EditText dept=new EditText(this); dept.setHint("Department");
        form.addView(name); form.addView(usn); form.addView(dept);
        new AlertDialog.Builder(this).setTitle("Add Student").setView(form)
            .setPositiveButton("Save",(d,w)->{
                String n=name.getText().toString().trim(), u=usn.getText().toString().trim(),
                    dp=dept.getText().toString().trim();
                if(n.isEmpty()||u.isEmpty()||dp.isEmpty()) {
                    Toast.makeText(this,"Enter all details",Toast.LENGTH_SHORT).show(); return;
                }
                for(Student s:students) if(s.usn.equalsIgnoreCase(u)) {
                    Toast.makeText(this,"USN already exists",Toast.LENGTH_SHORT).show(); return;
                }
                students.add(new Student(n,u,dp,0,0));
                Toast.makeText(this,"Student added",Toast.LENGTH_SHORT).show(); studentPage();
            }).setNegativeButton("Cancel",null).show();
    }

    void attendancePage() {
        setup("ATTENDANCE DASHBOARD");
        int low=0,sum=0;
        for(Student s:students){sum+=s.attendance;if(s.attendance<75)low++;}
        addCard("Total Students: "+students.size());
        addCard("Attendance >= 75%: "+(students.size()-low));
        addCard("Attendance below 75%: "+low);
        addCard("Average Attendance: "+(sum/students.size())+"%");
        addMenu("View Low Attendance Students",()->{
            setup("LOW ATTENDANCE STUDENTS");
            for(Student s:students) if(s.attendance<75)
                addCard(s.name+" | "+s.usn+" | "+s.attendance+"%");
        });
    }

    void parentDashboard() {
        setup("PARENT DASHBOARD");
        addCard("Parent portal – sample demonstration");
        EditText usn=new EditText(this); usn.setHint("Enter student USN (e.g. GMU260001)");
        usn.setSingleLine(true); mainLayout.addView(usn);
        addMenu("View Student Details",()->{
            String key=usn.getText().toString().trim();
            Student found=null;
            for(Student s:students) if(s.usn.equalsIgnoreCase(key)){found=s;break;}
            if(found==null){Toast.makeText(this,"Student not found",Toast.LENGTH_SHORT).show();return;}
            setup("PARENT – STUDENT OVERVIEW");
            addCard("Student: "+found.name);
            addCard("USN: "+found.usn);
            addCard("Department: "+found.department);
            addCard("Attendance: "+found.attendance+"%");
            addCard("Academic marks: "+found.marks);
            addCard(found.attendance<75?"Attendance alert: below 75%":"Attendance status: satisfactory");
            addCard("Assignments, fees and messages: connect institutional data to enable live records.");
        });
    }

    void module(String name,String description) {
        setup(name); addCard(description);
        addCard("Demo module: persistent records and external integrations are not connected yet.");
    }
}
