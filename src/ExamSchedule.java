public class ExamSchedule {
    private ExamNode head;
    private ExamNode current;

    public ExamSchedule() {
        this.head = null;
        this.current = null;
    }


    public void addExam(String examDetails) {
        // TODO 2: Implement logic to add an exam to the end of the linked list
        ExamNode newNode = new ExamNode(examDetails);

        if(head == null){
            head = newNode;
            current = newNode;

        }
        else {
            ExamNode temp = head;
            while (temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
        System.out.println("Exam added: " + examDetails);

    }


    public void viewNextExam() {
        if (current == null) {
            System.out.println("No exams available.");
        } else {
            // TODO 3: Implement the logic to move to the next exam in the list and displays it
            System.out.println(current.examDetails);
            if (current.next != null){
                current = current.next;
            }else{
                System.out.println("End of exam list.");
            }


        }
    }


    public void viewPreviousExam() {
        if (current == null) {
            System.out.println("No exams available.");

        } else {
            // TODO 4: Implement logic to move to the previous exam in the list and display it

            if (current.prev != null){
                current = current.prev;
                System.out.println(current.examDetails);
            }else {
                System.out.println("End of exam list.");
                System.out.println(current.examDetails);
            }
        }
    }

    public void viewAllExamSchedule() {
        ExamNode temp = head;
        if (temp == null) {
            System.out.println("No exams scheduled.");
        } else {
            System.out.println("Exam Schedule:");
            while (temp != null) {
                System.out.println(temp.examDetails);
                temp = temp.next;
            }
        }
    }
}


