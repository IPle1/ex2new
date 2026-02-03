
void main() {
    //Isaac Plebanski 2/3/26
    String[] daysOfWeek = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    int[] temps = {45, 29, 10, 22, 41, 28, 33};
    int[] precipitation = {95, 60, 25, 5, 0, 75, 90};

    for (int i = 0; i < 7; i++) {
        for (int j = 0; j < 7; j++) {
            if ((temps[i]<=32) && (precipitation[i]>50)){
                System.out.println("It will snow on day: "+daysOfWeek[i]);
            }
        }

    }



}