/* This is a ArtGalleryGUI class which contains the GUI of ArtGalleryManagement System. 
In this class, we can see the proper implementation of the GUI and the functionality of
buttons which is done by Saugat Panta */

/* here i have imported the JComponents 
 * which are used to make a GUI
 */
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup; 
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border; 

public class ArtGalleryGUI {
    public static void main(String[] args){ 

        /* Here I have created an array list which stores the objects from the ArtGalleryVisitor 
         * class and specifies the shows the visitor's data
         */
        ArrayList<ArtGalleryVisitor> visitor = new ArrayList<ArtGalleryVisitor>();
        JFrame frame = new JFrame("Itahari International College"); 
        Border border = BorderFactory.createLineBorder(null); // gives the color of the border null. 

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // make the window full screen mode 
        frame.setSize(1800,1800); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setResizable(false); 
        frame.setLayout(null); 

        /* panel0 created and added in the frame
         */

        JPanel panel0 = new JPanel(); 
        panel0.setBounds(0,30, 1520,40); 
        panel0.setLayout(null); 
        frame.add(panel0); 

        /* this panel is to store the visitor's information 
         * and added in the frame
         */
        JPanel panel1 = new JPanel(); 
        panel1.setBorder(BorderFactory.createTitledBorder("Visitor's Information")); 
        panel1.setBounds(20,100,700,350);
        panel1.setLayout(null); 
        frame.add(panel1); 

        /*this panel is created to store the product details
         * and added in the frame 
         */
        JPanel panel2 = new JPanel(); 
        panel2.setBorder(BorderFactory.createTitledBorder("Product details")); 
        panel2.setBounds(20,460,700,180); 
        panel2.setLayout(null); 
        frame.add(panel2); 

        /* this panel is created for the outputArea 
         * and added in the frame 
         */
        JPanel panel3 = new JPanel(); 
        panel3.setBorder(BorderFactory.createTitledBorder("Output")); 
        panel3.setBounds(730,100, 790,550); 
        panel3.setLayout(null); 
        frame.add(panel3); 

        /*this panel is created for the Buttons 
         * and added in the frame
         */
        JPanel panel4 = new JPanel(); 
        panel4.setBorder(BorderFactory.createTitledBorder("Buttons")); 
        panel4.setBounds(10,665, 1520,160); 
        panel4.setLayout(null); 
        frame.add(panel4); 

        /* this label is created to give the heading 
         * to the GUI
         */
        JLabel label0 = new JLabel("Art Gallery Management System"); 
        label0.setFont(new Font("Arial", Font.BOLD,18)); 
        label0.setBounds(600, 10, 300,18); 
        panel0.add(label0); 

        /* this label asks the name of the visitor
         */
        JLabel name = new JLabel(); 
        name.setText("Name:"); 
        name.setBounds(100, 63, 100,20); 
        panel1.add(name); 

        /*this is the textfield to store the name of the visitor
         */
        JTextField namef = new JTextField(); 
        namef.setBounds(230,62,150,25); 
        panel1.add(namef); 

        /* this label asks the Visitor Id 
         */
        JLabel Visitor = new JLabel(); 
        Visitor.setText("Visitor ID:"); 
        Visitor.setBounds(100, 95, 100,20); 
        panel1.add(Visitor); 

        /* this textfield is to store the visitor's id 
         */
        JTextField visitorf = new JTextField(); 
        visitorf.setBounds(230,94,150,25); 
        panel1.add(visitorf); 

        /* this label asks the gender of the visitor
         */
        JLabel gender = new JLabel(); 
        gender.setText("Gender:"); 
        gender.setBounds(100,127,60,20); 
        panel1.add(gender); 

        /* this radiobutton is for the male visitors
         */
        JRadioButton mbtn = new JRadioButton("M"); 
        mbtn.setBounds(232,126, 40,25); 
        panel1.add(mbtn); 

        /*this radiobutton is for the female visitors
         */
        JRadioButton fbtn = new JRadioButton("F"); 
        fbtn.setBounds(274,126, 40,25); 
        panel1.add(fbtn);

        /*this radiobutton is for the 3rd gender visitors
         */
        JRadioButton obtn = new JRadioButton("Others"); 
        obtn.setBounds(316,126, 90,25); 
        panel1.add(obtn);

        /*this groups the radio button and 
        enables the users to select only one button
         */
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(mbtn);
        genderGroup.add(fbtn);
        genderGroup.add(obtn);

        /* this label asks the contact information of the visitor
         */
        JLabel contact = new JLabel(); 
        contact.setText("Contact Number:"); 
        contact.setBounds(100,159,100,20); 
        panel1.add(contact); 

        /* this field is to store the contact information of the visitor
         */
        JTextField   contactf = new JTextField(); 
        contactf.setBounds(230, 158,150,25); 
        panel1.add(contactf); 

        /* this label asks the registration date 
         */
        JLabel reg = new JLabel(); 
        reg.setText("Registration Date:"); 
        reg.setBounds(100, 191, 100, 20); 
        panel1.add(reg); 

        /* this is a combobox for day of the registration date 
         * and the dates are provided using a for loop
         */
        JComboBox<Integer> dayBox = new JComboBox<>();
        int currentday = 1; 
        for (int a = currentday; a<=32; a++){
            dayBox.addItem(a); 
        }
        dayBox.setBounds(230, 190, 60, 25);
        panel1.add(dayBox);

        /* the 12 months are stored in an array 
         * and the combobox provides the months to be selected
         */
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        JComboBox<String> montha = new JComboBox<>(months);
        montha.setBounds(292, 190, 60, 25);
        panel1.add(montha);

        /* this combobox provides the years to be selected which is 
        given by the for loop
         */
        JComboBox<Integer> yeara = new JComboBox<>();
        int currentYear = 2025;
        for(int i = currentYear; i>=1998; i--){
            yeara.addItem(i); 
        }

        yeara.setBounds(354, 190, 60, 25);
        panel1.add(yeara);

        /* this label asks the tickettype of the visitor
         */
        JLabel ticket = new JLabel();
        ticket.setText("Ticket type"); 
        ticket.setBounds(100, 223, 100, 20); 
        panel1.add(ticket); 

        /*this array list provides the types of the ticket
         * which is further added in the combobox  
         */
        String[] ticketType = {"Standard", "Elite", }; 
        JComboBox<String> ticketBox = new JComboBox<>(ticketType);
        ticketBox.setBounds(230, 222, 150, 25);
        panel1.add(ticketBox);

        /* this label asks the ticketprice 
         */
        JLabel ticketPrice = new JLabel("Ticket Price:");
        ticketPrice.setBounds(100, 255, 100, 20);
        panel1.add(ticketPrice);

        /* this textfield stores the ticketprice of the visitor
         */
        JTextField ticketPricef = new JTextField("1000");
        ticketPricef.setEditable(false);
        ticketPricef.setBounds(230, 254, 150, 25);
        panel1.add(ticketPricef);

        /* this label asks the artwork name purchased by the visitor 
         * and is put in another panel2
         */
        JLabel artworkName = new JLabel("Artwork Name:");
        artworkName.setBounds(100, 35, 100, 20);
        panel2.add(artworkName);

        /* this textfield stores the artwork name 
         */
        JTextField artworkNamef = new JTextField();
        artworkNamef.setBounds(230, 34, 150, 25);
        panel2.add(artworkNamef);

        /* this label asks the artwork price of the visitor 
         */
        JLabel artworkPrice = new JLabel("Artwork Price:");
        artworkPrice.setBounds(100, 67, 100, 20);
        panel2.add(artworkPrice);

        /* this textfield stores the artworkPrice of the visitor
         */
        JTextField artworkPricef = new JTextField();
        artworkPricef.setBounds(230, 66, 150, 25);
        panel2.add(artworkPricef);

        /* this label asks for the cancellation reason of the product
         */
        JLabel cancelReason = new JLabel("Cancellation Reason:");
        cancelReason.setBounds(100, 99, 150, 20);
        panel2.add(cancelReason);

        /* this textfield stores the
         * cancellation reason provided by the visitor
         */
        JTextField cancelReasonf = new JTextField();
        cancelReasonf.setBounds(230, 98, 400, 25);
        panel2.add(cancelReasonf);

        /* this is a big text area put in another panel3
         */
        JTextArea outputArea = new JTextArea();
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setEditable(false); 

        /*provides a scrollpane to scroll the outputarea
         */
        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBounds(20, 30, 750, 500);
        panel3.add(scroll);

        /* buttons are added in another panel4
         * and this is a log visit button 
         */
        JButton logv = new JButton("log visit");
        logv.setBounds(15,20,200,50); 
        panel4.add(logv); 

        /* this is a add visitor button
         */
        JButton addv = new JButton("Add Visitor");
        addv.setBounds(230,20,200,50); 
        panel4.add(addv); 

        /* this is a Buy product button
         */
        JButton buyp = new JButton("Buy Product");
        buyp.setBounds(445,20,200,50); 
        panel4.add(buyp); 

        /* this is a checkupgrade button 
         */
        JButton checkup = new JButton("Check Upgrade");
        checkup.setBounds(660,20,250,50); 
        panel4.add(checkup); 

        /* this is a calculate discount button
         */
        JButton calculated = new JButton("Calculate Discount");
        calculated.setBounds(925,20,225,50); 
        panel4.add(calculated); 

        /* this is a assign personal art advisor button
         */
        JButton apaa = new JButton("Assign Personal Art Advisor");
        apaa.setBounds(1165,20,300,50); 
        panel4.add(apaa); 

        /* this is a calculate reward point button
         */
        JButton calculaterp = new JButton("Calculate reward Point");
        calculaterp.setBounds(15,85,200,50); 
        panel4.add(calculaterp); 

        /* this is a cancel product button
         */
        JButton cancelp = new JButton("Cancel Product");
        cancelp.setBounds(230, 85,150,50); 
        panel4.add(cancelp); 

        /* this is a clear fields button
         */
        JButton clearf = new JButton("Clear Fields");
        clearf.setBounds(395, 85,150,50); 
        panel4.add(clearf); 

        /* this is a generate bill button
         */
        JButton generateb = new JButton("Generate Bill"); 
        generateb.setBounds(560,85,170,50); 
        panel4.add(generateb); 

        /* this is a read from file button
        */
        JButton rff = new JButton("Read from file"); 
        rff.setBounds(745,85, 165, 50); 
        panel4.add(rff); 


        /* this is a save to file button
         */
        JButton save = new JButton("Save to File"); 
        save.setBounds(925,85,225,50); 
        panel4.add(save); 

        /* this is a display visitor details button
         */
        JButton dvd = new JButton("Display Visitor Details"); 
        dvd.setBounds(1165,85,300,50); 
        panel4.add(dvd); 
        
        

        frame.setVisible(true); // frame is visible

        /* this makes that when the ticket type is selected standard, 
         * the ticketprice is set to 1000 and when selected elite, the ticketprice is set to 2000
         */
        ticketBox.addItemListener(new ItemListener() {
                public void itemStateChanged(ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        String selected = (String) ticketBox.getSelectedItem();
                        switch (selected) {
                            case "Standard":
                                ticketPricef.setText("1000");
                                break;
                            case "Elite":
                                ticketPricef.setText("2000");
                                break;
                        }
                    }
                }
            });

        /* makes the clear field button functional. 
        JOptionPane.showConfirmDialog is used to ask 
        for the confirmation from the user.
        If yes button is clicked then, all the
        fields that are filled will be cleared and the 
        message will pop up
         */

        // CLEAR FIELDS BUTTON - Different Logic Implementation
clearf.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        boolean userConfirmed = (JOptionPane.showConfirmDialog(
            frame,
            "Do you want to reset all input fields?",
            "Reset Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION);
        
        if (userConfirmed) {
            // Clear text components using array approach
            JTextField[] textComponents = {visitorf, namef, contactf, artworkNamef, artworkPricef, cancelReasonf};
            int i = 0;
            while (i < textComponents.length) {
                textComponents[i].setText("");
                i++;
            }
            
            // Reset radio button selection
            genderGroup.clearSelection();
            
            // Reset dropdown selections to first item
            dayBox.setSelectedIndex(0);
            montha.setSelectedIndex(0);
            yeara.setSelectedIndex(0);
            ticketBox.setSelectedIndex(0);
            
            ticketPricef.setText("");
            
            JOptionPane.showMessageDialog(frame, "All fields have been reset!", 
                "Fields Reset", JOptionPane.INFORMATION_MESSAGE);
        }
    }
});

// ADD VISITOR BUTTON - Different Logic Implementation
addv.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            // Collect input data in different variable names
            String inputId = visitorf.getText().trim();
            String visitorName = namef.getText().trim();
            String phoneNumber = contactf.getText().trim();
            String selectedTicket = (String) ticketBox.getSelectedItem();
            String ticketAmount = ticketPricef.getText();
            
            // Check for empty fields using different approach
            boolean hasEmptyFields = false;
            if (inputId.length() == 0) hasEmptyFields = true;
            if (visitorName.length() == 0) hasEmptyFields = true;
            if (phoneNumber.length() == 0) hasEmptyFields = true;
            if (selectedTicket.length() == 0) hasEmptyFields = true;
            if (ticketAmount.length() == 0) hasEmptyFields = true;
            
            if (hasEmptyFields) {
                JOptionPane.showMessageDialog(frame, "All fields must be completed!", 
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Gender validation with different approach
            String selectedGender = "";
            if (mbtn.isSelected()) {
                selectedGender = "Male";
            } else if (fbtn.isSelected()) {
                selectedGender = "Female";
            } else if (obtn.isSelected()) {
                selectedGender = "Others";
            }
            
            if (selectedGender.equals("")) {
                JOptionPane.showMessageDialog(frame, "Please choose your gender!", 
                    "Selection Required", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Parse numbers with different variable names
            int newVisitorId = Integer.parseInt(inputId);
            double ticketPrice = Double.parseDouble(ticketAmount);
            
            // Check for duplicate ID using different approach
            boolean duplicateFound = false;
            int checkIndex = 0;
            while (checkIndex < visitor.size() && !duplicateFound) {
                if (visitor.get(checkIndex).getVisitorId() == newVisitorId) {
                    duplicateFound = true;
                }
                checkIndex++;
            }
            
            if (duplicateFound) {
                JOptionPane.showMessageDialog(frame, "Visitor ID already exists in system!", 
                    "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create date string differently
            String dayValue = String.valueOf(dayBox.getSelectedItem());
            String monthValue = String.valueOf(montha.getSelectedIndex() + 1);
            String yearValue = String.valueOf(yeara.getSelectedItem());
            String registrationDate = dayValue + "/" + monthValue + "/" + yearValue;
            
            // Create visitor object with different approach
            ArtGalleryVisitor createdVisitor = null;
            if (selectedTicket.equals("Standard")) {
                createdVisitor = new StandardVisitor(newVisitorId, visitorName, selectedGender, 
                                                   phoneNumber, registrationDate, ticketPrice, selectedTicket);
            } else if (selectedTicket.equals("Elite")) {
                createdVisitor = new EliteVisitor(newVisitorId, visitorName, selectedGender, 
                                                phoneNumber, registrationDate, ticketPrice, selectedTicket);
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid ticket selection!", 
                    "Selection Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            visitor.add(createdVisitor);
            
            // Build message differently using string concatenation
            String messageText = "";
            messageText = messageText + "New visitor registered successfully!\n";
            messageText = messageText + "ID: " + newVisitorId + "\n";
            messageText = messageText + "Name: " + visitorName + "\n";
            messageText = messageText + "Phone: " + phoneNumber + "\n";
            messageText = messageText + "Gender: " + selectedGender + "\n";
            messageText = messageText + "Registered: " + registrationDate + "\n";
            messageText = messageText + "Pass Type: " + selectedTicket + "\n";
            messageText = messageText + "Cost: Rs " + ticketPrice;
            
            outputArea.setText(messageText);
            JOptionPane.showMessageDialog(frame, "Visitor registration completed!", 
                "Registration Success", JOptionPane.INFORMATION_MESSAGE);
                
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numbers for ID and Price!", 
                "Number Format Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Registration failed: " + ex.getMessage(), 
                "System Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

// BUY PRODUCT BUTTON - Different Logic Implementation  
buyp.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String visitorIdInput = visitorf.getText().trim();
            String productName = artworkNamef.getText().trim();
            String productCost = artworkPricef.getText().trim();
            
            // Validation with different structure
            boolean fieldsComplete = true;
            if (visitorIdInput.isEmpty()) fieldsComplete = false;
            if (productName.isEmpty()) fieldsComplete = false;
            if (productCost.isEmpty()) fieldsComplete = false;
            
            if (!fieldsComplete) {
                JOptionPane.showMessageDialog(frame, "Complete all product information first");
                return;
            }
            
            int searchId = Integer.parseInt(visitorIdInput);
            double itemPrice = Double.parseDouble(productCost);
            
            // Find visitor with different approach
            ArtGalleryVisitor foundVisitor = null;
            int visitorIndex = 0;
            while (visitorIndex < visitor.size()) {
                ArtGalleryVisitor currentVisitor = visitor.get(visitorIndex);
                if (currentVisitor.getVisitorId() == searchId) {
                    foundVisitor = currentVisitor;
                    break;
                }
                visitorIndex++;
            }
            
            if (foundVisitor == null) {
                JOptionPane.showMessageDialog(frame, "No visitor found with this ID");
                return;
            }
            
            // Check and activate visitor if needed
            boolean visitorActive = foundVisitor.getIsActive();
            if (!visitorActive) {
                foundVisitor.logVisit();
            }
            
            // Process purchase
            String purchaseResult = foundVisitor.buyProduct(productName, itemPrice);
            foundVisitor.calculateDiscount();
            foundVisitor.calculateRewardPoint();
            
            // Display result with different format
            String purchaseInfo = "";
            purchaseInfo = purchaseInfo + "Product: " + productName + "\n";
            purchaseInfo = purchaseInfo + "Price: Rs " + itemPrice + "\n";
            purchaseInfo = purchaseInfo + "Buyer: " + foundVisitor.getFullName();
            
            outputArea.setText(purchaseInfo);
            JOptionPane.showMessageDialog(frame, "Purchase completed successfully");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid number in ID or Price fields");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Purchase error: " + ex.getMessage());
        }
    }
});

// LOG VISIT BUTTON - Different Logic Implementation
logv.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String idInput = visitorf.getText().trim();
            
            if (idInput.equals("")) {
                JOptionPane.showMessageDialog(frame, "Visitor ID is required for logging visit!");
                return;
            }
            
            int targetId = Integer.parseInt(idInput);
            boolean visitorFound = false;
            
            // Different loop approach for finding visitor
            int searchPosition = 0;
            while (searchPosition < visitor.size()) {
                ArtGalleryVisitor visitorItem = visitor.get(searchPosition);
                if (visitorItem.getVisitorId() == targetId) {
                    visitorItem.logVisit();
                    
                    String statusText = "";
                    if (visitorItem.getIsActive()) {
                        statusText = "Active";
                    } else {
                        statusText = "Inactive";
                    }
                    
                    String visitInfo = "";
                    visitInfo = visitInfo + "Visit logged for: " + visitorItem.getFullName() + "\n";
                    visitInfo = visitInfo + "Total visits: " + visitorItem.getVisitCount() + "\n";
                    visitInfo = visitInfo + "Status: " + statusText;
                    
                    outputArea.setText(visitInfo);
                    JOptionPane.showMessageDialog(frame, "Visit logged successfully!");
                    visitorFound = true;
                    break;
                }
                searchPosition++;
            }
            
            if (!visitorFound) {
                JOptionPane.showMessageDialog(frame, "Visitor ID not found in system!");
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid visitor ID!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Logging error: " + ex.getMessage());
        }
    }
});

// CANCEL PRODUCT BUTTON - Different Logic Implementation
cancelp.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String idValue = visitorf.getText().trim();
            String productToCancel = artworkNamef.getText().trim();
            String cancellationNote = cancelReasonf.getText().trim();
            
            // Check required fields with different validation
            boolean allFieldsComplete = true;
            if (idValue.isEmpty()) allFieldsComplete = false;
            if (productToCancel.isEmpty()) allFieldsComplete = false;
            if (cancellationNote.isEmpty()) allFieldsComplete = false;
            
            if (!allFieldsComplete) {
                JOptionPane.showMessageDialog(frame, "All cancellation fields are mandatory!", 
                    "Required Information", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int visitorIdentifier = Integer.parseInt(idValue);
            ArtGalleryVisitor targetVisitor = null;
            
            // Find visitor using different approach
            boolean visitorLocated = false;
            int findIndex = 0;
            while (findIndex < visitor.size() && !visitorLocated) {
                ArtGalleryVisitor checkVisitor = visitor.get(findIndex);
                if (checkVisitor.getVisitorId() == visitorIdentifier) {
                    targetVisitor = checkVisitor;
                    visitorLocated = true;
                }
                findIndex++;
            }
            
            if (targetVisitor == null) {
                JOptionPane.showMessageDialog(frame, "Visitor not found! Please register first.", 
                    "Visitor Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Confirmation dialog with different approach
            int userChoice = JOptionPane.showConfirmDialog(frame, 
                "Confirm product cancellation?", "Cancellation Confirmation", 
                JOptionPane.YES_NO_OPTION);
                
            if (userChoice == JOptionPane.YES_OPTION) {
                String cancellationResult = targetVisitor.cancelProduct(productToCancel, cancellationNote);
                
                JOptionPane.showMessageDialog(frame, "Product cancellation processed!", 
                    "Cancellation Complete", JOptionPane.WARNING_MESSAGE);
                
                // Build output differently using concatenation
                String cancellationDetails = "";
                cancellationDetails = cancellationDetails + "Cancelled Item: " + productToCancel + "\n";
                cancellationDetails = cancellationDetails + "Cancellation Reason: " + cancellationNote + "\n";
                cancellationDetails = cancellationDetails + "Total Cancellations: " + targetVisitor.getCancelCount();
                
                outputArea.setText(cancellationDetails);
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid visitor ID format!", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Cancellation failed: " + ex.getMessage(), 
                "Process Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

// GENERATE BILL BUTTON - Different Logic Implementation
generateb.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String visitorIdText = visitorf.getText().trim();
            
            if (visitorIdText.equals("")) {
                JOptionPane.showMessageDialog(frame, "Enter visitor ID to generate bill!");
                return;
            }
            
            int billVisitorId = Integer.parseInt(visitorIdText);
            ArtGalleryVisitor billingVisitor = null;
            
            // Search with different iteration
            boolean recordFound = false;
            int index = 0;
            while (index < visitor.size() && !recordFound) {
                ArtGalleryVisitor currentRecord = visitor.get(index);
                if (currentRecord.getVisitorId() == billVisitorId) {
                    billingVisitor = currentRecord;
                    recordFound = true;
                    
                    // Console output with different format
                    System.out.println("");
                    System.out.println("=== BILLING INFORMATION ===");
                    System.out.println("Visitor ID: " + currentRecord.getVisitorId());
                    System.out.println("Customer Name: " + currentRecord.getFullName());
                    System.out.println("Pass Type: " + currentRecord.getTicketType());
                    System.out.println("Pass Cost: Rs " + currentRecord.getTicketCost());
                    System.out.println("Purchased Artwork : " + currentRecord.getArtworkName());
                    System.out.println("Art Price: Rs " + currentRecord.getArtworkPrice());
                    
                    JOptionPane.showMessageDialog(frame, "Bill generated and printed to console!");
                }
                index++;
            }
            
            if (billingVisitor == null) {
                JOptionPane.showMessageDialog(frame, "No visitor record found!");
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a numeric visitor ID.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Bill generation error: " + ex.getMessage());
        }
    }
});

// DISPLAY VISITOR DETAILS BUTTON - Different Logic Implementation
dvd.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        int totalVisitors = visitor.size();
        if (totalVisitors == 0) {
            outputArea.setText("No visitors registered yet! Please add visitors first.");
            JOptionPane.showMessageDialog(frame, "Visitor list is empty!", 
                "No Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        String visitorInfo = "";
        visitorInfo = visitorInfo + "                 REGISTERED VISITORS                \n\n";
        
        // Different loop structure for display
        int visitorCounter = 1;
        int displayIndex = 0;
        while (displayIndex < visitor.size()) {
            ArtGalleryVisitor visitorRecord = visitor.get(displayIndex);
            
            visitorInfo = visitorInfo + "=== VISITOR #" + visitorCounter + " ===\n";
            visitorInfo = visitorInfo + "ID Number: " + visitorRecord.getVisitorId() + "\n";
            visitorInfo = visitorInfo + "Full Name: " + visitorRecord.getFullName() + "\n";
            visitorInfo = visitorInfo + "Gender: " + visitorRecord.getGender() + "\n";
            visitorInfo = visitorInfo + "Phone: " + visitorRecord.getContactNumber() + "\n";
            visitorInfo = visitorInfo + "Registered On: " + visitorRecord.getRegistrationDate() + "\n";
            visitorInfo = visitorInfo + "Pass Type: " + visitorRecord.getTicketType() + "\n";
            visitorInfo = visitorInfo + "Pass Price: Rs " + visitorRecord.getTicketCost() + "\n";
            visitorInfo = visitorInfo + "Total Visits: " + visitorRecord.getVisitCount() + "\n";
            visitorInfo = visitorInfo + "Active Status: " + visitorRecord.getIsActive() + "\n";
            visitorInfo = visitorInfo + "Cancellations: " + visitorRecord.getCancelCount() + "\n";
            
            // Check artwork purchase with different conditional structure
            String artworkInfo = visitorRecord.getArtworkName();
            boolean hasArtwork = false;
            if (artworkInfo != null) {
                if (!artworkInfo.isEmpty()) {
                    hasArtwork = true;
                }
            }
            
            if (hasArtwork) {
                visitorInfo = visitorInfo + "Owned Artwork: " + artworkInfo + "\n";
                visitorInfo = visitorInfo + "Artwork Value: Rs " + visitorRecord.getArtworkPrice() + "\n";
                visitorInfo = visitorInfo + "Final Amount: Rs " + visitorRecord.getFinalPrice() + "\n";
            } else {
                visitorInfo = visitorInfo + "No artwork purchased yet.\n";
            }
            
            visitorInfo = visitorInfo + "\n";
            visitorCounter++;
            displayIndex++;
        }
        
        visitorInfo = visitorInfo + "Total Registered Visitors: " + totalVisitors + "\n";
        outputArea.setText(visitorInfo);
    }
});

// CHECK UPGRADE BUTTON - Different Logic Implementation (if you have this button)
checkup.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String inputVisitorId = visitorf.getText().trim();
            
            if (inputVisitorId.length() == 0) {
                JOptionPane.showMessageDialog(frame, "Visitor ID required for upgrade check!");
                return;
            }
            
            int upgradeCheckId = Integer.parseInt(inputVisitorId);
            ArtGalleryVisitor upgradeVisitor = null;
            
            // Find visitor with different search pattern
            boolean found = false;
            int i = 0;
            while (i < visitor.size() && !found) {
                ArtGalleryVisitor current = visitor.get(i);
                if (current.getVisitorId() == upgradeCheckId) {
                    upgradeVisitor = current;
                    found = true;
                }
                i++;
            }
            
            if (upgradeVisitor == null) {
                JOptionPane.showMessageDialog(frame, "Visitor not found in system!");
                return;
            }
            
            // Check if Standard visitor using different approach
            boolean isStandardVisitor = (upgradeVisitor instanceof StandardVisitor);
            if (isStandardVisitor) {
                StandardVisitor standardMember = (StandardVisitor) upgradeVisitor;
                boolean upgradeEligible = standardMember.checkDiscountUpgrade();
                
                String upgradeStatus = "";
                if (upgradeEligible) {
                    upgradeStatus = "Eligible for discount upgrade!";
                } else {
                    upgradeStatus = "Not yet eligible for upgrade";
                }
                
                String upgradeMessage = "";
                upgradeMessage = upgradeMessage + "Visitor: " + standardMember.getFullName() + "\n";
                upgradeMessage = upgradeMessage + "Current Visits: " + standardMember.getVisitCount() + "\n";
                upgradeMessage = upgradeMessage + "Upgrade Status: " + upgradeStatus;
                
                outputArea.setText(upgradeMessage);
                JOptionPane.showMessageDialog(frame, "Upgrade check completed!");
            } else {
                JOptionPane.showMessageDialog(frame, "Upgrade check only available for Standard visitors!");
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid visitor ID format!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Upgrade check error: " + ex.getMessage());
        }
    }
});

// CALCULATE DISCOUNT BUTTON - Different Logic Implementation
calculated.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String discountVisitorId = visitorf.getText().trim();
            
            // Early validation return
            if (discountVisitorId.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter visitor ID for discount calculation!");
                return;
            }
            
            int targetVisitorId = Integer.parseInt(discountVisitorId);
            ArtGalleryVisitor discountVisitor = null;
            
            // Search using different approach
            int searchIdx = 0;
            boolean visitorFound = false;
            while (searchIdx < visitor.size() && !visitorFound) {
                ArtGalleryVisitor visitorEntry = visitor.get(searchIdx);
                if (visitorEntry.getVisitorId() == targetVisitorId) {
                    discountVisitor = visitorEntry;
                    visitorFound = true;
                }
                searchIdx++;
            }
            
            if (discountVisitor != null) {
                double calculatedDiscount = discountVisitor.calculateDiscount();
                
                String discountInfo = "";
                discountInfo = discountInfo + "Discount Calculation Results:\n";
                discountInfo = discountInfo + "Visitor: " + discountVisitor.getFullName() + "\n";
                discountInfo = discountInfo + "Discount Amount: Rs " + calculatedDiscount + "\n";
                discountInfo = discountInfo + "Final Price: Rs " + discountVisitor.getFinalPrice();
                
                outputArea.setText(discountInfo);
                JOptionPane.showMessageDialog(frame, "Discount calculated successfully!");
            } else {
                JOptionPane.showMessageDialog(frame, "Visitor ID not found!");
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid numeric ID!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Discount calculation failed: " + ex.getMessage());
        }
    }
});

// CALCULATE REWARD POINTS BUTTON - Different Logic Implementation
calculaterp.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String rewardVisitorId = visitorf.getText().trim();
            
            // Validation with different logic
            boolean validInput = true;
            if (rewardVisitorId.isEmpty()) {
                validInput = false;
            }
            
            if (!validInput) {
                JOptionPane.showMessageDialog(frame, "Visitor ID needed for reward calculation!");
                return;
            }
            
            int rewardCalculationId = Integer.parseInt(rewardVisitorId);
            ArtGalleryVisitor rewardVisitor = null;
            
            // Different search implementation
            int searchIndex = 0;
            boolean visitorLocated = false;
            while (searchIndex < visitor.size()) {
                ArtGalleryVisitor currentVisitor = visitor.get(searchIndex);
                if (currentVisitor.getVisitorId() == rewardCalculationId) {
                    rewardVisitor = currentVisitor;
                    visitorLocated = true;
                    break;
                }
                searchIndex++;
            }
            
            if (rewardVisitor == null) {
                JOptionPane.showMessageDialog(frame, "No matching visitor found!");
                return;
            }
            
            double earnedPoints = rewardVisitor.calculateRewardPoint();
            
            String rewardDetails = "";
            rewardDetails = rewardDetails + "Reward Points Summary:\n";
            rewardDetails = rewardDetails + "Visitor Name: " + rewardVisitor.getFullName() + "\n";
            rewardDetails = rewardDetails + "Total Points Earned: " + earnedPoints + "\n";
            rewardDetails = rewardDetails + "Current Balance: " + rewardVisitor.getRewardPoints() + " points";
            
            outputArea.setText(rewardDetails);
            JOptionPane.showMessageDialog(frame, "Reward points calculated!");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid visitor ID entered!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Reward calculation error: " + ex.getMessage());
        }
    }
});

// ASSIGN PERSONAL ART ADVISOR BUTTON - Different Logic Implementation  
apaa.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        try {
            String advisorVisitorId = visitorf.getText().trim();
            
            if (advisorVisitorId.equals("")) {
                JOptionPane.showMessageDialog(frame, "Visitor ID required for advisor assignment!");
                return;
            }
            
            int advisorCheckId = Integer.parseInt(advisorVisitorId);
            ArtGalleryVisitor advisorCandidate = null;
            
            // Find with different loop structure
            boolean candidateFound = false;
            int pos = 0;
            while (pos < visitor.size() && !candidateFound) {
                ArtGalleryVisitor checkVisitor = visitor.get(pos);
                if (checkVisitor.getVisitorId() == advisorCheckId) {
                    advisorCandidate = checkVisitor;
                    candidateFound = true;
                }
                pos++;
            }
            
            if (advisorCandidate == null) {
                JOptionPane.showMessageDialog(frame, "Visitor not found!");
                return;
            }
            
            // Check Elite status with different conditional
            boolean isEliteVisitor = (advisorCandidate instanceof EliteVisitor);
            if (isEliteVisitor) {
                EliteVisitor eliteMember = (EliteVisitor) advisorCandidate;
                boolean advisorAssigned = eliteMember.assignPersonalArtAdvisor();
                
                String advisorStatus = "";
                if (advisorAssigned) {
                    advisorStatus = "Personal Art Advisor assigned successfully!";
                } else {
                    advisorStatus = "Insufficient reward points for advisor assignment";
                }
                
                String advisorMessage = "";
                advisorMessage = advisorMessage + "Elite Visitor: " + eliteMember.getFullName() + "\n";
                advisorMessage = advisorMessage + "Reward Points: " + eliteMember.getRewardPoints() + "\n";
                advisorMessage = advisorMessage + "Advisor Status: " + advisorStatus;
                
                outputArea.setText(advisorMessage);
                JOptionPane.showMessageDialog(frame, "Advisor assignment process completed!");
            } else {
                JOptionPane.showMessageDialog(frame, "Personal Art Advisor only available for Elite visitors!");
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter valid visitor ID!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Advisor assignment error: " + ex.getMessage());
        }
    }
});

    }
}