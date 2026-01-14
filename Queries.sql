-- Query 1:

WITH ProductRevenue AS (
    SELECT 
        p.ProductID,
        p.ProductName,
        MONTH(t.Date) AS MonthNumber,
        CASE 
            WHEN DAYOFWEEK(t.Date) BETWEEN 2 AND 6 THEN 'Weekday' 
            ELSE 'Weekend'                                        
        END AS DayType,
        SUM(s.Sales) AS Revenue
    FROM 
        SalesFactTable s
    INNER JOIN 
        Product p ON s.ProductID = p.ProductID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    WHERE 
        YEAR(t.Date) = 2019
    GROUP BY 
        p.ProductID, p.ProductName, MonthNumber, DayType
),
RankedProducts AS (
    SELECT 
        ProductID,
        ProductName,
        MonthNumber,
        DayType,
        Revenue,
        DENSE_RANK() OVER (PARTITION BY MonthNumber, DayType ORDER BY Revenue DESC) AS Ranking
    FROM 
        ProductRevenue
)
SELECT 
    MonthNumber AS Month,
    DayType,
    ProductID,
    ProductName,
    Revenue AS TotalRevenue,
    Ranking
FROM 
    RankedProducts
WHERE 
    Ranking <= 5
ORDER BY 
    MonthNumber, 
    DayType, 
    Ranking;

-- Query 2:

WITH QuarterlyRevenue AS (
    SELECT 
        st.StoreID,
        st.StoreName,
        QUARTER(t.Date) AS Quarter,
        SUM(s.Sales) AS TotalRevenue
    FROM 
        SalesFactTable s
    INNER JOIN 
        Store st ON s.StoreID = st.StoreID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    WHERE 
        YEAR(t.Date) = 2019
    GROUP BY 
        st.StoreID, st.StoreName, Quarter
),
GrowthRate AS (
    SELECT 
        qr.StoreID,
        qr.StoreName,
        qr.Quarter,
        qr.TotalRevenue AS CurrentRevenue,
        LAG(qr.TotalRevenue) OVER (PARTITION BY qr.StoreID ORDER BY qr.Quarter) AS PreviousRevenue,
        CASE 
            WHEN LAG(qr.TotalRevenue) OVER (PARTITION BY qr.StoreID ORDER BY qr.Quarter) IS NULL THEN 0
            ELSE ROUND(
                ((qr.TotalRevenue - LAG(qr.TotalRevenue) OVER (PARTITION BY qr.StoreID ORDER BY qr.Quarter)) /
                LAG(qr.TotalRevenue) OVER (PARTITION BY qr.StoreID ORDER BY qr.Quarter)) * 100, 2
            )
        END AS GrowthRate
    FROM 
        QuarterlyRevenue qr
)
SELECT 
    StoreID,
    StoreName,
    Quarter,
    CurrentRevenue,
    PreviousRevenue,
    GrowthRate AS QuarterlyGrowthRate
FROM 
    GrowthRate
ORDER BY 
    StoreID, Quarter;

-- Query 3:

SELECT 
    st.StoreID,
    st.StoreName,
    sp.SupplierID,
    sp.SupplierName,
    p.ProductName,
    SUM(s.Sales) AS TotalSales
FROM 
    SalesFactTable s
INNER JOIN 
    Store st ON s.StoreID = st.StoreID
INNER JOIN 
    Supplier sp ON s.SupplierID = sp.SupplierID
INNER JOIN 
    Product p ON s.ProductID = p.ProductID
GROUP BY 
    st.StoreID, st.StoreName, sp.SupplierID, sp.SupplierName, p.ProductName
ORDER BY 
    st.StoreName, sp.SupplierName, p.ProductName;

-- Query 4:

WITH SeasonalSales AS (
    SELECT 
        p.ProductID,
        p.ProductName,
        CASE 
            WHEN MONTH(t.Date) IN (3, 4, 5) THEN 'Spring'
            WHEN MONTH(t.Date) IN (6, 7, 8) THEN 'Summer'
            WHEN MONTH(t.Date) IN (9, 10, 11) THEN 'Fall'
            WHEN MONTH(t.Date) IN (12, 1, 2) THEN 'Winter'
        END AS Season,
        SUM(s.Sales) AS TotalSales
    FROM 
        SalesFactTable s
    INNER JOIN 
        Product p ON s.ProductID = p.ProductID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    WHERE 
        YEAR(t.Date) = 2019
    GROUP BY 
        p.ProductID, p.ProductName, Season
)
SELECT 
    ProductID,
    ProductName,
    Season,
    TotalSales
FROM 
    SeasonalSales
ORDER BY 
    ProductName, 
    CASE 
        WHEN Season = 'Spring' THEN 1
        WHEN Season = 'Summer' THEN 2
        WHEN Season = 'Fall' THEN 3
        WHEN Season = 'Winter' THEN 4
    END;

-- Query 5:

WITH MonthlyRevenue AS (
    SELECT 
        st.StoreID,
        st.StoreName,
        sp.SupplierID,
        sp.SupplierName,
        MONTH(t.Date) AS Month,
        SUM(s.Sales) AS TotalRevenue
    FROM 
        SalesFactTable s
    INNER JOIN 
        Store st ON s.StoreID = st.StoreID
    INNER JOIN 
        Supplier sp ON s.SupplierID = sp.SupplierID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    WHERE 
        YEAR(t.Date) = 2019
    GROUP BY 
        st.StoreID, st.StoreName, sp.SupplierID, sp.SupplierName, Month
),
Volatility AS (
    SELECT 
        mr.StoreID,
        mr.StoreName,
        mr.SupplierID,
        mr.SupplierName,
        mr.Month,
        mr.TotalRevenue AS CurrentRevenue,
        LAG(mr.TotalRevenue) OVER (PARTITION BY mr.StoreID, mr.SupplierID ORDER BY mr.Month) AS PreviousRevenue,
        CASE 
            WHEN LAG(mr.TotalRevenue) OVER (PARTITION BY mr.StoreID, mr.SupplierID ORDER BY mr.Month) IS NULL THEN NULL
            ELSE ROUND(
                ((mr.TotalRevenue - LAG(mr.TotalRevenue) OVER (PARTITION BY mr.StoreID, mr.SupplierID ORDER BY mr.Month)) /
                 LAG(mr.TotalRevenue) OVER (PARTITION BY mr.StoreID, mr.SupplierID ORDER BY mr.Month)) * 100, 2
            )
        END AS RevenueVolatility
    FROM 
        MonthlyRevenue mr
)
SELECT 
    StoreID,
    StoreName,
    SupplierID,
    SupplierName,
    Month,
    CurrentRevenue,
    PreviousRevenue,
    RevenueVolatility AS MonthlyRevenueVolatility
FROM 
    Volatility
ORDER BY 
    StoreID, SupplierID, Month;

-- Query 6:

No Multiple Products in the Dataset!

-- Query 7:

SELECT 
    st.StoreName,
    sp.SupplierName,
    p.ProductName,
    SUM(s.Sales) AS TotalRevenue
FROM 
    SalesFactTable s
INNER JOIN 
    Store st ON s.StoreID = st.StoreID
INNER JOIN 
    Supplier sp ON s.SupplierID = sp.SupplierID
INNER JOIN 
    Product p ON s.ProductID = p.ProductID
INNER JOIN 
    Time t ON s.OrderID = t.OrderID
WHERE 
    YEAR(t.Date) = 2019
GROUP BY 
    ROLLUP(st.StoreName, sp.SupplierName, p.ProductName)
ORDER BY 
    st.StoreName, sp.SupplierName, p.ProductName;

-- Query 8:

WITH HalfYearlySales AS (
    SELECT 
        p.ProductID,
        p.ProductName,
        CASE 
            WHEN MONTH(t.Date) BETWEEN 1 AND 6 THEN 'H1'
            WHEN MONTH(t.Date) BETWEEN 7 AND 12 THEN 'H2'
        END AS HalfYear,
        SUM(s.Sales) AS TotalRevenue,
        SUM(tr.Quantity) AS TotalQuantity
    FROM 
        SalesFactTable s
    INNER JOIN 
        Product p ON s.ProductID = p.ProductID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    INNER JOIN 
        Transaction tr ON s.OrderID = tr.OrderID
    WHERE 
        YEAR(t.Date) = 2019
    GROUP BY 
        p.ProductID, p.ProductName, HalfYear
),
YearlySales AS (
    SELECT 
        p.ProductID,
        p.ProductName,
        SUM(s.Sales) AS YearlyRevenue,
        SUM(tr.Quantity) AS YearlyQuantity
    FROM 
        SalesFactTable s
    INNER JOIN 
        Product p ON s.ProductID = p.ProductID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    INNER JOIN 
        Transaction tr ON s.OrderID = tr.OrderID
    WHERE 
        YEAR(t.Date) = 2019
    GROUP BY 
        p.ProductID, p.ProductName
)
SELECT 
    hys.ProductID,
    hys.ProductName,
    hys.HalfYear,
    hys.TotalRevenue AS HalfYearRevenue,
    hys.TotalQuantity AS HalfYearQuantity,
    ys.YearlyRevenue,
    ys.YearlyQuantity
FROM 
    HalfYearlySales hys
INNER JOIN 
    YearlySales ys ON hys.ProductID = ys.ProductID
ORDER BY 
    hys.ProductName, hys.HalfYear;

-- Query 9:

WITH DailyAverageSales AS (
    SELECT 
        p.ProductID,
        p.ProductName,
        AVG(s.Sales) AS DailyAverage
    FROM 
        SalesFactTable s
    INNER JOIN 
        Product p ON s.ProductID = p.ProductID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    GROUP BY 
        p.ProductID, p.ProductName
),
DailySales AS (
    SELECT 
        t.Date,
        p.ProductID,
        p.ProductName,
        SUM(s.Sales) AS DailySales
    FROM 
        SalesFactTable s
    INNER JOIN 
        Product p ON s.ProductID = p.ProductID
    INNER JOIN 
        Time t ON s.OrderID = t.OrderID
    GROUP BY 
        t.Date, p.ProductID, p.ProductName
),
IdentifiedSpikes AS (
    SELECT 
        ds.Date,
        ds.ProductID,
        ds.ProductName,
        ds.DailySales,
        das.DailyAverage,
        CASE 
            WHEN ds.DailySales > 2 * das.DailyAverage THEN 'Outlier'
            ELSE 'Normal'
        END AS Status
    FROM 
        DailySales ds
    INNER JOIN 
        DailyAverageSales das ON ds.ProductID = das.ProductID
)
SELECT 
    Date,
    ProductID,
    ProductName,
    DailySales,
    DailyAverage,
    Status
FROM 
    IdentifiedSpikes
WHERE 
    Status = 'Outlier'
ORDER BY 
    ProductName, Date;

-- Query 10:

-- Drop the view if it exists
DROP VIEW IF EXISTS STORE_QUARTERLY_SALES;
CREATE VIEW STORE_QUARTERLY_SALES AS
SELECT 
    st.StoreID,
    st.StoreName,
    QUARTER(t.Date) AS Quarter,
    SUM(s.Sales) AS TotalSales
FROM 
    SalesFactTable s
INNER JOIN 
    Store st ON s.StoreID = st.StoreID
INNER JOIN 
    Time t ON s.OrderID = t.OrderID
WHERE 
    s.Sales IS NOT NULL  -- Exclude rows with NULL sales
    AND YEAR(t.Date) = 2019 -- Filter for the year 2019
GROUP BY 
    st.StoreID, st.StoreName, QUARTER(t.Date)
ORDER BY 
    st.StoreName, QUARTER(t.Date);


select * from store_quarterly_sales;
