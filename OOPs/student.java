public class student {
    public static class Students{
         private String name;
        private int rno;
        int marks;

        Students(String name,int rno,int marks){
            this.name = name;
            this.rno = rno;
            this.marks = marks;
        }

        public String getname(){
            return name;
        }

        public int getrno(){
            return rno; 
        }

        public void setrno(int rno){
            this.rno = rno;
        }
    }
   
    public static void main(String[] args) {
       Students s1 = new Students("varun",50,12);
        s1.name = "Yashasvi";
        s1.marks = 97;
        s1.setrno(12);
        System.out.println(s1.getname());
        System.out.println(s1.rno);
    }
}
