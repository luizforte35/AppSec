\# Network Traffic Analysis — Wireshark Lab



\## Overview



This laboratory focuses on understanding network communication through packet capture and traffic analysis using Wireshark.



The experiment was conducted in a controlled environment using Windows and Parrot Linux.



\## Objectives



\- Capture and analyze network traffic.

\- Understand HTTP communication.

\- Identify ICMP Echo Request and Echo Reply messages.

\- Observe communication between different operating systems.

\- Understand the security implications of unencrypted HTTP traffic.



\## Environment



| Component | Technology |

|---|---|

| Client operating system | Windows |

| Second operating system | Parrot Linux |

| Network analysis | Wireshark |

| Protocols | HTTP and ICMP |



\## Traffic Analysis



\### HTTP Traffic



The HTTP experiment was conducted using NeverSSL to observe unencrypted web communication.



Wireshark display filter:



```text

http

```



Evidence:



!\[HTTP Traffic Capture](neverssl.png)



HTTP does not provide transport encryption. Information transmitted through unencrypted HTTP may be observable by parties with access to the network traffic.



\### ICMP Traffic



Communication between Windows and Parrot Linux was tested using ping.



Wireshark display filter:



```text

icmp

```



The experiment confirmed the transmission and reception of ICMP messages between the systems.



Evidence:



!\[Network Traffic Capture](print%20wireshark%20.png)



\## Security Relevance



Network traffic analysis is an important skill for Application Security and Security Operations professionals.



It supports activities such as:



\- Network troubleshooting.

\- Protocol analysis.

\- Identification of insecure communication.

\- Security monitoring.

\- Incident investigation.

\- Verification of application network behavior.



\## Lessons Learned



\- Wireshark enables inspection of network packets.

\- HTTP traffic is not encrypted by default.

\- ICMP can be used to verify network reachability.

\- Network analysis supports both Application Security and Blue Team activities.



\## References



\- \[Wireshark Documentation](https://www.wireshark.org/docs/)

\- \[NeverSSL](http://neverssl.com/)

\- \[RFC 792 — Internet Control Message Protocol](https://www.rfc-editor.org/rfc/rfc792)