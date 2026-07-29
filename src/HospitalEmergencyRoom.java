import java.io.File;
import java.io.IOException;
import java.util.*;

public class HospitalEmergencyRoom {
    public static void main(String[] args) {
        Queue hospital_queue = new LinkedList<>();

        /*
        * Logic Here:
        * Disregard si 3 since last man sya then prioritize si 1 and 2 since they are high priority
        * */

        /*
        * 1 - Critical
        * 2 - Serious
        * 3 - Minor
        * */


        try{
           // File file = new File("hospital.txt");
            File file = new File("HospitalMultiThree.txt");
            Scanner scanner = new Scanner(file);
            //Reading file
            while(scanner.hasNextLine()){
                String data = scanner.nextLine();
                String[] split = data.split(",");

                //adding logic
                if(!hospital_queue.isEmpty() && split[0].equals("ARRIVE")){
                    boolean oneExist =  split[2].equals("1") || split[2].equals("2");

                    System.out.println("Arrived:"+split[1]+" (Priority "+split[2]+")");
                    hospital_queue.add(split[2]+","+split[1]);
                    if(oneExist){
                        ArrayList<String> sorter = new ArrayList<>(hospital_queue);
                        hospital_queue.clear();
                        Collections.sort(sorter);
                        hospital_queue.addAll(sorter);

                    }



                }else if(hospital_queue.isEmpty() && split[0].equals("ARRIVE")){
                    System.out.println("Arrived:"+split[1]+" (Priority "+split[2]+")");
                    hospital_queue.add(split[2]+","+split[1]);
                }

                if(!hospital_queue.isEmpty() && split[0].equals("SERVE")) {

                  //  System.out.println("New Order from Serving:"+hospital_queue);
                    String removed = String.valueOf(hospital_queue.remove());
                    String[] separate = removed.split(",");
                    System.out.println("Served:" + separate[1]);

                }

            }

            System.out.println("\nRemaining Patient:");
            if(!hospital_queue.isEmpty()){

                if(hospital_queue.size() == 1){
                    String[] split = String.valueOf(hospital_queue.remove()).split(",");
                    System.out.println(split[1]);

                }
                if(hospital_queue.size()  >= 2){
                    while(hospital_queue.size() != 0){
                        String[] split = String.valueOf(hospital_queue.remove()).split(",");
                        System.out.println(split[1]);
                    }
                }

            }

        }catch(IOException error){
            System.out.println("Error While Reading Input:"+error);

        }
    }
    }

