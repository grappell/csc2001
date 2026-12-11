
import processing.core.PImage;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Gas extends ActiveAnimatedEntity {

    public static final String GAS_KEY = "gas";
    public static final int GAS_NUM_PROPERTIES = 0;

    public static final int GAS_EFFECT_RADIUS = 1;
    private static final double SPREAD_PERCENT = 0.5;
    private static final double GAS_ACTION_PERIOD = 0.5;
    private static final double GAS_ANIMATION_PERIOD = 0.15;
    private static final double GAS_LIFETIME = 1.3;

    private double remainingLifetime;

    public Gas(String id, Point position, List<PImage> images) {
        super(id, position, images, GAS_ACTION_PERIOD, GAS_ANIMATION_PERIOD);
        this.remainingLifetime = GAS_LIFETIME;
    }

    public static String newId() {
        return "gas_" + UUID.randomUUID();
    }

    @Override
    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {

        this.remainingLifetime -= this.getActionPeriod();
        if (this.remainingLifetime <= 0) {
            world.removeEntity(scheduler, this);
            return;
        }

        if (Math.random() < SPREAD_PERCENT) {
            List<Point> availableTiles = new ArrayList<>();
            for (Point p : getAdjacentTiles(this.getPosition())) {
                if (world.withinBounds(p) && !world.isOccupied(p)) {
                    availableTiles.add(p);
                }
            }

            if (!availableTiles.isEmpty()) {
                Point destination = availableTiles.get(Functions.getIntFromRange(availableTiles.size(), 0));
                Gas newGas = new Gas(newId(), destination, imageStore.getImageList(GAS_KEY));
                world.tryAddEntity(newGas);
                newGas.scheduleActions(scheduler, world, imageStore);
            }
        }

        scheduler.scheduleEvent(this, new Activity(this, world, imageStore), this.getActionPeriod());
    }

    private List<Point> getAdjacentTiles(Point loc) {
        return List.of(
            new Point(loc.x, loc.y - 1),
            new Point(loc.x + 1, loc.y),
            new Point(loc.x, loc.y + 1),
            new Point(loc.x - 1, loc.y)
        );
    }
}
