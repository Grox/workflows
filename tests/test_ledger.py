import unittest

from src.ledger import FORMAT_VERSION, create_entry
from src.summary import sum_by_category


class LedgerTests(unittest.TestCase):
    def test_format_version_is_positive(self):
        self.assertIsInstance(FORMAT_VERSION, int)
        self.assertGreater(FORMAT_VERSION, 0)

    def test_entry_validation_and_category_normalization(self):
        entry = create_entry(1250, "  alimentos  ")
        self.assertEqual(entry["category"], "alimentos")
        self.assertEqual(entry["amount_minor"], 1250)
        self.assertEqual(entry["format_version"], FORMAT_VERSION)

        uppercase_entry = create_entry(1250, "  ALIMENTOS  ")
        self.assertEqual(uppercase_entry["category"], "alimentos")

    def test_invalid_amount_is_rejected(self):
        with self.assertRaises(ValueError):
            create_entry(0, "alimentos")

    def test_summary_aggregates_by_category(self):
        entries = [
            create_entry(1250, "alimentos"),
            create_entry(300, "transporte"),
            create_entry(750, "alimentos"),
        ]
        self.assertEqual(
            sum_by_category(entries),
            {"alimentos": 2000, "transporte": 300},
        )


if __name__ == "__main__":
    unittest.main()
