package rc.presentation;

import rc.business.CustomerBusiness;
import rc.entity.Customer;

import java.util.Scanner;

public class CustomerManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerBusiness business = CustomerBusiness.getInstance();

        while(true){
            try{
                System.out.println("\n*************QUẢN LÝ KHÁCH HÀNG*************");
                System.out.println("1.Hiển thị danh sách toàn bộ khách hàng");
                System.out.println("2.Thêm mới khách hàng");
                System.out.println("3.Cập nhật thông tin khách hàng theo mã");
                System.out.println("4.Xóa khách hàng theo mã");
                System.out.println("5.Tìm kiếm khách hàng theo tên");
                System.out.println("6.Lọc khách hàng theo loại");
                System.out.println("7.Sắp xếp khách hàng theo tên tăng dần");
                System.out.println("8.Thoát");
                System.out.println("Lựa chọn của bạn: ");

                int choice = Integer.parseInt(sc.nextLine());
                switch(choice){
                    case 1 -> {
                        business.displayAll();
                    }
                    case 2 -> {
                        Customer c = new Customer();
                        c.inputData(sc);
                        business.addCustomer(c);
                    }
                    case 3 -> {
                        System.out.print("Nhập mã cần cập nhật: ");
                        business.updateCustomer(sc.nextLine());
                    }
                    case 4 -> {
                        System.out.print("Nhập mã cần xóa: ");
                        business.deleteCustomer(sc.nextLine());
                    }
                    case 5 -> {
                        System.out.print("Nhập tên tìm kiếm: ");
                        business.seachByName(sc.nextLine());
                    }
                    case 6 -> {
                        System.out.print("Chọn loại khách hàng(Cá nhân/Doanh nghiệp/Ưu đãi): ");
                        business.filterByType(sc.nextLine());
                    }
                    case 7 -> {
                        business.sortByName();
                    }
                    case 8 -> {
                        System.exit(0);
                    }
                    default -> {
                        System.out.println("Chọn từ 1 - 8");
                    }

                }
            } catch(Exception e){
                System.out.println("Đã xảy ra lỗi!");
            }
        }
    }
}
