package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        handleFreeze(memberships[2], 20);
        handleFreeze(memberships[2], 15);
        handleFreeze(memberships[3], 30);
        handleFreeze(memberships[0], 10);

        double totalFees = 0.0;
        for (Membership membership : memberships) {
            totalFees += membership.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }

    private static void handleFreeze(Membership membership, int days) {
        if (!(membership instanceof Freezable)) {
            System.out.println(membership.getName()
                + ": freezing not available for " + membership.type());
            return;
        }

        Freezable freezable = (Freezable) membership;
        try {
            freezable.freeze(days);
            System.out.println(membership.getName()
                + ": frozen " + days + " day(s)");
        } catch (FreezeLimitException exception) {
            System.out.println(membership.getName() + ": " + exception.getMessage());
        }
    }
}
