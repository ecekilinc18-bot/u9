
package h2;

import java.util.ArrayList;

    public class Bus {
        public ArrayList<Passenger> passengers;

        public Bus() {
            passengers = new ArrayList<>();
        }

        public void enterBus(Passenger p) {
            passengers.add(p);
        }

        private void exitBus() {
            for (int i = 0; i < passengers.size(); i++) {
                Passenger p = passengers.get(i);
                if (p.visited == p.planned) {
                    passengers.remove(i);
                    i--;
                }
            }
        }

        public void nextStop(Passenger[] boarding) {
            for (Passenger p : passengers) {
                p.visited++;
            }

            exitBus();

            for (Passenger p : boarding) {
                passengers.add(p);
            }
        }

        public void nextStop() {
            for (Passenger p : passengers) {
                p.visited++;
            }
            exitBus();
        }

        public ArrayList<Passenger> findPassengersWithoutTickets() {
            ArrayList<Passenger> removed = new ArrayList<>();

            for (int i = 0; i < passengers.size(); i++) {
                Passenger p = passengers.get(i);
                if (!p.ticket) {
                    removed.add(p);
                    passengers.remove(i);
                    i--;
                }
            }
            return removed;
        }

        public void transferPassengers(Bus otherBus, String[] passengerNames) {
            for (String name : passengerNames) {
                for (int i = 0; i < passengers.size(); i++) {
                    Passenger p = passengers.get(i);
                    if (p.name.equals(name)) {
                        otherBus.enterBus(p);
                        passengers.remove(i);
                        break;
                    }
                }
            }
        }
    }


