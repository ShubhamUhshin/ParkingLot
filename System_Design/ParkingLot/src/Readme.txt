This is a System Design Project for Parking Lot.

1. Requirement Gathering
    A Parking Lot Design would allow Vehicles to Enter the Parking Lot, Provide them an entry ticket,
    give them a parking spot.
    Upon Exit, the System calculates the fare, processes the payment, free the parking spot.

    A. Functional Requirements:
        i) Entry Flow
            - A vehicle enters the Parking Lot.
            - Generate a Parking Ticket for the Vehicle and assign a Parking Spot based upon the Vehicle Type
            - Mark the allocated spot as Occupied.
            - Return an Entry Status as SUCCESS/FAILURE

        ii) Exit Flow
            - Validate the Ticket (To avoid duplicate Tickets)
            - Calculate Parking Fare based on Vehicle type
            - Process the Payment
            - Free the Parking Spot
            - Return Exit Status as SUCCESS/FAILURE

        iii) Admin Flow
            - Add/Update/Delete Parking Spot and Floor
            - Update Price (Hourly Rate and Flat Price)
            - View Current Parking Status
            - Manually override Parking Slot Status (For Payment Failure/Exit API Failure)

    B. Non-functional Requirement
        i) Scalability: Multiple Parking lots/Thousands of Parking Slots
        ii) Consistency: Accurate slot status all the time
        iii) Availability: Entry/Exit should work even if payment fails
        iv) Latency: Low Latency for Ticket Generation Process
        v) Extensibility: Easily add new Vehicle Types and Payment Gateways
        vi) Security: Role based access for Admin

    Edge Cases to Consider
        i. Ticket Lost
        ii. Duplicate Ticket
        iii. Payment Failure
        iv. Slot status incorrect
        v. System Clock Mismatch

2. Core Entities
    i) Vehicle
            vehicleId: UUID [PK]
            vehicleNum: String
            vehicleType: Enum [BIKE, CAR, EV]

    ii) ParkingSlot
            parkingSlotId: UUID [PK]
            floor: int
            type: Enum [BIKE, CAR, EV]
            isOccupied: String boolean

    iii) Ticket
            ticketId: UUID [PK]
            entryTime: Timestamp
            vehicleID: UUID [FK]
            slotID: UUID [FK]
            isActive: boolean

    iv) Floor
            floorId: UUID [PK]
            floorNumber: int
            slots: List<ParkingSlot>

    v) Receipt
            receiptId: UUID [PK]
            ticketID: UUID [FK]
            fare: Double
            exitTime: TimeStamp
            paymentStatus: enum [FAILED, PENDING, SUCCESS] [FK]

    vi) Payment
            paymentId: UUID [PK]
            ticketID: UUID [FK]
            amount: Double
            gateway: enum [CASH, BHIM, PHONEPAY]
            status: enum [FAILED, PENDING, SUCCESS]

    vii) Pricing Rule
            pricingRuleId: UUID [PK]
            flatRate: Double
            ratePerHour: Double
            vehicleType: enum [BIKE, CAR, EV]
            ruleType: enum [FLAT, HOURLY]

    DTO's (Data Transfer Objects)
    viii) EntryResult
            status: boolean
            ticket: Ticket (if successful)
            message: String

    ix) ExitResult
            status: boolean
            receipt: Receipt (if successful)
            message: String

3. Discuss Interaction Flow
    A.  Entry Flow
            Scenario : Car enters
                i. Slot allocation
                ii. Parking Ticket Creation

    B.  Exit Flow
            Scenario : Car is leaving
                i. Check if the ticket is valid
                ii. Calculate Fare
                iii. Payment Processing
                iv. Receipt Creation
                v. Free the Slot
                vi. Ticket Deactivation

    C.  Admin Flow
            Scenario : Admin Responsibilities
                i. CRUD Slots
                ii. CRUD Floor
                iii. CRUD Tickets
                iv. CRUD on Receipt
                v. CRUD on Payment
                vi. CRUD on Pricing Rules

3. Interaction Flow
    Client UI
    Controller -> Entry Point For APIs
    Service -> Business Logic
    Repository ->
    Domain -> Defined constructors etc.

    A.  Controllers
            i. Entry Controller
                - EntryResult vehicleEnter (String vehicleNumber, VehicleType vehicleType)

            ii. Exit Controller
                - ExitResult vehicleExit (uuid ticketId)

            iii. Admin Controller
                - void addSlots (int floorNumber, VehicleType slotType)
                - void addFloors (int floor)
                - void addPricing (VehicleType vehicleType, double flatRate, double hourlyRate)
                - void updateHourlyPrice (VehicleType vehicleType, double hourlyRate)
                - void updateFlatPrice (VehicleType vehicleType, double flatRate)
                - void removeSlots (int floorNumber, VehicleType slotType, uuid slotId)
                - void removeFloor (int floorNumber, uuid floorId)


