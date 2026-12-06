package cm.buslink.domain;


public class Route {
//Route class represents a route with a unique identifier, departure location, destination location, and distance between the two locations.
    private String routeId;
    private String departure;
    private String destination;
    private double distance;

    public Route(String routeId, String departure, String destination, double distance) {

        setRouteId(routeId);
        setDeparture(departure);
        setDestination(destination);
        setDistance(distance);
    }

    public String getRouteId() {
        return routeId;
    }
//Sets the route ID after validating that it is not null or empty. If the validation fails, an IllegalArgumentException is thrown.
    public void setRouteId(String routeId) {
        if (routeId == null || routeId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Route ID cannot be empty"
            );
        }

        this.routeId = routeId.trim();
    }

    public String getDeparture() {
        return departure;
    }
//Sets the departure location after validating that it is not null or empty. If the validation fails, an IllegalArgumentException is thrown.
    public void setDeparture(String departure) {
        if (departure == null || departure.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Departure cannot be empty"
            );
        }

        this.departure = departure.trim();
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Destination cannot be empty"
            );
        }

        this.destination = destination.trim();
    }

    public double getDistance() {
        return distance;
    }
//Sets the distance after validating that it is greater than zero and not NaN or infinite. If the validation fails, an IllegalArgumentException is thrown.
    public void setDistance(double distance) {
        if (distance <= 0 || Double.isNaN(distance)
                || Double.isInfinite(distance)) {
            throw new IllegalArgumentException(
                "Distance must be greater than zero"
            );
        }

        this.distance = distance;
    }
}