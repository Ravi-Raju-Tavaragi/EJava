package DSAProblems;

import java.util.Arrays;

public class TrainArvlDep
{
    public static int minimumPlatformRequired(int[] arrival, int[] depart)
    {
        int maxPlatformOccupiedSofar = 0;
        int currentPlatformOccupiedCount = 0;

        Arrays.sort(arrival);
        Arrays.sort(depart);

        for(int i = 0; i < arrival.length; i++)
        {
            System.out.println(arrival[i] +" - is arriving train time.  "+depart[i]+" - departing train time.");         
        }

        int arrivalIndex = 0;
        int departeIndex = 0;

        System.out.println();
        while(arrivalIndex < arrival.length)
        {
            if(arrival[arrivalIndex] <= depart[departeIndex])
            {
                currentPlatformOccupiedCount++;
                maxPlatformOccupiedSofar = Math.max(currentPlatformOccupiedCount, maxPlatformOccupiedSofar);
                System.out.println("One Train Arrived at Time - "+arrival[arrivalIndex]+" - it is in paltform Number - "+currentPlatformOccupiedCount);
                arrivalIndex++;
            }
            else
            {
                if(currentPlatformOccupiedCount == 0)
                {
                    System.out.println("Invalid input ");
                    return -100;
                }
                currentPlatformOccupiedCount--;
                System.out.println("One Train Departed at Time - "+depart[departeIndex]+" - it is departed from Platform Number - "+currentPlatformOccupiedCount);
                departeIndex++;
            }
        }

        return maxPlatformOccupiedSofar;
    }

    public static void main(String[] args) 
    {
        int[] arrival = {1030, 1030, 1050, 1035, 1050, 1037};
        int[] depart = {1045, 1047, 1055, 1040, 1110, 1058};


        int minPlatformCount = minimumPlatformRequired(arrival, depart);
        System.out.println("minimum number of platform required is - "+minPlatformCount);



        //cafe problem
        int[] time = {600, 600, 601, 601, 615, 616, 616, 616, 617, 617};
        int[] departTime = new int[time.length];

        for(int i = 0; i < time.length; i++)
        {
            time[i] = departTime[i];
            int hrs = departTime[i] / 100;
            int min = departTime[i] % 100;
            min = min + 10;
            hrs = hrs + min / 60;
            min = min % 10;
            departTime[i] = hrs * 100 + min;
            departTime[i] = departTime[i];

        }

        int minSeat = minimumPlatformRequired(time, departTime);
        System.out.println(minSeat);
    }
    
}



















/*
for(int i = 1; i < arrival.length; i++)
        {
            maxcountSofar = currentCount;
            for(int j = 0; j < depart.length; j++)
            {
                if(arrival[i] < depart[j])
                {
                    currentCount++;
                }
                else
                {
                    currentCount--;
                }
            }
            if(currentCount > maxcountSofar)
                {
                    maxcountSofar = currentCount;
                }
        } */