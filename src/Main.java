public class Main {
    private static final char[] SPINNER = {'|', '/', '-', '\\'};

    public static void main(String[] args) throws InterruptedException {
        // 9 lines total, each typed over 3 seconds with a rotating spinner at the start
        final int totalLines = 9;
        final int secondsPerLine = 3;
        final int updateIntervalMs = 100; // update frequency for smooth typing/spinner

        for (int lineIndex = 1; lineIndex <= totalLines; lineIndex++) {
            String text = "Line " + lineIndex; // content to be typed for this line

            int totalDurationMs = secondsPerLine * 1000;
            int steps = totalDurationMs / updateIntervalMs; // number of refresh steps
            int textLength = text.length();

            for (int step = 0; step <= steps; step++) {
                // Determine how many characters should be shown at this moment
                int shown = (int) Math.round((step / (double) steps) * textLength);
                if (shown > textLength) shown = textLength;

                char spinnerChar = SPINNER[step % SPINNER.length];
                String toShow = text.substring(0, shown);

                // Print spinner + current typed portion. Use carriage return to stay on same line.
                System.out.print("\r" + spinnerChar + " " + toShow);
                System.out.flush();

                if (step < steps) {
                    Thread.sleep(updateIntervalMs);
                }
            }

            // Finish this line and move to the next line permanently
            System.out.println();
        }
        // App terminates automatically after printing 9 lines
    }
}
