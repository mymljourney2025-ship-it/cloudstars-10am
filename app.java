import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.regex.Pattern;

public class app {
    public static void main(String[] args) {
        StudentEnquiryForm form = new StudentEnquiryForm();
        form.displayForm();
    }
}

class StudentEnquiry {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String course; // "DevOps" or "AWS"
    private String experience; // "Beginner", "Intermediate", "Advanced"
    private String enquiryDate;
    private String message;

    public StudentEnquiry(String firstName, String lastName, String email, String phoneNumber,
                         String course, String experience, String enquiryDate, String message) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.course = course;
        this.experience = experience;
        this.enquiryDate = enquiryDate;
        this.message = message;
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getCourse() { return course; }
    public String getExperience() { return experience; }
    public String getEnquiryDate() { return enquiryDate; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "========== STUDENT ENQUIRY DETAILS ==========\n" +
               "Name: " + firstName + " " + lastName + "\n" +
               "Email: " + email + "\n" +
               "Phone: " + phoneNumber + "\n" +
               "Course: " + course + "\n" +
               "Experience Level: " + experience + "\n" +
               "Enquiry Date: " + enquiryDate + "\n" +
               "Message: " + message + "\n" +
               "===========================================";
    }
}

class StudentEnquiryForm {
    private List<StudentEnquiry> enquiries;
    private Scanner scanner;

    public StudentEnquiryForm() {
        this.enquiries = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void displayForm() {
        boolean continueForm = true;

        while (continueForm) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║  STUDENT ENQUIRY FORM - DevOps & AWS       ║");
            System.out.println("╠════════════════════════════════════════════╣");
            System.out.println("║  1. Submit New Enquiry                      ║");
            System.out.println("║  2. View All Enquiries                      ║");
            System.out.println("║  3. Exit                                    ║");
            System.out.println("╚════════════════════════════════════════════╝");
            System.out.print("Select an option (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    submitEnquiry();
                    break;
                case "2":
                    viewAllEnquiries();
                    break;
                case "3":
                    continueForm = false;
                    System.out.println("\nThank you for your enquiry! We will contact you soon.");
                    break;
                default:
                    System.out.println("Invalid option. Please select 1, 2, or 3.");
            }
        }
        scanner.close();
    }

    private void submitEnquiry() {
        System.out.println("\n========== NEW STUDENT ENQUIRY ==========\n");

        // Get First Name
        String firstName = getValidInput("Enter First Name: ", "^[a-zA-Z\\s]{2,}$", 
            "First name must contain at least 2 characters and only letters");

        // Get Last Name
        String lastName = getValidInput("Enter Last Name: ", "^[a-zA-Z\\s]{2,}$", 
            "Last name must contain at least 2 characters and only letters");

        // Get Email
        String email = getValidInput("Enter Email Address: ", 
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", 
            "Please enter a valid email address (e.g., student@example.com)");

        // Get Phone Number
        String phoneNumber = getValidInput("Enter Phone Number: ", "^[0-9]{10}$", 
            "Phone number must be exactly 10 digits");

        // Select Course
        System.out.println("\nSelect Training Course:");
        System.out.println("1. DevOps Training");
        System.out.println("2. AWS Training");
        System.out.print("Enter your choice (1 or 2): ");
        String courseChoice = scanner.nextLine().trim();
        String course;
        if (courseChoice.equals("1")) {
            course = "DevOps";
        } else if (courseChoice.equals("2")) {
            course = "AWS";
        } else {
            System.out.println("Invalid choice. Defaulting to AWS.");
            course = "AWS";
        }

        // Select Experience Level
        System.out.println("\nExperience Level:");
        System.out.println("1. Beginner");
        System.out.println("2. Intermediate");
        System.out.println("3. Advanced");
        System.out.print("Enter your choice (1, 2, or 3): ");
        String expChoice = scanner.nextLine().trim();
        String experience;
        switch (expChoice) {
            case "1": experience = "Beginner"; break;
            case "2": experience = "Intermediate"; break;
            case "3": experience = "Advanced"; break;
            default: experience = "Beginner";
        }

        // Get Message
        System.out.print("Enter your enquiry message (optional): ");
        String message = scanner.nextLine().trim();
        if (message.isEmpty()) {
            message = "No additional message provided";
        }

        // Get current date
        String enquiryDate = LocalDate.now().toString();

        // Create and store enquiry
        StudentEnquiry enquiry = new StudentEnquiry(firstName, lastName, email, phoneNumber,
                                                   course, experience, enquiryDate, message);
        enquiries.add(enquiry);

        System.out.println("\n✓ Enquiry submitted successfully!");
        System.out.println(enquiry);
    }

    private void viewAllEnquiries() {
        if (enquiries.isEmpty()) {
            System.out.println("\nNo enquiries submitted yet.");
            return;
        }

        System.out.println("\n========== ALL STUDENT ENQUIRIES ==========");
        for (int i = 0; i < enquiries.size(); i++) {
            System.out.println("\n[Enquiry " + (i + 1) + "]");
            System.out.println(enquiries.get(i));
        }
    }

    private String getValidInput(String prompt, String regex, String errorMessage) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("This field cannot be empty. " + errorMessage);
                continue;
            }

            if (Pattern.matches(regex, input)) {
                return input;
            } else {
                System.out.println("Invalid input. " + errorMessage);
            }
        }
    }
}