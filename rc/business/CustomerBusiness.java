package rc.business;

import rc.entity.Customer;

import java.util.*;

public class CustomerBusiness {
    private static CustomerBusiness instance;
    private List<Customer> list = new ArrayList<>();
    private CustomerBusiness(){}

    public static CustomerBusiness getInstance(){
            if(instance == null) {
                instance = new CustomerBusiness();
            }
                return instance;
    }

    public void displayAll() {
        if (list.isEmpty()) {
            System.err.println("Danh sách trống");
            return;
        }
        list.forEach(Customer::displayData);
    }

    public void addCustomer(Customer c){
        boolean exits = list.stream().anyMatch(item -> item.getCustomerId().equals(c.getCustomerId()) || item.getEmail().equals(c.getEmail()));
        if(exits){
            System.out.println("Mã khách hàng đã tồn tại");
        }else{
            list.add(c);
            System.out.println("Thêm thành công!");
        }

    }

    public void updateCustomer(String id){
    }

    public void deleteCustomer (String id){
        boolean removed = list.removeIf(c -> c.getCustomerId().equals(id));
        if(!removed){
            System.out.println("Mã khách hàng không tồn tại");
        }else{
            System.out.println("Xóa thành công");
        }
    }

    public void seachByName(String s) {

    }

    public void sortByName() {
        list.sort(Comparator.comparing(Customer::getCustomerName));
        System.out.println("Đã sắp xếp theo tên!");
    }

    public void filterByType(String type) {
        list.stream().filter(c -> c.getCustomerType().equals(type)).forEach(Customer::displayData);
    }
}
