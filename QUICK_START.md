# 🚀 QUICK START GUIDE - Web Application

## Start the Application

### Option 1: From IDE (Easiest)
1. Open Eclipse/IntelliJ
2. Navigate to: `src/main/java/com/library/LibraryManagementWebApp.java`
3. Right-click → Run As → Java Application
4. Wait for console message: "APPLICATION STARTED!"

### Option 2: From Command Line
```bash
cd C:\Users\GANESH\eclipse-workspace\libsystem
mvn spring-boot:run
```

---

## 📡 THE ENDPOINT

### Full Analytics Report
```
GET http://localhost:8080/api/analytics/report
```

**Returns**: Complete JSON with all analytics data from database

---

## 🌐 Access Methods

### 1️⃣ In Web Browser (Easiest)
Just open: **http://localhost:8080/api/analytics/report**

### 2️⃣ Dashboard (Best UX)
Open: **http://localhost:8080/analytics-dashboard.html**

### 3️⃣ PowerShell
```powershell
Invoke-RestMethod http://localhost:8080/api/analytics/report
```

### 4️⃣ Test Script
```powershell
.\test-api.ps1
```

---

## 📊 What You Get

The endpoint returns **8 types of analytics**:

1. **Loan Statistics**
   - Total loans, active loans, returned loans
   - Return rate percentage
   - Average loan duration
   - Overdue count

2. **Book Availability**
   - Total books in library
   - Books currently on loan
   - Books available
   - Availability rate

3. **Top Borrowed Books**
   - Ranked by loan frequency
   - Book details (title, author, genre)
   - Total loan count

4. **Genre Analytics**
   - Books per genre
   - Loans per genre
   - Average loans per book in genre

5. **Top Active Members**
   - Ranked by loan frequency
   - Membership type
   - Active vs returned loans

6. **Membership Distribution**
   - Count per membership type
   - Percentage distribution

7. **Overdue Loans**
   - List of overdue books
   - Member names
   - Days overdue

8. **Never Borrowed Books**
   - Books with zero loans
   - Helps identify underutilized inventory

---

## ✅ Verify It's Working

### Quick Test
1. Start the application
2. Open browser
3. Go to: http://localhost:8080/api/analytics/health
4. Should see: `{"status":"UP"}`

### Full Test
1. Go to: http://localhost:8080/api/analytics/report
2. Should see JSON data
3. If empty arrays, you need to add data to database

---

## 📂 Sample Data

To populate with test data:

1. Open: `src/main/java/com/library/AnalyticsDemo.java`
2. Uncomment line 25: `// populateSampleData();`
3. Run `AnalyticsDemo.java`
4. This adds: 10 books, 5 members, 12 loans

---

## 🔧 Troubleshooting

### "Connection refused"
✅ **Solution**: Make sure MySQL is running on localhost:3306

### "Port already in use"
✅ **Solution**: Change port in `application.properties`:
```properties
server.port=9090
```

### "Empty data in response"
✅ **Solution**: Add data to database using AnalyticsDemo or the CLI app

### "Maven not found"
✅ **Solution**: Run from IDE instead (Eclipse/IntelliJ)

---

## 📞 Support

All endpoints return:
- **200 OK**: Success with JSON data
- **500 Error**: Check database connection

Console logs show:
- ✅ Success messages in green
- ❌ Error messages in red
- 📊 Request tracking

---

## 🎯 Mission Accomplished!

Your library system now has:
✅ Modern REST API
✅ Single comprehensive endpoint
✅ Real-time database analytics
✅ Beautiful web dashboard
✅ JSON response format
✅ Production-ready Spring Boot

**Endpoint**: `GET /api/analytics/report`
**Dashboard**: http://localhost:8080/analytics-dashboard.html

---

**Ready to use! 🎉**
