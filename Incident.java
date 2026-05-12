public class Incident {
    private int year;
    private String victim;
    private int terrorLevel;

    public int getTerrorLevel() {
        return terrorLevel;
    }

    public int getYear() {
        return year;
    }

    public String getVictim() {
        return victim;
    }

    public Incident(int year, String victim, int terrorLevel) {
        this.year = year;
        this.victim = victim;
        this.terrorLevel = terrorLevel;
    }


    @Override
    public String toString() {
        return String.format("%d-%s (Nivel de Terror:%d)", getYear(), getVictim(), getTerrorLevel());
    }
}
