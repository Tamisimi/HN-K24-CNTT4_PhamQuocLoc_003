package rc.entity;

import java.time.LocalDate;
import java.util.Scanner;

public class Customer {
    private String customerId;
    private String customerName;
    private String email;
    private String phone;
    private String customerType;
    private LocalDate registrationDate;

    public Customer(){

    }

    public Customer(String customerId, String customerName, String email,String phone, String customerType, LocalDate registrationDate ){
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerType = customerType;
        this.email = email;
        this.phone = phone;
        this.registrationDate = registrationDate;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void inputData(Scanner scanner){
        System.out.print("Nhập mã khách hàng(Cxxx): ");
        this.customerId = scanner.nextLine();

        System.out.print("Nhập tên khách hàng: ");
        this.customerName = scanner.nextLine();

        while(true){
            System.out.print("Nhập email khách hàng: ");
            String emailInput = scanner.nextLine();
            if(emailInput.contains("@") && emailInput.contains(".")){
                this.email = emailInput;
                break;
            }
            System.out.println("Email không hợp lệ");
        }

        while(true){
            System.out.print("Nhập số điện thoại: ");
            String phoneInput = scanner.nextLine();
            if(phoneInput.startsWith("0") && phoneInput.length() == 10 || phoneInput.length() == 11){
                this.phone = phoneInput;
                break;
            }
            System.out.println("Phải có 10-11 chữ số");
        }

        System.out.print("Nhập loại khách hàng(Cá nhân/Doanh nghiệp/Ưu đãi): ");
        this.customerType = scanner.nextLine();

        while(true){
            try {
                System.out.print("Ngày đăng ký(yyyy-mm-dd):");
                LocalDate date = LocalDate.parse(scanner.nextLine());
                if(date.isAfter(LocalDate.now())){
                    throw new Exception();
                }
                this.registrationDate = date;
                break;
            }catch(Exception e){
                System.out.println("Ngày không hợp lệ");
            }
        }
    }

    public void displayData(){
        System.out.println("ID: " + customerId +"| Name: "+ customerName + "| Email: "+ email +"| Phone: " + phone +"| Type: "+ customerType +"| Date: " + registrationDate);
    }
}
