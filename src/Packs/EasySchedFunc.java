package Packs;

abstract class EasySchedFunc {
    public abstract void initialize();
}

class Task {
    private String name;
    private String time;
    private int day;
    

    public Task(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getDay() {
        return this.day;
    }
    public void setDay(int day) {
        this.day = day;
    }
    
    
    
}


