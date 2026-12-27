"""Canonical record contract for the Grox test project."""

FORMAT_VERSION = 1


def create_entry(amount_minor: int, category: str) -> dict:
    if type(amount_minor) is not int or amount_minor <= 0:
        raise ValueError("amount_minor must be a positive integer")
    normalized_category = category.strip().casefold()
    if not normalized_category:
        raise ValueError("category must not be empty")
    return {
        "format_version": FORMAT_VERSION,
        "amount_minor": amount_minor,
        "category": normalized_category,
    }
