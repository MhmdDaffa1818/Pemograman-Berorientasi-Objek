package soal1;
class Manager extends Employee {
    String departemen;

    public Manager(String nama, double gaji, String departemen) {
        super(nama,"Manager", gaji);
        this.departemen = departemen;
    }

    public void tampilkanDepartemen() {
        System.out.println("Departemen: " + departemen);
    }
}
