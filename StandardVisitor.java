 

/** this is a subclass StandardVisitor which    
 *inherits the parent class ArtGalleryVisitor
 **/
public class StandardVisitor extends ArtGalleryVisitor{     
    private boolean isEligibleForDiscountUpgrade; 
    private final int visitLimit = 5;
    private float discountPercent; 

    /** this is a constructor 
     */

    public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType){ 
        super(visitorId, fullName, gender, contactNumber, registrationDate, ticketCost, ticketType); // a call is made to the superclass constructor using super keyword.
        this.isEligibleForDiscountUpgrade = false; // initialized to false
        this.discountPercent = 0.10f; //initialized to 0.10
    } 

    /** these are accessor methods
     */ 
    public boolean isIsEligibleForDiscountUpgrade(){ 
        return isEligibleForDiscountUpgrade; 
    } 

    public int getVisitLimit(){ 
        return visitLimit; 
    } 

    public float getDiscountPercent(){ 
        return discountPercent;
    } 

    /** this method checks if the visitor is eligible for discount upgrade 
     */
    public boolean checkDiscountUpgrade(){ 
        if (visitCount>=5){ 
            isEligibleForDiscountUpgrade= true; 
            discountPercent = 0.15f; 
        } 
        return isEligibleForDiscountUpgrade; 
    } 

    @Override 
    public String buyProduct(String artworkName, double artworkPrice){ // buyproduct method implemented from the parent class 
        if(isActive == false){ 
            return "You must login before making a purchase."; // if it satisfies, the system asks to login before making a purchase. 
        }

        if (!isBought || this.artworkName == null || !this.artworkName.equals(artworkName)){ 
            this.artworkName = artworkName; 
            this.artworkPrice = artworkPrice; 
            this.isBought = true; 
            this.buyCount++; 
            return "Purchase successful for artwork:" + artworkName; 
        } 
        else{ 
            return "You have already purchased this artwork.";  
        }
    } 

    /** the calculateDiscount() method is being overriden 
     * inside the method, the dicount amount is calculated and returned if the product is bought 
     */
    @Override 
    public double calculateDiscount(){  
        if(isBought== true){ 
            checkDiscountUpgrade(); 
            discountAmount = artworkPrice*discountPercent;
            finalPrice = artworkPrice - discountAmount; 
            return discountAmount; 
        } 
        return 0; // if the product has not been bought, no need to calculate the discount amount 
    }

    /** the rewardPoint() method is being overriden 
     * inside the method, the rewardpoint is calculated and returned 
     */
    @Override 
    public double calculateRewardPoint(){ 
        if(isBought==true){ 
            rewardPoints+=finalPrice * 5; 
            return rewardPoints; 
        } 
        return 0; // if the product is not bought, then no need to calculate the reward points 
    }

    /** the generateBill() method is being overriden 
     * which generates the bill if the purchase is made. 
     */
    @Override 
    public void generateBill(){  
        if (isBought==false){  
            System.out.println("There is no purchase to generate a bill."); 
        }else{ 
            System.out.println("=================BILL============="); 
            System.out.println("Visitor ID: " + visitorId);
            System.out.println("Visitor Name: " + fullName);
            System.out.println("Artwork Name: " + artworkName);
            System.out.println("Artwork Price: Rs. " + artworkPrice);
            System.out.println("Discount Amount: Rs. " + discountAmount);
            System.out.println("Final Price: Rs. " + finalPrice);

        }
    }

    /** the new private method terminateVisitor() is created
     */
    private void terminateVisitor(){ 
        // initializing the fields 
        isActive = false; 
        isEligibleForDiscountUpgrade = false; 
        visitCount = 0; 
        cancelCount = 0; 
        rewardPoints = 0; 
    }

    /* cancelProducts() method is being overriden which cancels the product 
     * if buyCount is more than 0 and the visitor is terminated if 
     * cancelCount has reached 3 or more.
     */
    @Override 
    public String cancelProduct(String artworkName, String cancellationReason){ 
        if (cancelCount>=3){ 
            terminateVisitor(); 
            return("Your account has been successfully terminated."); 
        }

        if(buyCount>0){ 
            if(this.artworkName.equals(artworkName)){ 
                this.refundableAmount = artworkPrice-(artworkPrice*0.1); 
                rewardPoints -= finalPrice*5; 
                this.artworkName = null;
                this.isBought= false; 
                this.buyCount--; 
                this.cancelCount++; 
                this.cancellationReason = cancellationReason; 
                return ("Product cancelled. Refund: RS." + refundableAmount); 
            }else{
                return("artworkName doesnot match.");      
            }
        } 
        else{
            return "No product to cancel.";
        }
    }

    /** the display() method is being overriden which will display the visitor's details
     */

    @Override 
    public void display(){ 
        super.display(); // super keyword will call the constructor from the parent class which will display the details of the visitor in the parent class. 
        System.out.println("Eligible for Discount Upgrade: " + isEligibleForDiscountUpgrade); 
        System.out.println("Visit Limit for Upgrade:" + visitLimit); 
        System.out.println("Current Discount Percentage:" + (discountPercent * 100)+"%");
    }
}

        
    
