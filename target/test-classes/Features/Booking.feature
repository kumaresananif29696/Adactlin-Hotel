Feature: To Book the hotel for Adactin application
Scenario Outline: To select the loation days and room type
Given to lauch the web browser
When To select the location
And To select the Hotel
And To select the Rooms type
And To select No of Rooms
And To select the <checkindate> locationcheckindate
And To select the <checkoutdate>locationcheckoutdate
And To select the Adultrooms
And To select the Childrooms
And To select the search option
Then To Quit the Browser




Examples:

| checkindate   |  checkoutdate    | 
| 10/14/2025    | 10/15/2025       |
| 10/16/2025    | 10/17/2025       |