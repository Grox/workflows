"""Small deterministic category aggregation."""

def sum_by_category(entries: list[dict]) -> dict[str, int]:
    totals: dict[str, int] = {}
    for entry in entries:
        category = entry["category"]
        totals[category] = totals.get(category, 0) + entry["amount_minor"]
    return totals
