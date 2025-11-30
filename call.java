class call {
    String name;
    float age;
    String course;
    
    Student() {
        this("Unknown", 0.0, "Unknown");
        System.out.println("No Arguement Constructor!!");
    }
    Student(String nam, float age) {
        this(nam, ag,cors1:"Engineering");
        System.out.println("2 Arg Constructor!!");
    }
    Student(String nam1, float ag1, string cors1){
        this.name = nam1;
        this.age = ag1;
        this.course = cors1;
    }
    System.out.println("All Arg Constructor!!");
}
