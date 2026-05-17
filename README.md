# Auth-Enabled-Web-App

## Problem Breakdown
- Users need to access a protected page
- The web app needs to have:
    1. username + password login - for admin users
    2. SSO login - for other users
- Admin users manage how the users access the page

### Assumptions
- Admins are predefined and already in the system.
- Sign up == SSO log in for non-admin users.

## Technologies & Tools
- Spring Boot + Spring Security : due to familiarity
- H2 database : for ease of implementing the system, can move to a proper database easily after testing
- Thymleaf : due to time limitation

## Implementation Steps
### 1. Google OAuth
- Configured using Google Cloud Platform.
- Authorized redirect url : `http://localhost:8080/login/oauth2/code/google`

### 2. DB
- H2 in memory DB to implement and test setup.

### 3. Spring Security
- Manages accessibility of pages.
- Authenticates both local user and oauth user.

### 4. APIs
#### AuthControllers
- `/login` : admins should use username + password, other users sso.
- `/dashboard` : protected page - only users permitted by admin can access.
- `/access-denied` : common error page.

#### AdminControllers
- `admin/users` : view users and manage status
- `admin/users/{id}/approve` : approve users

### 5. UI
- login page : provides login for both admin and other users.
- dashboard : the protected page.
- access-denied : an error page.
- admin/users : user management page for admins.

## Program Flow
- When the Spring Boot application is run, admin data is initialized to the DB.
- Visit url : `http://localhost:8080/login`
- Log in :
-     admin : admin / admin123
-     other : Log in with Google
- Non-admin users will be redirected to the access-denied page until the admin approves them.
- Admin users can view the dashboard and manage user approval status.
- Once approved the non-admin users will also be able to view the dashboard.

Login Page:<img width="1440" height="813" alt="Login Page" src="https://github.com/user-attachments/assets/f89cfbb7-2bee-4c3e-9d02-8414a8e332d3" />
User Pending Admin Approval (SSO Login): <img width="1440" height="813" alt="Awaiting Admin Approval" src="https://github.com/user-attachments/assets/491c63f5-3a13-4338-9cff-18c8816623d5" />
Dashboard Admin: <img width="1440" height="814" alt="Admin Dashboard" src="https://github.com/user-attachments/assets/b891709a-8f98-4986-bd7e-3435caba6d6d" />
Admin User Management: <img width="1440" height="813" alt="User Management" src="https://github.com/user-attachments/assets/4fd59012-fa50-4e3d-9cdd-d5abed00e52f" />
Admin User Approval: <img width="1440" height="813" alt="User Approval" src="https://github.com/user-attachments/assets/19e59e8a-bdc3-4381-8220-57b0577c480b" />
SSO Sign In After Approval: <img width="1440" height="815" alt="SSO Sign In After Approval" src="https://github.com/user-attachments/assets/83f6f9e2-8cad-4f21-afbd-d4099b07768a" />





## Future Work
- Admins can alter user role and allow username + password sign in for other users.
- Session management
- Authorization : Currently the system contains two roles, this can be extended to have other roles "viewer", "editor", etc. The role value would be stored in the database and access will be controlled using spring security rules (A role hierarchy can also be implemented this way). Additionally method level security can also be implemented by using annotaations such as `@PreAuthorize`

