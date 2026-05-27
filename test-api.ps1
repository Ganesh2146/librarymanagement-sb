# Library Management System - Web Application Test Script

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Library Analytics - API Test Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Wait for user confirmation that app is running
Write-Host "Before running this script, ensure the Spring Boot application is running." -ForegroundColor Yellow
Write-Host "Press Enter when the application is ready..." -ForegroundColor Yellow
Read-Host

$baseUrl = "http://localhost:8080/api/analytics"

Write-Host ""
Write-Host "Testing Analytics API Endpoints..." -ForegroundColor Green
Write-Host ""

# Test 1: Health Check
Write-Host "1. Health Check Endpoint" -ForegroundColor Cyan
Write-Host "   GET $baseUrl/health" -ForegroundColor Gray
try {
    $health = Invoke-RestMethod -Uri "$baseUrl/health" -Method Get
    Write-Host "   ✓ Status: $($health.status)" -ForegroundColor Green
    Write-Host "   Timestamp: $($health.timestamp)" -ForegroundColor Gray
} catch {
    Write-Host "   ✗ Failed: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host ""
Start-Sleep -Seconds 1

# Test 2: Quick Summary
Write-Host "2. Quick Summary Endpoint" -ForegroundColor Cyan
Write-Host "   GET $baseUrl/summary" -ForegroundColor Gray
try {
    $summary = Invoke-RestMethod -Uri "$baseUrl/summary" -Method Get
    Write-Host "   ✓ Success!" -ForegroundColor Green
    Write-Host "   Total Books: $($summary.total_books)" -ForegroundColor Gray
    Write-Host "   Books Available: $($summary.books_available)" -ForegroundColor Gray
    Write-Host "   Total Loans: $($summary.total_loans)" -ForegroundColor Gray
    Write-Host "   Active Loans: $($summary.active_loans)" -ForegroundColor Gray
    Write-Host "   Overdue Loans: $($summary.overdue_loans)" -ForegroundColor Gray
    Write-Host "   Return Rate: $($summary.return_rate)" -ForegroundColor Gray
} catch {
    Write-Host "   ✗ Failed: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host ""
Start-Sleep -Seconds 1

# Test 3: Full Analytics Report
Write-Host "3. Full Analytics Report Endpoint" -ForegroundColor Cyan
Write-Host "   GET $baseUrl/report" -ForegroundColor Gray
try {
    $report = Invoke-RestMethod -Uri "$baseUrl/report" -Method Get
    Write-Host "   ✓ Success!" -ForegroundColor Green
    Write-Host ""
    Write-Host "   Report Metadata:" -ForegroundColor Yellow
    Write-Host "   - Title: $($report.report_metadata.report_title)" -ForegroundColor Gray
    Write-Host "   - Generated: $($report.report_metadata.generated_at)" -ForegroundColor Gray
    Write-Host "   - Version: $($report.report_metadata.version)" -ForegroundColor Gray
    
    Write-Host ""
    Write-Host "   Loan Statistics:" -ForegroundColor Yellow
    Write-Host "   - Total Loans: $($report.loan_statistics.total_loans)" -ForegroundColor Gray
    Write-Host "   - Active: $($report.loan_statistics.active_loans)" -ForegroundColor Gray
    Write-Host "   - Returned: $($report.loan_statistics.returned_loans)" -ForegroundColor Gray
    Write-Host "   - Return Rate: $([math]::Round($report.loan_statistics.return_rate, 2))%" -ForegroundColor Gray
    Write-Host "   - Overdue: $($report.loan_statistics.overdue_count)" -ForegroundColor Gray
    
    Write-Host ""
    Write-Host "   Book Availability:" -ForegroundColor Yellow
    Write-Host "   - Total Books: $($report.book_availability.total_books)" -ForegroundColor Gray
    Write-Host "   - Available: $($report.book_availability.books_available)" -ForegroundColor Gray
    Write-Host "   - On Loan: $($report.book_availability.books_on_loan)" -ForegroundColor Gray
    
    if ($report.top_borrowed_books -and $report.top_borrowed_books.Count -gt 0) {
        Write-Host ""
        Write-Host "   Top 5 Borrowed Books:" -ForegroundColor Yellow
        $count = [Math]::Min(5, $report.top_borrowed_books.Count)
        for ($i = 0; $i -lt $count; $i++) {
            $book = $report.top_borrowed_books[$i]
            Write-Host "   $($i+1). $($book.title) - $($book.author) ($($book.total_loans) loans)" -ForegroundColor Gray
        }
    }
    
    if ($report.genre_analytics -and $report.genre_analytics.Count -gt 0) {
        Write-Host ""
        Write-Host "   Genre Analytics:" -ForegroundColor Yellow
        foreach ($genre in $report.genre_analytics) {
            Write-Host "   - $($genre.genre): $($genre.total_books) books, $($genre.total_loans) loans" -ForegroundColor Gray
        }
    }
    
    if ($report.top_active_members -and $report.top_active_members.Count -gt 0) {
        Write-Host ""
        Write-Host "   Top 5 Active Members:" -ForegroundColor Yellow
        $count = [Math]::Min(5, $report.top_active_members.Count)
        for ($i = 0; $i -lt $count; $i++) {
            $member = $report.top_active_members[$i]
            Write-Host "   $($i+1). $($member.name) - $($member.total_loans) loans" -ForegroundColor Gray
        }
    }
    
    if ($report.overdue_loans -and $report.overdue_loans.Count -gt 0) {
        Write-Host ""
        Write-Host "   Overdue Loans: $($report.overdue_loans.Count)" -ForegroundColor Red
        foreach ($loan in $report.overdue_loans) {
            Write-Host "   - $($loan.book_title) (borrowed by $($loan.member_name), $($loan.days_overdue) days overdue)" -ForegroundColor Gray
        }
    }
    
    Write-Host ""
    Write-Host "   Saving full report to file..." -ForegroundColor Cyan
    $report | ConvertTo-Json -Depth 10 | Out-File -FilePath "analytics-report.json" -Encoding UTF8
    Write-Host "   ✓ Saved to: analytics-report.json" -ForegroundColor Green
    
} catch {
    Write-Host "   ✗ Failed: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Test Complete!" -ForegroundColor Green
Write-Host ""
Write-Host "Next Steps:" -ForegroundColor Yellow
Write-Host "1. View the dashboard: http://localhost:8080/analytics-dashboard.html" -ForegroundColor Gray
Write-Host "2. Check the JSON file: analytics-report.json" -ForegroundColor Gray
Write-Host "3. Test in browser: http://localhost:8080/api/analytics/report" -ForegroundColor Gray
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
