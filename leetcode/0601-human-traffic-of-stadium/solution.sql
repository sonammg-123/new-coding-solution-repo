
WITH traffic AS (
    SELECT
        id,
        visit_date,
        people,
        id - ROW_NUMBER() OVER (ORDER BY id) AS grp
    FROM Stadium
    WHERE people >= 100
),
valid_groups AS (
    SELECT grp
    FROM traffic
    GROUP BY grp
    HAVING COUNT(*) >= 3
)
SELECT
    t.id,
    t.visit_date,
    t.people
FROM traffic t
JOIN valid_groups v
    ON t.grp = v.grp
ORDER BY t.visit_date;
