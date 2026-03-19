 

/** this is another subclass EliteVisitor which 
 *inherits the parentClass ArtGalleryVisitor
 */
    
public class EliteVisitor extends ArtGalleryVisitor{ 
    private boolean assignedPersonalArtAdvisor; //introducing the new attributes 
    private boolean exclusiveEventAccess; 
    
    /** the constructor is created 
     */
    EliteVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType){ 
        super( visitorId,  fullName,  gender,  contactNumber,  registrationDate,  ticketCost,  ticketType); //calling the constructor of the parent class that has the following parameters 
        this.assignedPersonalArtAdvisor = false; //the attributes are set to false
        this.exclusiveEventAccess = false; 
    }

    /** these are the accessors
     */
    public boolean isAssignedPersonalArtAdvisor(){ 
        return assignedPersonalArtAdvisor; 
    } 

    public boolean isExclusiveEventAccess(){  
        return exclusiveEventAccess; 
    } 
    /** these are the methods used to assign thes personal art advisor
     */
    public boolean assignPersonalArtAdvisor(){ 
        if(rewardPoints>5000){ 
            assignedPersonalArtAdvisor = true; 

        }
        return assignedPersonalArtAdvisor; 
    }

    /** this method is used to check if the 
     * visitor has access to exclusive art gallery events 
     */
    public boolean exclusiveEventAccess(){ 
        if(assignedPersonalArtAdvisor){ 
            exclusiveEventAccess = true;  
        } 
        return exclusiveEventAccess; 
    }

    /**overriding the buyproduct() method to
     * help customer to make the purchase
     */
    @Override 
    public String buyProduct(String artworkName, double artworkPrice){
        if(!isActive){ 
            return "You should login before making a purchase."; 
        }
        if(!isBought || !this.artworkName.equals(artworkName)){ 
            
            this. artworkName = artworkName; 
            this.artworkPrice = artworkPrice; 
            this.isBought = true; 
            buyCount++; 
            return "Artwork purchased successfully."; 
        }
        else{ 
            return "You have already purchased this artwork."; 
        }
    }

    /** the overriden calculateDicount() method is used 
     * to calculate the discount on the basis of visitor's type
     */
    @Override 
    public double calculateDiscount(){ 
        if(isBought){ 
            discountAmount = artworkPrice * 0.4; 
            finalPrice = artworkPrice - discountAmount; 
            return discountAmount;  
        } else{  
            return 0; 
        }
    }

    /** the overriden calculateRewardPoint() method is used to 
     * calculate the reward points earned by the customer
     */
    @Override // 
    public double calculateRewardPoint(){ 
        if(isBought){ 
            rewardPoints += finalPrice * 10;
            return rewardPoints;
        }else{ 
            return 0; 
        }
    }

    /** generateBill() is used to generate the bill of the customer 
     **/
    @Override 
    public void generateBill(){ 
        if(!isBought){ 
            System.out.println("No artwork has been purchased to generate bill."); 
        } else{ 
            System.out.println("=========== BILL ===========");
            System.out.println("Visitor ID: " + visitorId);
            System.out.println("Visitor Name: " + fullName);
            System.out.println("Artwork Name: " + artworkName);
            System.out.println("Artwork Price: Rs. " + artworkPrice);
            System.out.println("Discount Amount: Rs. " + discountAmount);
            System.out.println("Final Price: Rs. " + finalPrice);
            
        }
    }

    /**terminateVisitor() is used to terminate the id of the customer
     **/ 
    private void terminateVisitor(){ 
        isActive = false; 
        assignedPersonalArtAdvisor = false; 
        exclusiveEventAccess = false; 
        visitCount = 0; 
        cancelCount = 0; 
        rewardPoints = 0; 
    } 

    /** cancelProduct() method is being overriden which cancels the product 
     * if buyCount is more than 0 and the visitor is terminated if 
     * cancelCount has reached 3 or more
     **/
    @Override
    public String cancelProduct(String artworkName, String cancellationReason){  
        if (cancelCount>=3){ 
            terminateVisitor(); 
            return("Your account has been successfully terminated."); 
        } 
        if(buyCount>0){
            if(this.artworkName.equals(artworkName)){  
             this.artworkName=null; 
             isBought=false; 
             this.refundableAmount = artworkPrice-(0.05*artworkPrice); 
             cancelCount++; 
             buyCount--; 
             this.cancellationReason = cancellationReason;  
             return ("Product cancelled. Refund: RS." + refundableAmount); 
            }else{ 
                return("artworkName doesnot match."); 
            }
        }else{ 
            return ("No product to cancel");
        }
    }
/** display() method is being overriden to display the details of the EliteVisitors. 
*/
    @Override 
    public void display(){ 
        super.display(); //calls the same method in the super class
        System.out.println("Assigned Personal Art Advisor:" + assignedPersonalArtAdvisor); 
        System.out.println("Exclusive Event Access:" + exclusiveEventAccess); 
    } 
}

