-- Show each month’s revenue and the previous month’s revenue using LAG.
SELECT to_char(month, 'Mon YYYY') AS mon,
    revenue,
    LAG(revenue) OVER (ORDER BY month) AS prev_month
FROM monthly_sales
ORDER BY month;