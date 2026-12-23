CarePoint update
================
- Removed SMS and OTP functionality completely.
- Patients can search appointments using their booking mobile number.
- Booking page requests available time slots from the backend for the chosen doctor and date.
- Backend rechecks doctor availability and slot occupancy when booking is submitted.
- Twilio dependency and SMS/OTP services have been removed.

Security note: phone-number-only lookup is not identity verification. Do not use this configuration with real patient records.
