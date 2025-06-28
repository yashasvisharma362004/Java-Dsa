public class Constructor {
    public static void main(String args[]){
        Student s1 = new Student("Yashu");
        System.out.println(s1.name);
        s1.name = "Yashasvi";
        s1.rollno = 456;
        s1.password = "abcd";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;


        Student s2 = new Student(s1);
        s1.marks[2] = 95;
        s2.password = "xyz";//s2 ke ander sari properties aa gyi jo bhi s1 ki thi
        for(int i=0;i<3;i++){
            System.out.println(s2.marks[i]);//shallow copy ban rahi h jo changes karenge vo reflect ho rahe hai
        }
    }
    
}

class Student{
    String name;
    int rollno;
    String password;
    int marks[];
    //shallow copy constructor
    // Student(Student s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.rollno = s1.rollno;
    //     this.marks = s1.marks;
    // }

    //deep copy constructor
    Student(Student s1){
        marks = new int[3];
        this.name = name;
        this.rollno = s1.rollno;
        for(int i=0;i<marks.length;i++){
           this.marks[i] = s1.marks[i]; 
        }
    }


    //constructor is used for initialize objects
    Student(String name){//parameterized constructor
        this.name = name;// name ki suruwati value assign kar di maine
        //System.out.println("constructor is called");
    }
    Student(){
        //default constructor
    }

    // ek se jyda bhi constructor bna skte hai
    Student(int roll){
        this.rollno = roll;
    }
    //this is called my constructor overloading
    //cpp ke ander copy constructor bna hua milta h java k ander aisa nhi hota hme khud bnana padta h
}
