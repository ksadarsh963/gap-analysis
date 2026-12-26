# Enterprise Gap Analysis & Competency Evaluation Portal

A full-stack enterprise web application built with **Java 21**, **Spring Boot**, **Spring Security**, **Jakarta Faces (JSF) / PrimeFaces**, **Oracle Database**, and **Bootstrap 5**. It streamlines annual employee competency evaluations, skill-gap tracking, and role-based approval workflows across organizational units and cadres.

---

## Key Features
* **Multi-Tier Role-Based Access Control (RBAC):** Secured with Spring Security, CSRF protection, and two-factor OTP verification across five user roles (Admin, HR, Unit Head, Reporting Officer, and Employee).
* **Interactive Analytics Dashboard:** Real-time KPI tracking and dynamic Chart.js visualizations (Doughnut, Bar, and Polar Area charts) with multi-parameter AJAX filtering by year, unit, cadre, and status.
* **Dynamic Competency Assessment Engine:** Real-time skill-gap calculation, business-rule validation, and a multi-stage submission and approval lifecycle without full page reloads.
* **Modular UI:** Responsive Facelets master templating (`base.xhtml`) combining PrimeFaces DataTables with Bootstrap 5 grids.

---

## Tech Stack
* **Backend:** Java 21, Spring Boot, Spring Security, Spring Data JPA / Hibernate
* **Frontend:** Jakarta Faces (JSF), PrimeFaces, Bootstrap 5, Chart.js, CSS3
* **Database:** Oracle Database
* **Build Tool:** Maven

---

## Screenshots

### Login & OTP Verification
![Login Screen](screenshots/login-page.png)

### Analytics Dashboard
![Dashboard](screenshots/admin-dashboard.png)

### Gap Analysis Assessment
![Assessment](screenshots/employee-details.png)

### Employee List
![List](screenshots/employee-list.png).

---

## Local Setup

1. **Clone the repository**
   ```bash
   git clone [https://github.com/ksadarsh963/gap-analysis.git](https://github.com/ksadarsh963/gap-analysis.git)
   cd gap-analysis
