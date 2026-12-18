# MarginWatch | Supplier price and margin analysis

**Which price increases are worth negotiating first?** In this packaging example, a 5% increase on cotton totes costs €313.50 a month. A 19% increase on barcode labels costs €113.30. The difference is how much the buyer orders.

[Watch the 21-second demo](media/MarginWatch.mp4?raw=true) · [Read the PDF report](Reports/Report.pdf) · [Download the Excel workbook](Reports/Report.xlsx?raw=true) · [Explore the CSV](Reports/Products.csv)

![MarginWatch showing 50 products, 44 matches, a 34.5% average gross margin and a monthly cost increase of €924.65](media/overview.jpg)

This is a portfolio demonstration using **two fictional suppliers and 50 products**. The screenshots come from the working application. All prices exclude VAT.

## Where the money goes

MarginWatch converts each pack price to a unit cost, compares the offers and ranks the changes by monthly impact. At the same purchase volume, the 44 matched products would cost **€924.65 more per month**. Average gross margin would fall from 36.5% to 34.5% at unchanged selling prices.

| Product | Unit cost before → after | Monthly units | Extra cost per month |
| --- | ---: | ---: | ---: |
| Cotton tote | €1.90 → €1.995 | 3,300 | €313.50 |
| Honeycomb paper | €8.49 → €9.34 | 140 | €119.00 |
| Barcode labels | €2.71 → €3.225 | 220 | €113.30 |

**First negotiation priority** — Ask the supplier to hold the cotton tote price. Keeping it at €1.90 would reduce the projected monthly increase to **€611.15** if all other terms stayed the same.

![Product comparison ranked by monthly purchasing cost change](media/prices.jpg)

## How uncertain matches affect the answer

The initial report includes 26 cost increases, 14 decreases and four unchanged prices. Four possible matches need a human check and two products have no reliable match. All six stay outside the totals.

For example, the suppliers list a double-wall box under different codes. Both packs contain 25 boxes. The buyer still needs to confirm the dimensions and specifications.

![Review queue comparing BX-1004 at €60 per pack with ALT-383 at €64.80 per pack](media/review.jpg)

If the products are equivalent, the difference is €4.80 per pack, or €0.192 per box. At 200 boxes a month, confirming the match adds **€38.40**. The demo ends at **45 matches and €963.05**. The downloadable reports preserve the original 44-match comparison so the buyer can review the decision.

![Revised monthly cost estimate after one additional match](media/confirmed.jpg)

## What the buyer receives

- **[Excel workbook](Reports/Report.xlsx?raw=true)** with a summary, row-by-row comparisons, source references, match reasons and unused offers.
- **[PDF report](Reports/Report.pdf)** for reviewing cost changes and margin impact with the purchasing team.
- **[CSV table](Reports/Products.csv)** for further analysis or import into another system.

The sample inputs are the [Northline baseline](Inputs/Northline.xlsx?raw=true), [Atlas offer](Inputs/Atlas.xlsx?raw=true) and [optional sales catalogue](Inputs/Sales-optional.csv). The catalogue repeats the baseline selling prices and volumes to demonstrate a separate input.

Monthly estimates use unrounded unit cost changes multiplied by monthly units. Gross margin is the share of the selling price left after unit cost. The average gives each matched product with a selling price equal weight. Freight, order minimums and whole-pack rounding are excluded from the monthly estimate.

## Check the pack-size decision

The lower unit price can still require more cash upfront. For the sample kraft bag (BG-1011), a pack of 100 costs €19.99 and a case of 500 costs €91.61.

| Bags required | Lowest-cost purchase | Extra bags | Spend |
| ---: | --- | ---: | ---: |
| 400 | Four packs | 0 | €79.96 |
| 401 | One case | 99 | €91.61 |
| 600 | One case and one pack | 0 | €111.60 |

The [Java calculator](verification/MarginWatch.java) is a standalone example. The [Python test](verification/verify.py) independently checks the lowest-cost combination for every demand level from 1 to 1,000. Run either command from the verification folder with JDK 17+ and Python 3.9+.

```sh
java MarginWatch.java 400 401 600
python3 verify.py
```

The commercial application remains private. The sample reports and verification scripts work without an account.
