package day06;

public class Application {
    private long id;
    private Applicant applicant;
    private Service service;
    private String status = "NEW";

    public Application (long id, Applicant applicant, Service service){
        setId(id);
        setApplicant(applicant);
        setService(service);
    }

    public void setApplicant(Applicant applicant){
        if (applicant == null) {
            throw new IllegalArgumentException("Заявитель не может быть пустым");
        }
        this.applicant = applicant;
    }

    public void setId(long id){
        this.id = id;
    }

    public void setService(Service service){
        if (service == null) {
            throw new IllegalArgumentException("Название услуги не может быть пустым");
        }
        this.service = service;
    }

    public long getId() {
        return id;
    }

    public Applicant getApplicant() {
        return applicant;
    }

    public Service getService() {
        return service;
    }

    public String getInfo() {
        return "Заявка №" + id + ": " + service.getName() + "-" + applicant.getFullName() + "- статус " + status;
    }
}
