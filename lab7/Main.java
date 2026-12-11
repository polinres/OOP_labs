import java.util.Objects;

public class Book{
    private String title;
    private int year;

    public Book(){
        this.title = "Без названия";
        this.year = 2000;
    }

    public Book(String title, int year){
        setTitle(title);
        setYear(year);
    }

    public String getTitle(){
        return title;
    }

    public final void setTitle(String title){
        if (title != null && !title.trim().isEmpty()){
            this.title = title.trim();
        } else{
            this.title = "Без названия";
        }
    }

    public int getYear(){
        return year;
    }

    public final void setYear(int year){
        int currentYear = java.time.Year.now().getValue();
        if (year >= 1450 && year <= currentYear + 1){
            this.year = year;
        } else{
            System.out.println("Предупреждение: некорректный год (" + year + "). Установлен год по умолчанию: 2000");
            this.year = 2000;
        }
    }

    public String formatInfo(){
        return "Наименование: \"" + title + "\", год издания: " + year;
    }

    @Override
    public String toString(){
        return formatInfo();
    }

    @Override 
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return year == book.year && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode(){
        return Objects.hash(title, year);
    }
}