 
/**This is an abstract parent class ArtGalleryVisitor
 * which stores the different fields. 
 * @author (Saugat Panta ) 
 * bluej version(5.4.1)
 */  

/* this is a abstract class to represent a 
 * general visitor to the art gallery
 */ 
public abstract class ArtGalleryVisitor{ 
    /* these are the attributes with protected fields 
     * and are accessible by subclasses directly
     */
    protected int visitorId; 
    protected String fullName; 
    protected String gender; 
    protected String contactNumber; 
    protected String registrationDate; 
    protected double ticketCost; 
    protected String ticketType; 
    protected int visitCount; 
    protected double rewardPoints; 
    protected final int cancelLimit=3; 
    protected int cancelCount; 
    protected String cancellationReason; 
    protected double refundableAmount; 
    protected boolean isActive;
    protected boolean isBought;
    protected int buyCount; 
    protected double finalPrice; 
    protected double discountAmount; 
    protected String artworkName; 
    protected double artworkPrice; 

    /* the constructors with the parameters for the attributes  
     */
    
    ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber,String registrationDate,double ticketCost, String ticketType){ 
        /*assigning these fields with the parameter values 
         */
        this.visitorId= visitorId; 
        this.fullName = fullName; 
        this.gender = gender; 
        this.contactNumber = contactNumber; 
        this.registrationDate = registrationDate; 
        this.ticketCost = ticketCost; 
        this.ticketType = ticketType; 
        //initializing the fields as per the question  
        this.visitCount = 0; 
        this.rewardPoints = 0; 
        this.cancelCount = 0; 
        this.buyCount = 0; 
        this.discountAmount = 0; 
        this.finalPrice = 0; 
        this.cancellationReason = "" ; 
        this.refundableAmount = 0 ;
        this.isActive = false; 
        this.isBought= false; 
    }
    
    /* these are the accessors or getter methods 
    */
    public int getVisitorId(){ 
        return visitorId; 
    } 

    public String getFullName(){ 
        return fullName; 
    } 

    public String getGender(){ 
        return gender; 
    } 

    public String getContactNumber(){ 
        return contactNumber; 
    } 

    public String getRegistrationDate(){ 
        return registrationDate; 
    } 

    public double getTicketCost(){ 
        return ticketCost; 
    } 

    public String getTicketType(){ 
        return ticketType; 
    } 

    public int getVisitCount(){ 
        return visitCount; 
    } 

    public double getRewardPoints(){ 
        return rewardPoints; 
    } 

    public int getCancelCount(){ 
        return cancelCount; 
    } 

    public String getCancellationReason(){ 
        return cancellationReason; 
    } 

    public double getRefundableAmount(){ 
        return refundableAmount; 
    } 

    public boolean getIsActive(){ 
        return isActive; 
    } 

    public boolean isIsBought(){ 
        return isBought; 
    } 

    public double getFinalPrice(){ 
        return finalPrice; 
    } 

    public double getDiscountAmount(){ 
        return discountAmount; 
    } 

    public String getArtworkName(){ 
        return artworkName; 
    } 

    public double getArtworkPrice(){ 
        return artworkPrice; 
    } 
    
    /* these are the mutators or setters
    */
    public void setFullName(String fullName){ 
        this.fullName= fullName; 
    } 

    public void setGender(String gender){ 
        this.gender= gender; 
    } 

    public void setContactNumber(String contactNumber){ 
        this.contactNumber= contactNumber; 
    }

    /* the public method is defined when the visitor visits the gallery
     inside the method, visitCount is increase by 1 and isActive is set to true
     */
    public void logVisit(){ 
        visitCount++; 
        isActive = true; 
    } 

    /* abstract methods are created 
     */
    public abstract String buyProduct(String artworkName, double artworkPrice); 

    public abstract double calculateDiscount(); 
    public abstract double calculateRewardPoint();
    public abstract String cancelProduct(String artworkName, String cancellationReason);
    public abstract void generateBill(); 
    /* this is the display method which display the visitor's details 
     */
    public void display(){ 
        System.out.println("=============Visitor Details ========="); 
        System.out.println("Visitor Id:" + visitorId); 
        System.out.println("Full Name:" + fullName); 
        System.out.println("Gender:" + gender); 
        System.out.println("Contact Number:" + contactNumber);
        System.out.println("Registration Date:" + registrationDate);
        System.out.println("Ticket Cost:" + ticketCost); 
        System.out.println("Ticket Type:" + ticketType); 
        System.out.println("Visit Count:" + visitCount); 
        System.out.println("Reward Points:" + rewardPoints); 
        System.out.println("Cancel Count:" + cancelCount); 
        System.out.println("Cancellation Reason:" + cancellationReason); 
        System.out.println("Refundable Amount:" + refundableAmount); 
        System.out.println("Is Active?" + isActive); 
        System.out.println("Is Bought?" + isBought); 
        System.out.println("Final Price:" + finalPrice); 
        System.out.println("Discount Amount:" + discountAmount); 
        System.out.println("Artwork Name:" + artworkName); 
        System.out.println("Artwork Price:" + artworkPrice); 
    } 
}

    
    
