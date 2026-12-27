# Previous release reference — some historical instructions may refer to the old folder layout

Use the root README for current launch instructions.

# SIT Laboratory Management System — authenticated web application

## Start here
Requires JDK 17 or later (Java and javac on PATH). No external dependencies or database. The web application binds only to 127.0.0.1 and is intended for a local demonstration.

1. Extract the archive. Open the `finished-backend` directory.
2. **Create the first technician account** with `setup-account.bat` on Windows, or `bash setup-account.sh` on Linux/macOS. Run this in an interactive terminal and keep the server stopped. Enter a unique institutional user ID, name, email, department and a password of 12–128 characters. There is no default password.
3. Launch `run.bat` on Windows or `bash run.sh` on Linux/macOS.
4. Visit http://127.0.0.1:8080. Select Laboratory Technician and enter the ID and password you created.
5. In Users, register students, faculty or additional technicians with their institutional IDs and temporary passwords. Share temporary passwords privately. Each new user must change that password before accessing the application. After changing a password, sign in again.
6. Register equipment and consumables using the technician portal. A student's safety clearance and equipment's student access setting must permit borrowing.

For existing integrated state, stop the server and back up `data/lab-state.dat`. The account setup script provisions or resets credentials for an existing active technician. Existing student/faculty accounts can be provisioned through Users > View/edit > Reset password after in-person identity verification, technician password re-verification, and temporary password confirmation. Existing technicians must use the trusted local account setup tool. If existing state contains users but no active technician, the setup script refuses to provision a new one; recover an active technician in the trusted local data administration workflow first. Existing accounts without passwords cannot log in. Do not run account setup concurrently with the server.

## Portals and authorization
- Student: equipment catalogue, own loans and reservations, safety clearance, account/password change.
- Faculty: equipment catalogue, own loans and reservations, inventory reports, account/password change.
- Technician: inventory, consumables, maintenance, all loan returns and waiting lists, user records, activity history, account/password change. Technicians do not borrow or access faculty-only reports. The technician is the trusted account administrator in this local project.

The server verifies the chosen role against the stored user type, not the browser's claim. All actions use the authenticated identity; student/faculty loan and reservation IDs are bound to that identity. Protected pages and mutation handlers both check permissions. Students and faculty can submit public registration requests; only authenticated technicians may approve or reject them. No public technician registration or role switching is provided.

## Authentication implementation
- Passwords are salted PBKDF2-HMAC-SHA256 hashes (600,000 iterations, 16-byte random salt, 256-bit derived key). No plaintext password is serialized.
- Random in-memory sessions expire after eight hours and on server restart. Cookies are HttpOnly and SameSite=Strict. Password changes/resets and deactivation invalidate prior credentials/sessions. Forms use a session-specific CSRF token.
- Five failed logins for one user ID trigger a one-minute per-ID cooldown. A server-wide cap of 60 failed logins per minute remains as an abuse safeguard. These in-memory limits reset on restart. Password re-verification is also throttled per account. Public recovery and registration each have their own server-wide request limits.
- Account state uses the original atomic `BackendState.save` mechanism. User serialization keeps the existing serialVersionUID so old integrated records can be read with new credential fields initially unset. Back up older data first; no migration from legacy fragmented formats is provided.
- This application uses local HTTP, not TLS. Do not expose it publicly. Production deployment would require HTTPS/Secure cookies, durable rate limiting, stronger operational controls and security review. The state file is trusted local Java serialization; never load untrusted state files. Limit filesystem access to the operator.

## Tests
From the project directory:

```
javac -d build backend/*.java
java -cp build InventorySystemTests
python tests/smoke_test.py
```

The HTTP test uses isolated temporary data and real cookies. The original inventory/borrowing/maintenance logic was retained. The authenticated test suite replaces the old unauthenticated smoke test. See `test-results.txt` and `web-test-results.txt`.

## Files
- `src/User.java`: added persisted password hash, temporary-password flag, and credential version.
- `src/PasswordHash.java`: password hashing and verification.
- `src/AccountSetup.java`: trusted local technician provisioning.
- `backend/LabWeb.java`: authentication, authorization, role-specific server-rendered HTML and existing integration routes.
- `web/style.css`: shared design plus login page styling.
- `web/app.js`: table search interaction.
- `setup-account.*`, `run.*`: setup and launch scripts.

The live frontend is server-rendered HTML, not an offline login simulation. It needs the Java process running.

## Final design integration
The approved standalone design was transferred into the authenticated server-rendered pages. It retains the blurred laboratory illustration, transparent SIT logo, horizontal navigation with direction-aware scrolling, compact theme control, and light/dark palettes. Student and faculty catalogues include live record search, category/status filters, counts, detail pages and explicit borrow/reserve submission. Account management remains available as a separate tab. Real actions are server POSTs with existing CSRF and authorization checks. For this update, BackendState.java adds a backward-compatible pending-registration collection; other backend source files are unchanged from the prior final edition.

`frontend/design-preview.html` is the offline reference only; it does not authenticate or persist records. The actual application starts with no example inventory or default credentials. Previous registration release: 41 backend checks, 60 authenticated HTTP checks, and a previous-release state migration check passed. The earlier 10 browser checks are historical, not a fresh test of this release. Direct Chromium loopback navigation was blocked by the test environment; actual Java HTTP responses were fetched separately and rendered with their CSS and JavaScript inline in Chromium for visual and interaction checks. Native browser-to-server navigation, browser storage persistence across real page loads, and Windows launch scripts were not independently verified here. Use the live local app for final acceptance testing. The server is not intended for public deployment.

## Registration and startup update
On the login page, choose Create an account. Students and faculty enter institutional details and a password (12–128 characters). Technicians check identity and eligibility outside the system before approving in Users → Registration requests. Institutional email ownership is not automatically verified. Pending requests are stored in the same atomic data file, with hashed credentials. Approval activates the existing submitted credentials; student safety clearance is initially false. Rejection deletes the pending request so the person can apply again. Duplicate IDs and emails are checked against pending and registered accounts. Registration is limited to ten attempts per minute server-wide and 1,000 pending requests.

The 4.5-second startup animation uses the SIT logo and plays on initial login-page entry or refresh; internal navigation and failed login do not replay it. Reduced-motion preferences skip the animation. No new native browser or Windows launcher testing was performed for this release. This historical registration update preceded the account-management release described below. Email recovery and PWA/network deployment are still not included.

### Historical upgrade instructions (registration release only)
For the current upgrade, use START-HERE.txt and the account-management section below. The previous registration-release process was: stop the server. Back up the entire existing project, especially `data/lab-state.dat`. Extract this archive in a separate location. Copy `src/BackendState.java`, `backend/LabWeb.java`, `web/app.js`, `web/style.css`, and `frontend/design-preview.html` over their matching files in the existing project, or use the complete new project and copy the backed-up `data` directory into it. Do not rerun account setup for an existing technician. Recompile and start with `run.bat` or `run.sh`. If using Eclipse, refresh and clean the project. The old state format was tested with a previous-release fixture. Do not downgrade using the updated state file because earlier code does not preserve pending registrations.


## Account management and local security update — current release

### Upgrade (existing installations)
1. Stop the Java server with Ctrl+C or the Eclipse Console Stop button. Back up the entire existing project, including `data/lab-state.dat`, outside the project folder.
2. Extract the new ZIP into a separate location. In the existing Eclipse project, merge/replace the **whole `src` and `web` folders** with the new versions (there are new Java files). Also copy the root launch scripts, `backup.bat`, `backup.sh`, `.gitignore`, and the updated documentation. **Do not delete or overwrite the existing `data` folder.** The release ZIP contains no data file or actual credentials.
3. Refresh Eclipse (F5), then Project > Clean. Alternatively, run `run.bat` from CMD with a compatible JDK on PATH. Do not create a new account if you already have one. If Windows does not find `javac`, use the same Java PATH setup from your existing installation. Java 25 is acceptable; the code was compiled against Java 17 with OpenJDK 21 for this release.
4. Open http://127.0.0.1:8080, sign in with your existing technician account, and verify that your saved accounts and inventory are present. Do not downgrade with a newly saved state file; keep your original backup for rollback.

### Forgot password (real backend workflow)
Students and faculty select Forgot your password? on the login screen and enter their registered ID, email and role. Requests are stored without a password or reset token. The public response is deliberately the same for matching and nonmatching account details; this is not proof that an account exists or that a request has been approved. Requests do not disable current credentials, duplicate pending requests are coalesced, and requests older than seven days are ineligible. Public recovery is limited to ten requests per minute server-wide and at most 1,000 pending requests.

In the technician portal, go to Users > Password recovery requests > Review request. Verify the claimant's institutional identity **in person**, select Yes for identity verification, enter your own technician password, then enter and confirm a unique temporary password. Deliver it privately to the verified user. The server invalidates their previous sessions and forces them to change their temporary password on next login. Dismiss a request if identity cannot be verified. Direct student/faculty password resets in Users also require these safeguards. Technicians recover their own accounts through the local interactive `setup-account` script with the server stopped; that script is for the trusted computer operator only. No email messages or reset links are sent. The application cannot independently verify an identity card or institutional email ownership; technician verification is essential.

### Profile and preferences
Account is available in every portal. It shows the user's own ID, name, role, email, department, active status, and student-specific year/number/safety clearance. Users can change their full name after confirming their current password. Identity remains keyed by immutable institutional ID; email, role, student number, department, activation and safety clearance are not self-editable. Appearance controls reuse the existing browser-local theme preference. Changing a password requires the old password and new password confirmation. A temporary-password session must change its password before other mutations, including profile changes.

### Local security and data protection
- Existing salted PBKDF2 hashes, HttpOnly/SameSite=Strict cookies, eight-hour session expiry, server-side authorization, CSRF tokens, and atomic state saves are retained.
- Cross-site form requests are rejected using Origin and Fetch Metadata when available. Security headers include no-store, same-origin referrer policy, frame denial, content-type protection and a self-only content security policy.
- Login attempts are rate-limited per user ID (five failures in a one-minute window), with a 60-failure server-wide cap. Sensitive profile/reset/change-password operations require password re-verification with a per-account cooldown. Limits are in-memory and reset after a server restart; they are not a distributed abuse-prevention solution.
- The existing single-thread HTTP executor serializes mutations. Automated tests verified that two simultaneous borrowers cannot check out the same item. `StateLock` prevents a second cooperating server, interactive account setup, or backup utility from opening the same state path concurrently. It is not a multi-server database or general filesystem access control; do not copy or manually modify the state file while the server runs.
- Offline backups are supported: stop the server, then run `backup.bat` (Windows) or `bash backup.sh` (Linux/macOS) from the project folder. The script validates the current state, obtains the state lock, and creates a timestamped backup under `backups/` without overwriting another backup. To restore, stop all application/setup processes, preserve a copy of the current `data/lab-state.dat` elsewhere, and copy the chosen trusted backup to `data/lab-state.dat`. Start the server and check the restored records. Store backups securely; the serialized records contain personal data and password hashes and are not encrypted. Never import an untrusted Java serialized file.
- `.gitignore` excludes state files, backups and compiled/editor artifacts. This is preparation only; nothing has been published to GitHub.

### Verification and deployment limits
Compiled with OpenJDK 21 using `javac --release 17`. The backend suite passed 41 checks, the existing HTTP suite passed 60, and the new account/security suite passed 57. A separate migration test loaded a fixture actually generated by the immediately previous release and verified old credentials, inventory and pending registration compatibility plus recovery persistence. The new suite also verified backup/restore into a temporary separate state and same-state process locking. See `final-backend-tests.txt`, `final-web-tests.txt`, `account-security-tests.txt`, `upgrade-test-results.txt`, and `final-browser-tests.txt`.

To repeat: compile from the project directory (`javac -d build backend/*.java`), run `java -cp build InventorySystemTests`, `python tests/smoke_test.py`, and `python tests/account_security_test.py`. Python is needed only for automated tests, not normal app use. The supplied offline HTML preview is the last approved registration/splash design reference, not an updated simulation of account recovery. Test the new account screens using the live server. The approved splash, navigation, logo, theme and portal layout remain intact. Native browser visual testing and Windows launcher testing were not performed in this environment.

The application deliberately remains bound to localhost with HTTP. HTTPS, Secure cookies, online email recovery, public deployment, full security audit, durable abuse controls, PWA installation and multi-device access are **not complete**. Do not expose this release to the public internet or use it for real institutional sensitive records without further security review. GitHub upload and hosting have not been performed.
