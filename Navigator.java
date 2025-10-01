import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Navigator {
    /**
     * TO-DO: Generate the return journey instructions.
     * \*
     *
     * @param forwardJourney A List of string instructions for the trip.
     * @return A List of string instructions for the return trip.
     */
    public List<String> traceBack(List<String> forwardJourney) {
        Stack<String> pathStack = new Stack<>();
        for (String step : forwardJourney) {
            pathStack.push(step);
        }

        List<String> returnJourney = new ArrayList<>();
        while (!pathStack.isEmpty()) {
            String currentStep = pathStack.pop();
            String oppositeStep = getOppositeStep(currentStep);
            returnJourney.add(oppositeStep);
        }
        return returnJourney;
    }

    /**
     * TO-DO: Implement the logic to find the opposite of a navigation step.
     */
    private String getOppositeStep(String step) {
        if(step.equals("LEFT")){
            return "RIGHT";
        } else if (step.equals("RIGHT")) {
            return "LEFT";
        }
        else if (step.equals("STRAIGHT")) {
            return "STRAIGHT";
        }
        else if (step.startsWith("TAKE EXIT")) {
            return step.replace("TAKE EXIT","RETURN VIA ENTRANCE");
        }
        else if (step.startsWith("ROUNDABOUT EXIT")){
            return step.replace("ROUNDABOUT EXIT","ROUNDABOUT OPPOSITE EXIT" );
        }
        else{
            return "Invalied step";
        }
        // Your code here. Use if/else if or a switch statement.
        // Check for "LEFT", "RIGHT", and strings that start with "TAKE EXIT".
        // For the roundabout, you'll need to extract the exit number.
        // Placeholder
    }
    public static void main(String[] args) {
        Navigator navigator = new Navigator();

        // Example forward journey
        List<String> forwardJourney = new ArrayList<>();
        forwardJourney.add("LEFT");
        forwardJourney.add("STRAIGHT");
        forwardJourney.add("RIGHT");
        forwardJourney.add("TAKE EXIT 3");
        forwardJourney.add("ROUNDABOUT EXIT 2");

        // Get the return journey
        List<String> returnJourney = navigator.traceBack(forwardJourney);

        // Print both journeys
        System.out.println("Forward Journey: " + forwardJourney);
        System.out.println("Return Journey: " + returnJourney);
    }
}

