// L10 - Exemple TypeScript pour l'analyse multi-langages

interface User {
  id: number;
  name: string;
  email: string;
}

/**
 * Service utilisateur en TypeScript.
 * Exemple pour l'analyse SonarQube multi-langages.
 */
export class UserService {
  private users: User[] = [];

  /**
   * Ajouter un utilisateur.
   */
  addUser(user: User): void {
    this.users.push(user);
  }

  /**
   * Trouver un utilisateur par ID.
   */
  findById(id: number): User | undefined {
    return this.users.find((user) => user.id === id);
  }

  /**
   * Filtrer les utilisateurs par nom.
   */
  findByName(name: string): User[] {
    return this.users.filter((user) =>
      user.name.toLowerCase().includes(name.toLowerCase())
    );
  }

  /**
   * Valider un email.
   */
  validateEmail(email: string): boolean {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
  }

  /**
   * Générer un rapport.
   */
  generateReport(): string {
    let report = "User Report\n";
    report += "============\n\n";

    for (const user of this.users) {
      report += `ID: ${user.id}\n`;
      report += `Name: ${user.name}\n`;
      report += `Email: ${user.email}\n\n`;
    }

    return report;
  }
}
