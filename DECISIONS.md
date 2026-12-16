# DataRx Design Decisions

## 1. Date of birth is a LocalDate, not a String
**Decision:** `dateOfBirth` uses `java.time.LocalDate`.
**Why:** A String accepts invalid dates; `@Past` only works on date types; age calculations for DUR checks need real dates; MySQL stores it as a DATE column.
**Rejected:** String.

## 2. Package-by-feature
**Decision:** Chose to do Package-by-feature type of organization of the code instead of Package-by-layer
**Why:** Because the code would be geared and custom towards what the business needs. Also, everything about the one feature is in one place. So instead of opening multiple different folders like how it would be in the package by layer with this model it would be just in one.
**Rejected:** Package-by-layer.


## 3. ID has no setter
Why: ID has no setter because the id is the patient records permanent identity. 
MySQL assigns it once, when the patient is first saved. If the code had the ability to change the ID, someone in the future
could accidentally point the ID in the system for the patient to another patients profile or even worse possibly override information resulting in lost information.

## 4. EnumType instead of default
Why: The reason for this is to prevent someone in the future from accidentally adding a value to the Gender enum in the java code at START and messing up the gender enum.
The default Enumtype ordinal would store the enum value as a position number in the list, 
so it would be 0, 1 corresponding to male and female. If someone were to add a value like unknown for example to the start 
there wouldnt be anything to catch that so the meaning of those numbers would change. So even though the data hasnt been changed each row would which would be disatorous. 

## 5. IDs being Long and not long (Patient Repository Interface)
/*
The methods are inherited from Jpa repository and Spring data generates the implementation at startup.
The Patient and Long just tell the program which table and which ID type
ALSO!!: The reason why long and not integer is because of the size. Long being 9.2 quintillion and integer being 2.1billion
NOTE:
A brand new patient has id == null until MySQL assigns one, and hibernate checks exactly that to decide if save should insert a new row
or to just update and existing row.
If it was primitive long than it would default to 0.
Sequential IDs can be guessed so the accesss is protected by staff logins and other roles instead. 

THE MAIN ALTERNATIVE IS:
Its UUID.
Pros: they can be generated anywhere without asking the database (useful when microservices create records independently),
and they can't be guessed.
Cons: bigger, harder for humans to read, and slower as an index at large scale.


*/

## 6. findById returns ResponseEntity

The findByID returns response entity instead of just patient because, 
if it were to be just patient we would get a 200 ok status code or a 500 crash when the patient doesn't exist, 
we want to be able to control the status code that gets sent to the user so a missing patient would get a 404 status code instead.


## 7.Validate request bodies with @Valid

When someone sends invalid patient data e.g a 9 digit phone number the status code that they get is 400 Bad request and the 
create patient method never runs because spring immediately rejects with a 400 status code 
and the client has to send in a new request

## 8. Constructor injection for the repository

The controller gets its repository through the constructor instead of creating a new one because, 
spring builds the controller and passes in the repository it generated, 
because I cant instantiate an interface myself and it lets a test pass in a fake repository instead.

## 9. Request DTO for creating patients

Patient Request ignores id because it has no id to put it anywhere. the toPatient method builds a new patient with the id by default being null. So save() always will insert a new row into the MySQL database and assigns the next ID.

It lives in the record because, it makes the controller only focus onto http requests. If i add a field to patient request later the code would be right there and not in a different file. So any other code that needs to call the patient will call the same method and not the constructor.


For the database schema, the ddl- auto reads @not null and @not blank so if they were to be removed mysql would allow nulls. It also adds extra security because when a patient is created, with a wrong field like no last name the entity annotations would stop it from being saved.

## 10. Global error handler for validation errors

RestControllerAdvice handles all of the errors for every controller while a try/catch would handle errors only for the methods.
putIfAbsent only adds an entry if the field dosent have a message yet, the client would get 1 clear message for every field. An empty phone "" fails both @NotBlank and @Pattern. With put, the second message would overwrite the first.
Its better to send your own messages so that the user of the software knows what they did wrong and also to make it so that there isnt information leakage that could potentially help a hacker map the system.




