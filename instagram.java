import java.util.Scanner;

class instagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InstagramPost post = new InstagramPost();
        while (true) {
            System.out.println("\n****Instagram Post****");
            System.out.println("1. Like ");
            System.out.println("2. Comment ");
            System.out.println("3. Share ");
            System.out.println("4. Show Stats ");
            System.out.println("5. Exit ");
            System.out.print("Enter your choice: ");
            
           int choice = sc.nextInt();
           sc.nextLine(); 

            switch (choice) {
                case 1:
                    post.like();
                    break;
                case 2:
                   
                    post.comment();
                    break;
                case 3:
                    post.share();
                    break;
                case 4:
                    post.showStats();
                    break;
                case 5:
                    System.out.println("Exiting Instagram... ");
                    return;
                default:
                    System.out.println("Invalid choice, try again!");
            }
        }
    }
}

class InstagramPost {
    int likes = 0;
    int shares = 0;
    int comments = 0;

    public void like() {
        likes++;
        System.out.println("You liked the post ");
    }

    public void comment() {
        comments++;
        System.out.println("You commented " );
    }

    public void share() {
        shares++;
        System.out.println("You shared the post ");
    }

    public void showStats() {
        System.out.println("\n Post Stats:");
        System.out.println("Likes: " + likes);
        System.out.println("Comments: " + comments);
        System.out.println("Shares: " + shares);
    }
}
