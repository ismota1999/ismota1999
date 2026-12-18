"""Independent check of the MarginWatch demo. Run: python3 verify.py
Requires Python 3.9+ and a JDK 17+ on PATH. No network or third-party modules.
"""
import csv
import io
import subprocess
from pathlib import Path

HERE = Path(__file__).resolve().parent


def read_prices():
    # Independently enumerate feasible purchases with the sample prices.
    # No order <= 1,000 needs more than 10 packs or 2 cases at positive prices.
    for p in range(11):
        for c in range(3):
            yield (1999 * p + 9161 * c, 100 * p + 500 * c, p, c)


def verify():
    result = subprocess.run(
        ["java", "MarginWatch.java", "--all"], cwd=HERE,
        capture_output=True, check=True, text=True, timeout=60
    )
    table = csv.DictReader(io.StringIO(result.stdout))
    if table.fieldnames != ["demand","packs100","cases500","units","extra","total_cents"]:
        raise ValueError(f"Unexpected fields: {table.fieldnames}")
    rows = list(table)
    if len(rows) != 1000:
        raise ValueError(f"Expected 1000 rows, received {len(rows)}")
    choices = list(read_prices())
    for n, row in enumerate(rows, start=1):
        cents, units, packs, cases = min(x for x in choices if x[1] >= n)
        actual = tuple(int(row[k]) for k in table.fieldnames)
        expected = (n, packs, cases, units, units - n, cents)
        if expected != actual:
            raise ValueError(f"Demand {n}: expected {expected}, received {actual}")
    print("PASS  All 1,000 demand levels match the independent calculation.")
    for n in (400,401,500,501,600,1000):
        r = rows[n - 1]
        print(f"{n:>4} required   {r['packs100']:>2} {'pack ' if r['packs100']=='1' else 'packs'}   {r['cases500']} {'case ' if r['cases500']=='1' else 'cases'}"
              f"   {r['extra']:>2} extra   EUR {int(r['total_cents']) / 100:.2f}")


if __name__ == "__main__":
    verify()
