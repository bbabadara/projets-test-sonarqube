"""
L10 - Exemple Python pour l'analyse multi-langages
"""

from typing import List, Optional
import re


class ProductManager:
    """Gestionnaire de produits pour l'exercice multi-langages."""

    def __init__(self):
        self.products: List[dict] = []

    def add_product(self, name: str, price: float, category: str) -> None:
        """Ajouter un produit."""
        self.products.append({
            "name": name,
            "price": price,
            "category": category
        })

    def find_by_category(self, category: str) -> List[dict]:
        """Trouver les produits par catégorie."""
        return [p for p in self.products if p["category"] == category]

    def find_by_price_range(self, min_price: float, max_price: float) -> List[dict]:
        """Trouver les produits par fourchette de prix."""
        return [
            p for p in self.products
            if min_price <= p["price"] <= max_price
        ]

    def validate_price(self, price: float) -> bool:
        """Valider un prix."""
        return price > 0 and isinstance(price, (int, float))

    def calculate_total(self, category: Optional[str] = None) -> float:
        """Calculer le total des prix."""
        if category:
            products = self.find_by_category(category)
        else:
            products = self.products

        return sum(p["price"] for p in products)

    def generate_report(self) -> str:
        """Générer un rapport."""
        report = "Product Report\n"
        report += "=" * 40 + "\n\n"

        for product in self.products:
            report += f"Name: {product['name']}\n"
            report += f"Price: ${product['price']:.2f}\n"
            report += f"Category: {product['category']}\n\n"

        return report
