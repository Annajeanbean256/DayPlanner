/**
 * Assignment 3
 * Due: decemner 4 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;
import java.io.*;
import java.util.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class DayPlanner {
    private static ArrayList<Activity> activities = new ArrayList<Activity>();
    private static HashMap<String, ArrayList<Integer>> titleIndex = new HashMap<String, ArrayList<Integer>>();

    /**
    * Save File Function
    * purpose: saves the current activites
    */
    public static void saveActivities(String filename, ArrayList<Activity> list) {
            if (filename == null || filename.trim().isEmpty()) {
                System.out.println("No filename specified. Cannot save.");
                return;
            }
            try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
                for (Activity act : list) {
                    writer.println(act.toFileString());
                    writer.println(); // Blank line separating activities
                }
                System.out.println("Activities saved successfully to " + filename);
                } catch (IOException e) {
                    System.out.println("Error saving activities: " + e.getMessage());
                }
        }

    /**
     * Load File Function
     * purpose: loads the activites from an exsiting file (or creates a new one) and parses them into the array
     * includes two helper functions:
     *      parseTime (turns the time into proper formated string), 
     *      and addLoadedActivity (adds the activity to the proper class type)
    */
    //func to create data formate, helper func (throws IllegalArgumentException on bad input)
    private static Time parseTimeStrict(String timeStr) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            throw new PlannerIllegalArgumentException("Time cannot be empty.");
        }
        String[] parts = timeStr.trim().split(",");
        if (parts.length != 2) {
            throw new PlannerIllegalArgumentException("Invalid time format. Expected YYYY/M/D, H:MM.");
        }
        String[] dateParts = parts[0].trim().split("/");
        String[] timeParts = parts[1].trim().split(":");
        if (dateParts.length != 3 || timeParts.length != 2) {
            throw new PlannerIllegalArgumentException("Invalid time format. Expected YYYY/M/D, H:MM.");
        }
        try {
            int year = Integer.parseInt(dateParts[0].trim());
            int month = Integer.parseInt(dateParts[1].trim());
            int day = Integer.parseInt(dateParts[2].trim());
            int hour = Integer.parseInt(timeParts[0].trim());
            int min = Integer.parseInt(timeParts[1].trim());
            return new Time(year, month, day, hour, min);
        } catch (NumberFormatException e) {
            throw new PlannerIllegalArgumentException("Year, month, day, hour, and minute must be integers.");
        }
    }
    //exception check for time
    private static Time parseTime(String timeStr) {
        try {
            return parseTimeStrict(timeStr);
        } catch (PlannerIllegalArgumentException e) {
            return null;
        }
    }

    //add activity from file, helper func
    public static void addLoadedActivity(String type, String title, Time start, Time end, String comment, String location, ArrayList<Activity> list) {
        if (type == null || type.isEmpty() || title == null || title.isEmpty() || start == null || end == null) {
            return;
        }
        try {
            if (type.equalsIgnoreCase("home")) {
                list.add(new Homeactivity(title, start, end, comment));
            } else if (type.equalsIgnoreCase("school")) {
                list.add(new Schoolactivity(title, start, end, comment));
            } else if (type.equalsIgnoreCase("other")) {
                list.add(new Otheractivity(title, start, end, comment, location));
            }
        } catch (PlannerIllegalArgumentException e) {
            System.out.println("Skipping invalid activity in file: " + e.getMessage());
        }
    }
    //load from the file
    public static void loadActivities(String filename, ArrayList<Activity> list) {
        if (filename == null || filename.trim().isEmpty()) {
            return;
        }
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Input file \"" + filename + "\" not found. Starting with empty planner.");
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            String curType = "";
            String curTitle = "";
            Time curStart = null;
            Time curEnd = null;
            String curComment = "";
            String curLocation = "";
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("=", 2);
                if (parts.length < 2) {
                    continue;
                }
                String key = parts[0].trim().toLowerCase();
                String val = parts[1].trim();
                // Strip surrounding quotes: "..." or fancy quotes “...”
                if ((val.startsWith("\"") && val.endsWith("\"")) || (val.startsWith("“") && val.endsWith("”"))) {
                    if (val.length() >= 2) {
                        val = val.substring(1, val.length() - 1);
                    }
                }
                if (key.equals("type")) {
                    // If a previous activity was already in progress, save it first
                    if (!curType.isEmpty()) {
                        addLoadedActivity(curType, curTitle, curStart, curEnd, curComment, curLocation, list);
                        curTitle = "";
                        curStart = null;
                        curEnd = null;
                        curComment = "";
                        curLocation = "";
                    }
                    curType = val.toLowerCase();
                    } else if (key.equals("title")) {
                        curTitle = val;
                    } else if (key.equals("start")) {
                        curStart = parseTime(val);
                    } else if (key.equals("end")) {
                        curEnd = parseTime(val);
                    } else if (key.equals("comment")) {
                        curComment = val;
                    } else if (key.equals("location")) {
                        curLocation = val;
                    }
                }
                // Commit the last activity in the file
                if (!curType.isEmpty()) {
                    addLoadedActivity(curType, curTitle, curStart, curEnd, curComment, curLocation, list);
                }
                rebuildTitleIndex();
                System.out.println("Successfully loaded " + list.size() + " activities from " + filename);
        } catch (Exception e) {
            System.out.println("Error loading activities: " + e.getMessage());
        }
    }

    
    /**
     * Add activity function
     * purpose: adds the activity and realated fields into the array list
    */
    public static String addActivity(String type, String title, String sTimeStr, String eTimeStr, String location, String comment) {
        type = (type == null) ? "" : type.trim().toLowerCase();
        title = (title == null) ? "" : title.trim();
        sTimeStr = (sTimeStr == null) ? "" : sTimeStr.trim();
        eTimeStr = (eTimeStr == null) ? "" : eTimeStr.trim();
        location = (location == null) ? "" : location.trim();
        comment = (comment == null) ? "" : comment.trim();

        try {
            if (!type.equals("home") && !type.equals("school") && !type.equals("other")) {
                throw new PlannerIllegalArgumentException("Invalid type. Must be home, school, or other.");
            }
            Time startTime = parseTimeStrict(sTimeStr);
            Time endTime = parseTimeStrict(eTimeStr);

            Activity newAct;
            if (type.equals("home")) {
                newAct = new Homeactivity(title, startTime, endTime, comment);
            } else if (type.equals("school")) {
                newAct = new Schoolactivity(title, startTime, endTime, comment);
            } else {
                newAct = new Otheractivity(title, startTime, endTime, comment, location);
            }
            activities.add(newAct);
            indexActivity(newAct.getTitle(), activities.size() - 1);
            return "Activity added successfully!";
        } catch (PlannerIllegalArgumentException | PlannerNullPointerException | PlannerClassCastException e) {
            return "Error: " + e.getMessage() + " Please try again.";
        }
    }
    
    /**
     * Helper to tokenize a title into lowercase words and add position to titleIndex
     */
    public static void indexActivity(String title, int pos) {
        if (title == null || title.trim().isEmpty()) {
            return;
        }
        // Split by whitespace
        String[] words = title.trim().toLowerCase().split("\\s+");
        HashSet<String> seenWords = new HashSet<String>();
        for (String w : words) {
            // Remove surrounding punctuation (e.g., "java," -> "java")
            String cleanWord = w.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (cleanWord.isEmpty() || seenWords.contains(cleanWord)) {
                continue;
            }
            seenWords.add(cleanWord);
            if (!titleIndex.containsKey(cleanWord)) {
                titleIndex.put(cleanWord, new ArrayList<Integer>());
            }
            titleIndex.get(cleanWord).add(pos);
        }
    }
    /**
     * Rebuilds the titleIndex from the current activities list.
     * Ensures the index is always synced after loading from a file.
     */
    public static void rebuildTitleIndex() {
        titleIndex.clear();
        for (int i = 0; i < activities.size(); i++) {
            indexActivity(activities.get(i).getTitle(), i);
        }
    }
    /**
     * Search Function
     * purpose: given filters of activity type, keyword, times
     *          depending if it has 1 out of 3, none out of 3, 3 out of 3, 2 out of 3
     *          it searches the appropreate field of the array
     */
    public static String searchActivity(String typeFilter, String keywordInput, String startStr, String endStr){
        if (titleIndex.isEmpty() && !activities.isEmpty()) {
            rebuildTitleIndex();
        }
        typeFilter = (typeFilter == null) ? "" : typeFilter.trim().toLowerCase();
        keywordInput = (keywordInput == null) ? "" : keywordInput.trim();
        startStr = (startStr == null) ? "" : startStr.trim();
        endStr = (endStr == null) ? "" : endStr.trim();
        if (!typeFilter.isEmpty() && !typeFilter.equals("home") && !typeFilter.equals("school") && !typeFilter.equals("other")) {
            return "Invalid type. Please enter home, school, other, or leave blank.";
        }
        StringBuilder results = new StringBuilder();
        // Time Period Filter (start and end can each be empty or entered independently)
        Time startRange = null;
        Time endRange = null;
        try {
            if (!startStr.isEmpty()) {
                startRange = parseTimeStrict(startStr);
            }
            if (!endStr.isEmpty()) {
                endRange = parseTimeStrict(endStr);
            }
            if (startRange != null && endRange != null && startRange.compareTo(endRange) >= 0) {
                throw new PlannerIllegalArgumentException("Starting time must be strictly before ending time.");
            }
        } catch (PlannerIllegalArgumentException | PlannerNullPointerException | PlannerClassCastException e) {
            return "Error: " + e.getMessage() + " Please try again.";
        }
        // Determine Candidate Indices using HashMap
        ArrayList<Integer> candidateIndices = new ArrayList<Integer>();
        if (!keywordInput.isEmpty()) {
            String[] keywords = keywordInput.toLowerCase().split("\\s+");
            boolean firstKeyword = true;
            for (String kw : keywords) {
                String cleanKw = kw.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
                if (cleanKw.isEmpty()) continue;
                if (!titleIndex.containsKey(cleanKw)) {
                    candidateIndices.clear();
                    break;
                }
                ArrayList<Integer> posList = titleIndex.get(cleanKw);
                if (firstKeyword) {
                    candidateIndices.addAll(posList);
                    firstKeyword = false;
                } else {
                    candidateIndices.retainAll(posList);
                }
                if (candidateIndices.isEmpty()) {
                    break;
                }
            }
        } else {
            for (int i = 0; i < activities.size(); i++) {
                candidateIndices.add(i);
            }
        }
        // Filter Candidates by Type and Time Period
        int matchCount = 0;
        results.append("=== Search Results ===\n");
        for (int index : candidateIndices) {
            if (index < 0 || index >= activities.size()) continue;
            Activity act = activities.get(index);
            if (!typeFilter.isEmpty()) {
                if (typeFilter.equals("home") && !(act instanceof Homeactivity)) continue;
                if (typeFilter.equals("school") && !(act instanceof Schoolactivity)) continue;
                if (typeFilter.equals("other") && !(act instanceof Otheractivity)) continue;
            }
            if (startRange != null && act.getStartingTime().compareTo(startRange) < 0) {
                continue;
            }
            if (endRange != null && act.getEndingTime().compareTo(endRange) > 0) {
                continue;
            }
            results.append(act).append("\n\n");
            matchCount++;
        }
        if (matchCount == 0) {
            results.append("No matching activities found.");
        } else {
            results.append("Total matched activities: ").append(matchCount);
        }
        return results.toString();
    }
    

    /**
     * Main menu function
     */
    public static void main(String[] args) {
        //get file
        String loadedFilename = "";
        if (args.length > 0) {
            loadedFilename = args[0];
            loadActivities(loadedFilename, activities);
        } else {
            System.out.println("Warning: No filename specified on the command line.");
        }
        final String filename = loadedFilename;

        /**
         * gui interface
        * purpose: creates a graphical interface
        */
       //feilds -> #4B3F72
        // Creating instance of JFrame
        JFrame frame = new JFrame("Day Planner");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveActivities(filename, activities);
                System.exit(0);
            }
        });
        frame.getContentPane().setBackground(Color.decode("#1F2041"));
        frame.setSize(550, 600);
        frame.setLayout(null);

        //creating windows
        CardLayout cardLayout = new CardLayout();
        JPanel screens = new JPanel(cardLayout);
        screens.setBounds(15, 55, 860, 440);
        screens.setBackground(Color.decode("#1F2041"));
        
        Font panelFont = new Font("Times New Roman", Font.PLAIN, 14);
        Color textColor = Color.decode("#FFC857");
        Color fieldBg = Color.decode("#4B3F72");

        /**
         * add pannel
         */
        JPanel addPanel = new JPanel(null);
        addPanel.setBackground(Color.decode("#1F2041"));
        String[] types = {"home", "school", "other"};
        JComboBox<String> addTypeBox = new JComboBox<>(types);
        addTypeBox.setFont(panelFont);
        addTypeBox.setForeground(textColor);
        addTypeBox.setBackground(fieldBg);
        JTextField titleField = new JTextField();
        JTextField startField = new JTextField();
        JTextField endField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField commentField = new JTextField();

        JTextField[] addFields = {titleField, startField, endField, locationField, commentField};
        for (JTextField tf : addFields) {
            tf.setFont(panelFont);
            tf.setBackground(fieldBg);
            tf.setForeground(textColor);
            tf.setCaretColor(textColor);
        }
        String[] addLabels = {"Type:", "Title:", "Start (YYYY/M/D, H:MM):", "End (YYYY/M/D, H:MM):", "Location:", "Comment (optional):"};
        JComponent[] addInputs = {addTypeBox, titleField, startField, endField, locationField, commentField};
        for (int i = 0; i < addLabels.length; i++) {
            JLabel lbl = new JLabel(addLabels[i]);
            lbl.setFont(panelFont);
            lbl.setForeground(textColor);
            lbl.setBounds(0, i * 35, 180, 25);
            addPanel.add(lbl);
            addInputs[i].setBounds(190, i * 35, 250, 25);
            addPanel.add(addInputs[i]);
        }
        // Only enable Location when "other" is selected
        locationField.setEnabled(false);
        addTypeBox.addActionListener(e -> {
            String t = (String) addTypeBox.getSelectedItem();
            boolean isOther = "other".equals(t);
            locationField.setEnabled(isOther);
            if (!isOther) locationField.setText("");
        });
        JTextArea addMessageArea = new JTextArea();
        addMessageArea.setEditable(false);
        addMessageArea.setLineWrap(true);
        addMessageArea.setWrapStyleWord(true);
        addMessageArea.setFont(panelFont);
        addMessageArea.setBackground(fieldBg);
        addMessageArea.setForeground(textColor);
        JScrollPane addScroll = new JScrollPane(addMessageArea);
        addScroll.setBounds(0, 265, 440, 160);
        addPanel.add(addScroll);
        JButton submitAddBtn = new JButton("Add Activity");
        submitAddBtn.setBounds(190, 220, 120, 30);
        submitAddBtn.setFont(panelFont);
        submitAddBtn.setForeground(textColor);
        submitAddBtn.setBackground(fieldBg);
        submitAddBtn.addActionListener(e -> {
            String result = addActivity(
                (String) addTypeBox.getSelectedItem(),
                titleField.getText().trim(),
                startField.getText().trim(),
                endField.getText().trim(),
                locationField.getText().trim(),
                commentField.getText().trim()
            );
            addMessageArea.setText(result);
        });
        addPanel.add(submitAddBtn);
        JButton resetAddBtn = new JButton("Reset");
        resetAddBtn.setBounds(320, 220, 120, 30);
        resetAddBtn.setFont(panelFont);
        resetAddBtn.setForeground(textColor);
        resetAddBtn.setBackground(fieldBg);
        resetAddBtn.addActionListener(e -> {
            for (JTextField tf : addFields) tf.setText("");
            addMessageArea.setText("");
        });
        addPanel.add(resetAddBtn);

        /**
         * search pannel
         */
        JPanel searchPanel = new JPanel(null);
        searchPanel.setBackground(Color.decode("#1F2041"));
        String[] searchTypes = {"", "home", "school", "other"};
        JComboBox<String> searchTypeBox = new JComboBox<>(searchTypes);
        searchTypeBox.setFont(panelFont);
        searchTypeBox.setForeground(textColor);
        searchTypeBox.setBackground(fieldBg);
        JTextField keywordField = new JTextField();
        JTextField searchStartField = new JTextField();
        JTextField searchEndField = new JTextField();
        JTextField[] searchFields = {keywordField, searchStartField, searchEndField};
        for (JTextField tf : searchFields) {
            tf.setFont(panelFont);
            tf.setBackground(fieldBg);
            tf.setForeground(textColor);
            tf.setCaretColor(textColor);
        }
        String[] searchLabels = {"Type (blank = all):", "Title Keywords:", "Start (YYYY/M/D, H:MM):", "End (YYYY/M/D, H:MM):"};
        JComponent[] searchInputs = {searchTypeBox, keywordField, searchStartField, searchEndField};
        for (int i = 0; i < searchLabels.length; i++) {
            JLabel lbl = new JLabel(searchLabels[i]);
            lbl.setFont(panelFont);
            lbl.setForeground(textColor);
            lbl.setBounds(0, i * 35, 180, 25);
            searchPanel.add(lbl);
            searchInputs[i].setBounds(190, i * 35, 250, 25);
            searchPanel.add(searchInputs[i]);
        }
        JTextArea resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        resultsArea.setLineWrap(true);
        resultsArea.setWrapStyleWord(true);
        resultsArea.setFont(panelFont);
        resultsArea.setBackground(fieldBg);
        resultsArea.setForeground(textColor);
        JScrollPane searchScroll = new JScrollPane(resultsArea);
        searchScroll.setBounds(0, 195, 440, 230);
        searchPanel.add(searchScroll);
        JButton submitSearchBtn = new JButton("Search");
        submitSearchBtn.setBounds(190, 150, 120, 30);
        submitSearchBtn.setFont(panelFont);
        submitSearchBtn.setForeground(textColor);
        submitSearchBtn.setBackground(fieldBg);
        submitSearchBtn.addActionListener(e -> {
            String results = searchActivity(
                (String) searchTypeBox.getSelectedItem(),
                keywordField.getText().trim(),
                searchStartField.getText().trim(),
                searchEndField.getText().trim()
            );
            resultsArea.setText(results);
            resultsArea.setCaretPosition(0);
        });
        searchPanel.add(submitSearchBtn);
        JButton resetSearchBtn = new JButton("Reset");
        resetSearchBtn.setBounds(320, 150, 120, 30);
        resetSearchBtn.setFont(panelFont);
        resetSearchBtn.setForeground(textColor);
        resetSearchBtn.setBackground(fieldBg);
        resetSearchBtn.addActionListener(e -> {
            searchTypeBox.setSelectedIndex(0);
            for (JTextField tf : searchFields) tf.setText("");
            resultsArea.setText("");
        });
        searchPanel.add(resetSearchBtn);

        /**
         * defualt/welcome message pannel
         */
        JPanel defaultPanel = new JPanel(null);
        defaultPanel.setBackground(Color.decode("#1F2041"));
        JTextArea label = new JTextArea(
            "Welcome to the Day Planner Application!!\n\n"
            + "To get started choose an option from the drop down menu below.\n"
            + "Choose either:\n"
            + "1. Add (which lets you add an activity to the day planner)\n"
            + "2. Search (which lets you search any activity in the day planner)\n"
            + "3. Quit (which quits the application)"
        );
        label.setFont(new Font("Times New Roman", Font.BOLD, 16));
        label.setForeground(Color.decode("#FFC857"));
        label.setBackground(Color.decode("#1F2041"));
        label.setEditable(false);
        label.setFocusable(false);
        label.setLineWrap(true);
        label.setWrapStyleWord(true);
        label.setBounds(0, 0, 440, 400);
        defaultPanel.add(label);
        screens.add(defaultPanel, "DEFAULT");
        screens.add(addPanel, "ADD");
        screens.add(searchPanel, "SEARCH");
        frame.add(screens);


        /**
         * drop down option select menu
         */
        JLabel labelCommand = new JLabel(
            "<html><div style='text-align: left;'>"
            + "Choose an option:"
            + "</div></html>",
            SwingConstants.LEFT
        );
        labelCommand.setFont(new Font("Times New Roman", Font.BOLD, 16));
        labelCommand.setForeground(Color.decode("#FFC857"));
        labelCommand.setOpaque(false);
        Dimension commandSize = labelCommand.getPreferredSize();
        labelCommand.setBounds(10, 10, commandSize.width, commandSize.height);
        frame.add(labelCommand);
        String[] commands = {"Defualt", "Add", "Search", "Quit"};
        JComboBox<String> dropdown = new JComboBox<>(commands);
        dropdown.addActionListener(e -> {
            String selected = (String) dropdown.getSelectedItem();
            if (selected == null) return;
            switch (selected.trim().toLowerCase()) {
                case "add":
                    cardLayout.show(screens, "ADD");
                    break;
                case "search":
                    cardLayout.show(screens, "SEARCH");
                    break;
                case "quit":
                    saveActivities(filename, activities);
                    System.exit(0);
                    break;
                case "defualt":
                    cardLayout.show(screens, "DEFAULT");
                    break;
                default:
                    cardLayout.show(screens, "DEFAULT");
                    break;
            }
        });
        Dimension dropdownSize = dropdown.getPreferredSize();
        int dropdownX = 10 + commandSize.width + 10;
        int dropdownY = 10 + (commandSize.height - dropdownSize.height) / 2;
        dropdown.setBounds(dropdownX, dropdownY, dropdownSize.width, dropdownSize.height);
        dropdown.setBackground(Color.decode("#4B3F72"));
        dropdown.setForeground(Color.decode("#FFC857"));
        dropdown.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        dropdown.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                dropdown.setForeground(Color.decode("#FFC857"));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                dropdown.setForeground(Color.decode("#FFC857"));
            }
        });
        dropdown.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (isSelected) {
                    c.setBackground(Color.decode("#1F2041"));
                    c.setForeground(Color.decode("#FFC857"));
                } else {
                    c.setBackground(Color.decode("#4B3F72"));
                    c.setForeground(index == -1 ? dropdown.getForeground() : Color.decode("#FFC857"));
                }
                return c;
            }
        });
        frame.add(dropdown);
       

        frame.setVisible(true);
        
    }
}
