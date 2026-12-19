/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lhm.model;
import lhm.channel.INotificationChannel;
public class EstimateNotification extends Notification {
//33126924@izath
    private String estimateId;
    private String procedureSummary;
    private double estimatedCost;
    private String quoteExpiryDate;

    public EstimateNotification(
            String recipient,
            String estimateId,
            String procedureSummary,
            double estimatedCost,
            String quoteExpiryDate,
            INotificationChannel channel) {

        super(recipient, channel);

        this.estimateId = estimateId;
        this.procedureSummary = procedureSummary;
        this.estimatedCost = estimatedCost;
        this.quoteExpiryDate = quoteExpiryDate;
    }

    public String getEstimateId() {
        return estimateId;
    }

    public String getProcedureSummary() {
        return procedureSummary;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public String getQuoteExpiryDate() {
        return quoteExpiryDate;
    }

    public String prepareMessage() {
        return "Treatment: " + procedureSummary
                + ". Estimated cost: AED " + estimatedCost
                + ". Quote valid until: " + quoteExpiryDate + ".";
    }

    @Override
    public String getMessage() {
        return "Treatment cost estimate: " + prepareMessage();
    }
}