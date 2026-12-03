import dao.*;
import model.*;
import util.Validation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    private static CustomerDAO customerDAO = new CustomerDAO();
    private static AdminDAO adminDAO = new AdminDAO();
    private static TankerDAO tankerDAO = new TankerDAO();
    private static BookingDAO bookingDAO = new BookingDAO();
    private static DeliveryDAO deliveryDAO = new DeliveryDAO();
    private static PaymentDAO paymentDAO = new PaymentDAO();
    private static CancellationDAO cancellationDAO = new CancellationDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("      WATER TANKER BOOKING SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Admin Login");
            System.out.println("2. User Registration");
            System.out.println("3. User Login");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1":
                        adminLogin();
                        break;
                    case "2":
                        registerCustomer();
                        break;
                    case "3":
                        customerLogin();
                        break;
                    case "4":
                        System.out.println("Thank you for using the system.");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
    }

    private static void adminLogin() {
        System.out.println("\n--- Admin Login ---");
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        Admin admin = adminDAO.login(email, password);
        if (admin != null) {
            System.out.println("Login successful. Welcome " + admin.getName());
            adminMenu();
        } else {
            System.out.println("Invalid admin email or password.");
        }
    }

    private static void registerCustomer() {
        System.out.println("\n--- User Registration ---");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        System.out.print("Mobile (10 digits): ");
        String mobile = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();

        if (Validation.isEmpty(name) || Validation.isEmpty(email) ||
            Validation.isEmpty(password) || Validation.isEmpty(address)) {
            System.out.println("Please fill all fields.");
            return;
        }

        if (!Validation.isValidMobile(mobile)) {
            System.out.println("Mobile number must contain exactly 10 digits.");
            return;
        }

        if (customerDAO.emailExists(email)) {
            System.out.println("Email already registered. Please use another email.");
            return;
        }

        Customer c = new Customer(name, email, password, mobile, address);
        if (customerDAO.register(c))
            System.out.println("Registration successful.");
        else
            System.out.println("Registration failed.");
    }

    private static void customerLogin() {
        System.out.println("\n--- User Login ---");
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        Customer customer = customerDAO.login(email, password);
        if (customer != null) {
            System.out.println("Login successful. Welcome " + customer.getName());
            customerMenu(customer);
        } else {
            System.out.println("Invalid email or password.");
        }
    }

    // ==================== ADMIN MENU ====================

    private static void adminMenu() {
        while (true) {
            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Customer Management");
            System.out.println("2. Tanker Management");
            System.out.println("3. Booking Management");
            System.out.println("4. Delivery Management");
            System.out.println("5. Payment Management");
            System.out.println("6. Cancellation and Refund Management");
            System.out.println("7. Reports and Search");
            System.out.println("8. Logout");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": customerManagement(); break;
                case "2": tankerManagement(); break;
                case "3": bookingManagement(); break;
                case "4": deliveryManagement(); break;
                case "5": paymentManagement(); break;
                case "6": cancellationManagement(); break;
                case "7": reportsAndSearch(); break;
                case "8":
                    System.out.println("Admin logged out.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void customerManagement() {
        while (true) {
            System.out.println("\n--- Customer Management ---");
            System.out.println("1. View Customers");
            System.out.println("2. Search Customer");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                displayCustomers(customerDAO.getAllCustomers());
            } else if (choice.equals("2")) {
                System.out.print("Enter name/email/mobile keyword: ");
                displayCustomers(customerDAO.searchCustomers(sc.nextLine()));
            } else if (choice.equals("3")) {
                updateCustomerByAdmin();
            } else if (choice.equals("4")) {
                System.out.print("Customer ID: ");
                int id = readInt();
                System.out.println(customerDAO.delete(id) ? "Customer deleted." : "Customer not found.");
            } else if (choice.equals("5")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void updateCustomerByAdmin() {
        System.out.print("Customer ID: ");
        int id = readInt();
        System.out.print("New name: ");
        String name = sc.nextLine();
        System.out.print("New mobile: ");
        String mobile = sc.nextLine();
        System.out.print("New address: ");
        String address = sc.nextLine();

        if (!Validation.isValidMobile(mobile)) {
            System.out.println("Mobile must contain exactly 10 digits.");
            return;
        }

        Customer c = new Customer(id, name, "", "", mobile, address);
        System.out.println(customerDAO.update(c) ? "Customer updated." : "Customer not found.");
    }

    private static void tankerManagement() {
        while (true) {
            System.out.println("\n--- Tanker Management ---");
            System.out.println("1. Add Tanker");
            System.out.println("2. View Tankers");
            System.out.println("3. Update Tanker");
            System.out.println("4. Delete Tanker");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                addTanker();
            } else if (choice.equals("2")) {
                displayTankers(tankerDAO.getAll());
            } else if (choice.equals("3")) {
                updateTanker();
            } else if (choice.equals("4")) {
                System.out.print("Tanker ID: ");
                int id = readInt();
                System.out.println(tankerDAO.delete(id) ? "Tanker deleted." : "Tanker not found.");
            } else if (choice.equals("5")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addTanker() {
        System.out.print("Tanker number: ");
        String number = sc.nextLine();
        System.out.print("Capacity (litres): ");
        double capacity = readDouble();
        System.out.print("Tanker type: ");
        String type = sc.nextLine();
        System.out.print("Price: ");
        double price = readDouble();

        Tanker t = new Tanker(number, capacity, type, price, "Available");
        System.out.println(tankerDAO.add(t) ? "Tanker added." : "Could not add tanker.");
    }

    private static void updateTanker() {
        System.out.print("Tanker ID: ");
        int id = readInt();
        System.out.print("Tanker number: ");
        String number = sc.nextLine();
        System.out.print("Capacity: ");
        double capacity = readDouble();
        System.out.print("Type: ");
        String type = sc.nextLine();
        System.out.print("Price: ");
        double price = readDouble();
        System.out.print("Status (Available/Booked/Maintenance): ");
        String status = sc.nextLine();

        Tanker t = new Tanker(id, number, capacity, type, price, status);
        System.out.println(tankerDAO.update(t) ? "Tanker updated." : "Tanker not found.");
    }

    private static void bookingManagement() {
        while (true) {
            System.out.println("\n--- Booking Management ---");
            System.out.println("1. View All Bookings");
            System.out.println("2. Update Booking Status");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                displayBookings(bookingDAO.getAll());
            } else if (choice.equals("2")) {
                System.out.print("Booking ID: ");
                int id = readInt();
                System.out.print("New status (Pending/Confirmed/Cancelled/Completed): ");
                String status = sc.nextLine();
                System.out.println(bookingDAO.updateStatus(id, status) ? "Booking status updated." : "Booking not found.");
            } else if (choice.equals("3")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void deliveryManagement() {
        while (true) {
            System.out.println("\n--- Delivery Management ---");
            System.out.println("1. Assign/Update Driver");
            System.out.println("2. View Deliveries");
            System.out.println("3. Update Delivery Status");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                System.out.print("Booking ID: ");
                int bookingId = readInt();
                System.out.print("Driver name: ");
                String name = sc.nextLine();
                System.out.print("Driver mobile: ");
                String mobile = sc.nextLine();
                if (!Validation.isValidMobile(mobile)) {
                    System.out.println("Driver mobile must contain exactly 10 digits.");
                    continue;
                }
                Delivery d = new Delivery(bookingId, name, mobile, "Assigned");
                System.out.println(deliveryDAO.saveOrUpdate(d) ? "Driver assigned/updated." : "Operation failed.");
            } else if (choice.equals("2")) {
                displayDeliveries(deliveryDAO.getAll());
            } else if (choice.equals("3")) {
                System.out.print("Booking ID: ");
                int bookingId = readInt();
                System.out.print("Delivery status (Assigned/Out for Delivery/Delivered): ");
                String status = sc.nextLine();
                System.out.println(deliveryDAO.updateStatus(bookingId, status) ? "Delivery status updated." : "Delivery not found.");
            } else if (choice.equals("4")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void paymentManagement() {
        while (true) {
            System.out.println("\n--- Payment Management ---");
            System.out.println("1. View Payments");
            System.out.println("2. Update Payment Status");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                displayPayments(paymentDAO.getAll());
            } else if (choice.equals("2")) {
                System.out.print("Payment ID: ");
                int id = readInt();
                System.out.print("Status (Pending/Paid/Failed/Refunded): ");
                String status = sc.nextLine();
                System.out.println(paymentDAO.updateStatus(id, status) ? "Payment status updated." : "Payment not found.");
            } else if (choice.equals("3")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void cancellationManagement() {
        while (true) {
            System.out.println("\n--- Cancellation and Refund Management ---");
            System.out.println("1. View Cancellation Requests");
            System.out.println("2. Update Refund Status");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                displayCancellations(cancellationDAO.getAll());
            } else if (choice.equals("2")) {
                System.out.print("Cancellation ID: ");
                int id = readInt();
                System.out.print("Refund status (Pending/Approved/Processed/Rejected): ");
                String status = sc.nextLine();
                System.out.println(cancellationDAO.updateRefundStatus(id, status) ? "Refund status updated." : "Request not found.");
            } else if (choice.equals("3")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void reportsAndSearch() {
        while (true) {
            System.out.println("\n--- Reports and Search ---");
            System.out.println("1. Booking Report");
            System.out.println("2. Customer Records");
            System.out.println("3. Available Tankers");
            System.out.println("4. Payment Report");
            System.out.println("5. Search Customer");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                displayBookings(bookingDAO.getAll());
            } else if (choice.equals("2")) {
                displayCustomers(customerDAO.getAllCustomers());
            } else if (choice.equals("3")) {
                displayTankers(tankerDAO.getAvailable());
            } else if (choice.equals("4")) {
                displayPayments(paymentDAO.getAll());
            } else if (choice.equals("5")) {
                System.out.print("Search keyword: ");
                displayCustomers(customerDAO.searchCustomers(sc.nextLine()));
            } else if (choice.equals("6")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // ==================== CUSTOMER MENU ====================

    private static void customerMenu(Customer customer) {
        while (true) {
            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. View Available Tankers");
            System.out.println("2. Book a Tanker");
            System.out.println("3. View My Bookings");
            System.out.println("4. Check Delivery Status");
            System.out.println("5. Make Payment");
            System.out.println("6. View Payment History");
            System.out.println("7. Cancel Booking and Check Refund Status");
            System.out.println("8. Update Profile and Address");
            System.out.println("9. Logout");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": displayTankers(tankerDAO.getAvailable()); break;
                case "2": bookTanker(customer); break;
                case "3": displayBookings(bookingDAO.getByCustomer(customer.getCustomerId())); break;
                case "4": checkDeliveryStatus(customer); break;
                case "5": makePayment(customer); break;
                case "6": displayPayments(paymentDAO.getByCustomer(customer.getCustomerId())); break;
                case "7": cancelBooking(customer); break;
                case "8": updateProfile(customer); break;
                case "9":
                    System.out.println("Logged out.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void bookTanker(Customer customer) {
        ArrayList<Tanker> available = tankerDAO.getAvailable();
        displayTankers(available);

        if (available.isEmpty()) {
            System.out.println("No tankers available.");
            return;
        }

        System.out.print("Enter tanker ID: ");
        int tankerId = readInt();
        Tanker tanker = tankerDAO.getById(tankerId);

        if (tanker == null || !"Available".equalsIgnoreCase(tanker.getStatus())) {
            System.out.println("Tanker is not available.");
            return;
        }

        System.out.print("Delivery address (press Enter to use profile address): ");
        String address = sc.nextLine();
        if (address.trim().isEmpty()) address = customer.getAddress();

        Booking b = new Booking(customer.getCustomerId(), tankerId,
                LocalDate.now().toString(), address, tanker.getPrice(), "Pending");

        if (bookingDAO.add(b)) {
            tankerDAO.updateStatus(tankerId, "Booked");
            System.out.println("Booking successful. Booking ID will be shown in My Bookings.");
        } else {
            System.out.println("Booking failed.");
        }
    }

    private static void checkDeliveryStatus(Customer customer) {
        displayBookings(bookingDAO.getByCustomer(customer.getCustomerId()));
        System.out.print("Enter Booking ID: ");
        int bookingId = readInt();
        Booking b = bookingDAO.getById(bookingId);

        if (b == null || b.getCustomerId() != customer.getCustomerId()) {
            System.out.println("Booking not found.");
            return;
        }

        Delivery d = deliveryDAO.getByBooking(bookingId);
        if (d == null) {
            System.out.println("Driver has not been assigned yet.");
        } else {
            System.out.println("Driver: " + d.getDriverName());
            System.out.println("Driver Mobile: " + d.getDriverMobile());
            System.out.println("Delivery Status: " + d.getDeliveryStatus());
        }
    }

    private static void makePayment(Customer customer) {
        displayBookings(bookingDAO.getByCustomer(customer.getCustomerId()));
        System.out.print("Enter Booking ID: ");
        int bookingId = readInt();
        Booking b = bookingDAO.getById(bookingId);

        if (b == null || b.getCustomerId() != customer.getCustomerId()) {
            System.out.println("Booking not found.");
            return;
        }

        Payment old = paymentDAO.getByBooking(bookingId);
        if (old != null && "Paid".equalsIgnoreCase(old.getPaymentStatus())) {
            System.out.println("Payment is already marked as paid.");
            return;
        }

        System.out.println("Amount: " + b.getAmount());
        System.out.print("Payment method (Cash/UPI/Card): ");
        String method = sc.nextLine();

        Payment p = new Payment(bookingId, b.getAmount(),
                LocalDate.now().toString(), method, "Pending");

        if (paymentDAO.add(p)) {
            System.out.println("Payment recorded as Pending. Admin can update it to Paid.");
        } else {
            System.out.println("Payment failed.");
        }
    }

    private static void cancelBooking(Customer customer) {
        displayBookings(bookingDAO.getByCustomer(customer.getCustomerId()));
        System.out.print("Enter Booking ID: ");
        int bookingId = readInt();
        Booking b = bookingDAO.getById(bookingId);

        if (b == null || b.getCustomerId() != customer.getCustomerId()) {
            System.out.println("Booking not found.");
            return;
        }

        if ("Cancelled".equalsIgnoreCase(b.getStatus())) {
            System.out.println("Booking is already cancelled.");
            return;
        }

        System.out.print("Reason for cancellation: ");
        String reason = sc.nextLine();

        CancellationRefund c = new CancellationRefund(
                bookingId, reason, LocalDate.now().toString(),
                b.getAmount(), "Pending");

        if (cancellationDAO.add(c)) {
            bookingDAO.updateStatus(bookingId, "Cancelled");
            tankerDAO.updateStatus(b.getTankerId(), "Available");
            System.out.println("Cancellation request submitted.");
        } else {
            System.out.println("Cancellation failed.");
        }

        System.out.println("\n--- My Refund Requests ---");
        displayCancellations(cancellationDAO.getByCustomer(customer.getCustomerId()));
    }

    private static void updateProfile(Customer customer) {
        System.out.println("\n--- Update Profile ---");
        System.out.print("New name: ");
        String name = sc.nextLine();
        System.out.print("New mobile: ");
        String mobile = sc.nextLine();
        System.out.print("New address: ");
        String address = sc.nextLine();

        if (!Validation.isValidMobile(mobile)) {
            System.out.println("Mobile must contain exactly 10 digits.");
            return;
        }

        customer.setName(name);
        customer.setMobile(mobile);
        customer.setAddress(address);

        if (customerDAO.update(customer))
            System.out.println("Profile updated.");
        else
            System.out.println("Profile update failed.");
    }

    // ==================== DISPLAY METHODS ====================

    private static void displayCustomers(ArrayList<Customer> list) {
        System.out.println("\nID | Name | Email | Mobile | Address");
        System.out.println("----------------------------------------------");
        for (Customer c : list) {
            System.out.println(c.getCustomerId() + " | " + c.getName() + " | " +
                    c.getEmail() + " | " + c.getMobile() + " | " + c.getAddress());
        }
        if (list.isEmpty()) System.out.println("No records found.");
    }

    private static void displayTankers(ArrayList<Tanker> list) {
        System.out.println("\nID | Number | Capacity | Type | Price | Status");
        System.out.println("----------------------------------------------");
        for (Tanker t : list) {
            System.out.println(t.getTankerId() + " | " + t.getTankerNumber() + " | " +
                    t.getCapacity() + " L | " + t.getTankerType() + " | Rs." +
                    t.getPrice() + " | " + t.getStatus());
        }
        if (list.isEmpty()) System.out.println("No records found.");
    }

    private static void displayBookings(ArrayList<Booking> list) {
        System.out.println("\nBooking ID | Customer ID | Tanker ID | Date | Amount | Status | Address");
        System.out.println("---------------------------------------------------------------------");
        for (Booking b : list) {
            System.out.println(b.getBookingId() + " | " + b.getCustomerId() + " | " +
                    b.getTankerId() + " | " + b.getBookingDate() + " | Rs." +
                    b.getAmount() + " | " + b.getStatus() + " | " + b.getDeliveryAddress());
        }
        if (list.isEmpty()) System.out.println("No bookings found.");
    }

    private static void displayDeliveries(ArrayList<Delivery> list) {
        System.out.println("\nDelivery ID | Booking ID | Driver | Mobile | Status");
        System.out.println("--------------------------------------------------");
        for (Delivery d : list) {
            System.out.println(d.getDeliveryId() + " | " + d.getBookingId() + " | " +
                    d.getDriverName() + " | " + d.getDriverMobile() + " | " +
                    d.getDeliveryStatus());
        }
        if (list.isEmpty()) System.out.println("No delivery records found.");
    }

    private static void displayPayments(ArrayList<Payment> list) {
        System.out.println("\nPayment ID | Booking ID | Amount | Date | Method | Status");
        System.out.println("--------------------------------------------------------");
        for (Payment p : list) {
            System.out.println(p.getPaymentId() + " | " + p.getBookingId() + " | Rs." +
                    p.getAmount() + " | " + p.getPaymentDate() + " | " +
                    p.getPaymentMethod() + " | " + p.getPaymentStatus());
        }
        if (list.isEmpty()) System.out.println("No payment records found.");
    }

    private static void displayCancellations(ArrayList<CancellationRefund> list) {
        System.out.println("\nCancellation ID | Booking ID | Reason | Date | Refund | Status");
        System.out.println("---------------------------------------------------------------");
        for (CancellationRefund c : list) {
            System.out.println(c.getCancellationId() + " | " + c.getBookingId() + " | " +
                    c.getReason() + " | " + c.getCancellationDate() + " | Rs." +
                    c.getRefundAmount() + " | " + c.getRefundStatus());
        }
        if (list.isEmpty()) System.out.println("No cancellation records found.");
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter a valid amount/number: ");
            }
        }
        
    }
}
