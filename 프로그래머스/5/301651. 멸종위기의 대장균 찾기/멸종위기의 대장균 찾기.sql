WITH RECURSIVE sub_table AS (
    # 초기값 세팅 (부모가 없는 1세대만 뽑기)
    SELECT ID, PARENT_ID, 1 AS GENERATION
    FROM ECOLI_DATA
    WHERE PARENT_ID IS NULL
    
    # UNION-ALL 을 활용하여 아래로 튜플 이어서 추가
    UNION ALL
    
    # sub_table의 ID와 ECLOI_DATA의 부모가 같은 것 조인
    SELECT D.ID, D.PARENT_ID, S.GENERATION+1
    FROM sub_table AS S
    JOIN ECOLI_DATA AS D
    ON S.ID = D.PARENT_ID
    
)
SELECT COUNT(*) AS COUNT, S1.GENERATION
FROM sub_table AS S1
LEFT JOIN sub_table AS S2 # LEFT 조인을 통해 자식이 없으면 NULL 로 채워 넣기
ON S1.ID = S2.PARENT_ID
WHERE S2.ID IS NULL       # 자식이 NULL 것만 뽑기
GROUP BY S1.GENERATION    # 세대별로 묶기
ORDER BY S1.GENERATION ASC