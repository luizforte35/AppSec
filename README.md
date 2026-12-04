# Application Security Labs

![Application Security](https://img.shields.io/badge/Application-Security-blue)
![Python](https://img.shields.io/badge/Python-3776AB?logo=python&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?logo=javascript&logoColor=black)
![Linux](https://img.shields.io/badge/Linux-FCC624?logo=linux&logoColor=black)
![OWASP](https://img.shields.io/badge/OWASP-Security-black)
![Status](https://img.shields.io/badge/Status-Active%20Development-success)

## About the Project

This repository is a hands-on Application Security (AppSec) portfolio focused on understanding, identifying, analyzing, and mitigating vulnerabilities in web applications, APIs, and software systems.

The project combines software development, cybersecurity fundamentals, network analysis, secure coding, and vulnerability assessment through practical exercises and controlled laboratory environments.

Each laboratory is designed to demonstrate not only how vulnerabilities occur, but also their root causes, potential security impact, remediation strategies, and validation methods.

## Objectives

- Develop practical Application Security skills.
- Understand common web application vulnerabilities.
- Analyze network protocols and application behavior.
- Identify insecure software implementation patterns.
- Implement secure coding practices.
- Develop vulnerability remediation strategies.
- Perform security and regression testing.
- Produce professional technical documentation.
- Integrate security into the software development lifecycle.

## Technical Skills

| Domain | Technologies and Concepts |
|---|---|
| Programming | Python, Java, JavaScript |
| Web Development | HTML, HTTP, REST APIs |
| Databases | SQLite, SQL |
| Application Security | OWASP, CWE, Secure Coding |
| Web Security | XSS, Authentication, Authorization, Access Control |
| Networking | TCP/IP, DNS, ARP, HTTP, HTTPS |
| Network Analysis | Wireshark, Nmap |
| Operating Systems | Windows, Linux, Parrot OS |
| Version Control | Git, GitHub |
| DevSecOps | SAST, SCA, CI/CD â€” planned |
| Backend Security | Spring Boot, Spring Security â€” planned |

## Security Methodology

Each laboratory follows a structured security assessment methodology.

```mermaid
flowchart TD
    A[Environment Setup] --> B[Discovery]
    B --> C[Vulnerability Analysis]
    C --> D[Root Cause Identification]
    D --> E[Controlled Proof of Concept]
    E --> F[Security Remediation]
    F --> G[Security Validation]
    G --> H[Technical Documentation]
```

### 1. Discovery

Identify application behavior, components, data flows, and potential security weaknesses.

### 2. Vulnerability Analysis

Investigate insecure implementation patterns and their potential security impact.

### 3. Root Cause Identification

Determine the underlying technical reason for the vulnerability.

### 4. Proof of Concept

Demonstrate the vulnerability in an isolated and authorized laboratory environment.

### 5. Remediation

Implement appropriate security controls and secure coding practices.

### 6. Validation

Verify whether the remediation addresses the identified vulnerability without compromising legitimate functionality.

### 7. Documentation

Record findings, technical evidence, remediation strategies, and lessons learned.

## Laboratory Portfolio

### HTTP Fundamentals

**Focus:** Understanding communication between clients and servers.

Topics covered:

- HTTP requests and responses.
- GET and HEAD methods.
- HTTP status codes.
- Client-server architecture.
- Local HTTP servers.
- Basic application behavior analysis.

**Technology:** Python

**Directory:** [Att_01](./Att_01/)

### Secure Password Manager

**Focus:** Secure software development and password management.

Topics covered:

- Cryptographically secure password generation.
- Python secrets module.
- Input validation.
- SQLite database operations.
- Parameterized SQL queries.
- CRUD operations.
- Separation of application responsibilities.

Further improvements:

- Encryption at rest.
- Secure key management.
- Automated security testing.
- Sensitive data handling.

**Technologies:** Python, SQLite

**Directory:** [Att_02](./Att_02/)

### Network Traffic Analysis

**Focus:** Understanding network communication through packet inspection.

Topics:

- TCP/IP fundamentals.
- DNS resolution.
- ARP communication.
- Network packet inspection.
- Traffic filtering.
- Network troubleshooting.
- Client-server communication.

**Technology:** Wireshark

**Directory:** [01-lab-wireshark](./01-lab-wireshark/)

### Broken Access Control

**Focus:** Identifying and mitigating authorization weaknesses.

Topics covered:

- Authentication versus authorization.
- Resource ownership.
- Access control validation.
- Unauthorized resource access.
- Server-side authorization.
- Security remediation.
- Validation of authorization controls.

**Security classification:**

- OWASP Broken Access Control.
- Authorization weaknesses.

### DOM-based Cross-Site Scripting

**Focus:** Identifying and mitigating insecure DOM manipulation.

Topics covered:

- Document Object Model (DOM).
- Data sources and security sinks.
- HTML injection.
- Cross-Site Scripting (XSS).
- JavaScript execution in a controlled environment.
- Secure DOM manipulation.
- Security remediation.

**Vulnerable implementation:**

```javascript
li.innerHTML = servico;
```

**Secure implementation for plain-text content:**

```javascript
li.textContent = servico;
```

The laboratory demonstrates how unsafe DOM manipulation can allow untrusted data to be interpreted as HTML and potentially execute JavaScript.

The remediation uses an appropriate text-based DOM operation to prevent HTML interpretation at the affected insertion point.

**Security classification:**

- CWE-79 â€” Improper Neutralization of Input During Web Page Generation.
- Cross-Site Scripting.
- DOM-based security weaknesses.

**Technologies:** JavaScript, HTML, Python HTTP Server.

## Laboratory Status

| Laboratory | Status |
|---|---|
| HTTP Fundamentals | Completed |
| Password Manager â€” Core Implementation | Completed |
| Password Manager â€” Security Hardening | Planned |
| Network Traffic Analysis | In Progress |
| Broken Access Control | Remediation Validated |
| DOM-based XSS | Proof of Concept Completed |
| XSS Remediation Regression Testing | In Progress |
| SQL Injection | Planned |
| Cross-Site Request Forgery | Planned |
| API Security | Planned |
| Spring Boot Security | Planned |
| DevSecOps Pipeline | Planned |

## Repository Roadmap

The repository is progressively being organized into the following technical domains.

```text
AppSec/
â”œâ”€â”€ README.md
â”œâ”€â”€ SECURITY.md
â”œâ”€â”€ .gitignore
â”‚
â”œâ”€â”€ 01-fundamentals/
â”‚   â”œâ”€â”€ http-basics/
â”‚   â””â”€â”€ network-analysis/
â”‚
â”œâ”€â”€ 02-secure-coding/
â”‚   â””â”€â”€ password-manager/
â”‚
â”œâ”€â”€ 03-web-security/
â”‚   â”œâ”€â”€ broken-access-control/
â”‚   â”œâ”€â”€ dom-based-xss/
â”‚   â”œâ”€â”€ sql-injection/
â”‚   â””â”€â”€ csrf/
â”‚
â”œâ”€â”€ 04-api-security/
â”‚   â”œâ”€â”€ authentication/
â”‚   â”œâ”€â”€ authorization/
â”‚   â””â”€â”€ jwt-security/
â”‚
â”œâ”€â”€ 05-devsecops/
â”‚   â”œâ”€â”€ sast/
â”‚   â”œâ”€â”€ sca/
â”‚   â””â”€â”€ ci-cd/
â”‚
â”œâ”€â”€ 06-security-tools/
â”‚
â””â”€â”€ docs/
```

This structure represents the intended repository organization. Some laboratories may currently use their original directory names.

## Laboratory Documentation Standard

Each security laboratory should contain the following information:

- Overview and learning objectives.
- Environment configuration.
- Vulnerability description.
- Technical analysis.
- Root cause.
- Controlled proof of concept.
- Security impact.
- Remediation.
- Security validation.
- Regression testing.
- Technical evidence.
- References and lessons learned.

Recommended laboratory structure:

```text
laboratory/
â”œâ”€â”€ README.md
â”œâ”€â”€ vulnerable/
â”œâ”€â”€ secure/
â”œâ”€â”€ tests/
â”œâ”€â”€ evidences/
â””â”€â”€ requirements.txt
```

Directory structure and dependencies may vary according to the technologies used.

## Vulnerability Report Standard

| Field | Description |
|---|---|
| Vulnerability | Identified security weakness |
| Classification | CWE or OWASP category |
| Affected Component | Application component containing the weakness |
| Root Cause | Technical explanation of the vulnerability |
| Preconditions | Conditions required to reproduce the finding |
| Security Impact | Potential consequences |
| Evidence | Controlled demonstration and technical records |
| Remediation | Recommended or implemented security correction |
| Validation | Results obtained after remediation |
| Status | Current remediation status |

## Security Testing Strategy

The project aims to combine manual and automated security testing techniques.

| Technique | Purpose | Status |
|---|---|---|
| Manual Security Testing | Investigate application behavior | Active |
| Code Review | Identify insecure implementation patterns | Active |
| Network Analysis | Inspect network communication | Active |
| Regression Testing | Validate security corrections | In Progress |
| SAST | Static Application Security Testing | Planned |
| SCA | Software Composition Analysis | Planned |
| DAST | Dynamic Application Security Testing | Planned |
| Secret Scanning | Detect exposed credentials | Planned |

## DevSecOps Roadmap

Future improvements include automated security checks integrated into the development workflow.

```mermaid
flowchart TD
    A[Code Development] --> B[Git Commit]
    B --> C[GitHub Actions]
    C --> D[Secret Scanning]
    C --> E[Static Security Analysis]
    C --> F[Dependency Analysis]
    C --> G[Automated Tests]
    D --> H[Security Review]
    E --> H
    F --> H
    G --> H
    H --> I[Validated Changes]
```

Planned tools:

| Tool | Purpose |
|---|---|
| Bandit | Python static security analysis |
| Semgrep | Security-focused static code analysis |
| pip-audit | Python dependency vulnerability analysis |
| Gitleaks | Secret detection |
| Pytest | Automated Python testing |
| Playwright | Browser-based regression testing |
| CodeQL | Static code security analysis |
| GitHub Actions | Continuous integration |

Intentionally vulnerable laboratory implementations will be clearly distinguished from remediated implementations during security assessments.

## OWASP and Security References

This project uses established cybersecurity resources and industry references.

- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [OWASP API Security](https://owasp.org/www-project-api-security/)
- [OWASP Web Security Testing Guide](https://owasp.org/www-project-web-security-testing-guide/)
- [OWASP Cheat Sheet Series](https://cheatsheetseries.owasp.org/)
- [MITRE CWE](https://cwe.mitre.org/)
- [PortSwigger Web Security Academy](https://portswigger.net/web-security)
- [OWASP Juice Shop](https://owasp.org/www-project-juice-shop/)
- [NIST Cybersecurity Framework](https://www.nist.gov/cyberframework)
- [Wireshark Documentation](https://www.wireshark.org/docs/)

## Getting Started

Clone the repository:

```bash
git clone https://github.com/luizforte35/AppSec.git
cd AppSec
```

Navigate to the desired laboratory and follow its individual README instructions.

Depending on the laboratory, the environment may require:

- Python 3.
- Java Development Kit.
- Git.
- Linux or Windows.
- A modern web browser.
- Wireshark.
- Docker.

For local HTML and JavaScript laboratories, a local HTTP server can be started using:

```bash
python -m http.server 8000 --bind 127.0.0.1
```

Access the server through:

```text
http://127.0.0.1:8000
```

## Learning Roadmap

- [x] HTTP fundamentals.
- [x] Python secure password generation.
- [x] Parameterized SQL queries.
- [x] Input validation.
- [x] Authentication and authorization fundamentals.
- [x] Broken Access Control analysis.
- [x] HTML Injection analysis.
- [x] Cross-Site Scripting proof of concept.
- [ ] Complete XSS remediation regression testing.
- [ ] Network traffic analysis and monitoring.
- [ ] SQL Injection prevention.
- [ ] Cross-Site Request Forgery prevention.
- [ ] Server-Side Request Forgery fundamentals.
- [ ] API Security.
- [ ] JWT and OAuth security.
- [ ] Spring Security.
- [ ] Threat Modeling.
- [ ] Automated security testing.
- [ ] DevSecOps integration.
- [ ] Security monitoring and Blue Team fundamentals.

## Professional Development

This repository documents my practical development toward an Application Security and Cybersecurity career.

My primary areas of interest include:

- Application Security.
- Secure Software Development.
- Vulnerability Assessment.
- Web Application Security.
- API Security.
- DevSecOps.
- Security Engineering.
- Security Operations and Blue Team.

My goal is to develop the ability to understand security weaknesses from both software development and security analysis perspectives.

## Ethical and Responsible Use

All exercises and vulnerability demonstrations in this repository are intended exclusively for educational purposes and authorized security testing.

Testing must only be conducted in:

- Local laboratory environments.
- Systems owned by the researcher.
- Intentionally vulnerable applications.
- Platforms that explicitly authorize security testing.
- Environments with appropriate written authorization.

Intentionally vulnerable implementations are provided for educational purposes and must not be deployed to production environments.

No real credentials, personal information, production secrets, or confidential organizational data should be stored in this repository.

## Author

**Luiz Forte**

Software Development | Application Security | Cybersecurity

GitHub: [github.com/luizforte35](https://github.com/luizforte35)

---

**Project status:** Active development

**Purpose:** Practical cybersecurity education and professional portfolio.

**Focus:** Understand vulnerabilities, identify root causes, implement security controls, and validate remediation.
git diff --cached --check

git --no-pager diff --name-only --diff-filter=U

git ls-files | Select-String -Pattern '(\.db$|\.sqlite3?$|\.log$|\.pyc$|\.key$|\.pem$|(^|/)\.env$)'

git --no-pager diff --cached --stat

git status