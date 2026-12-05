# **How Modern Databases Search 10 Million Records So Fast | Database Indexing**

Add image

![image.png](images/20261205_153158_f6cc4162.png)

1. Alg alg technique to optimize out database

2. Problem : find user with this email addess : ranejet16pd@gmai.com

3. database data ko disk m store krta h and data ko wo pages m store krta h

4. Db have 100M rows and 1M pages

5. Agar hamne indesing nbi lga rkhi h h to pehle ek ek page aayega RAM me disk s and check hoga and agr us page m ni mila to other page aayega and so on

## We use indexing

Add image

![image.png](images/20261205_151056_84181440.png)

> Do not make index on every column it depends ki hamara query pattern kya h

-> Indexing ka bs ita tradeOff ha ki wo write ko more expensive bna deta h and storage b jyada leta h

How read faster : Index lagane k bad RAM m sirgf whi page aayega jis m wo data ho and hame easily mil jayega

# B-TREE INDEXING

> It is tree based data structure thats keeps keys sorted and allows efficient searching, insertion and deletion

Add image

![image.png](images/20261205_152241_5e8bef6c.png)

Har step me hamara search space kam hota ja rha h yha indexing hamne age k column p lagai h

# HASH INDEXING

Add image

![image.png](images/20261205_152601_85e28b41.png)

> Hash index bhut fast h . but ye rearly use hota h prod m .

--> Exact match m bhut accha kam krega but range query h wha efficient kam ni krega

# GOOHASHING

it is used in uber , google map or zomato

like user open the restorant and wants to find resturants nearby of their current location
