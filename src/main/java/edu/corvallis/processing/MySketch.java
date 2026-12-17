package edu.corvallis.processing;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MySketch extends ProcessingSketch {
   // TODO 2: Once your DayRecord class exists, uncomment this line.
    // ArrayList<DayRecord> days = new ArrayList<DayRecord>();

    // Placeholder range so tempColor() works right away.
    private int minT = 0;
    private int maxT = 100;
    // Gradient endpoints. Assigned in setup() because color() needs the sketch running.
    private int COLD;
    private int HOT;


   // Variables to set the window size
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    // The settings() method is called once when the program starts. It is used to set the size of the window and other settings.
    @Override
    public void settings() {
    size(WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    @Override
    public void setup() {
       COLD = color(40, 110, 230);   // blue
        HOT = color(235, 64, 52);     // red
        loadData("temps.txt");
        // TODO 3: call a method that sets minT and maxT from the data

    }

        // Reads the file one line at a time. Each line looks like: Jan 24 17
    public void loadData(String fileName) {
        try {
            Scanner s = new Scanner(new File(fileName));
            while (s.hasNextLine()) {
                String line = s.nextLine();
                println(line);   // proves the file is being read; remove once parsing works
                String[] spline = split(line, " ");
                String mo = spline[0];
                int da = parseInt(spline[1]);
                int te = parseInt(spline[2]);
                
                // TODO 1: Split line into parts.
                //         Store the month as a String.
                //         Convert the day and temperature to ints with Integer.parseInt().
                //         Create a DayRecord and add it to days.
            }
            s.close();
        } catch (FileNotFoundException e) {
            println("Could not find " + fileName);
        }
    }

    @Override
    public void draw() {
       background(30);

        // TODO 4: Loop through days. For each DayRecord:
        //         col = day - 1, row = 0 for Jan and 1 for Feb
        //         fill(tempColor(temperature));
        //         rect(...) one square per day

        drawLegend();
    }

    //Custom Functions 
    // Returns a color between COLD (at minT) and HOT (at maxT).
    // Use it as the fill for each day's rectangle.
    public int tempColor(int t) {
        float amt = map(t, minT, maxT, 0, 1);
        amt = constrain(amt, 0, 1);
        return lerpColor(COLD, HOT, amt);
    }

    // Draws a blue-to-red key along the bottom so you can see tempColor() working.
    public void drawLegend() {
        noStroke();
        for (int t = minT; t <= maxT; t++) {
            float x = map(t, minT, maxT, 40, 740);
            fill(tempColor(t));
            rect(x, 250, 22, 20);
        }
        fill(255);
        textSize(14);
        text(minT + "°F", 40, 290);
        text(maxT + "°F", 730, 290);
    }
    
    //Main method    
    public static void main(String[] args) {
        launch(MySketch.class);
    }
}
