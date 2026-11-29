# 02 — COMPUTER NETWORKS AND COMMUNICATION (CS3001-1)

**Institution:** NMAM Institute of Technology, Nitte (Off-Campus Centre)
**Semester:** V Sem B.Tech (CBCS), CSE
**SEE pattern:** 100 marks — Part A 20 MCQ × 1 = 20; Part B 5 full questions × 16 = 80.
Part B rule: **two** full questions from Unit I, **two** from Unit II, **one** from Unit III.

---

## A. RESOURCE INVENTORY (CNC)

| # | File | Type | What it actually is | Status |
|---|------|------|---------------------|--------|
| 1 | `COMPUTERNETWORKCOMMUNICATION-2025_copy.pdf` (3 pp) | **A. Actual PYQ (SEE)** | CS3001-1 SEE **December 2025**, full paper: 20 MCQ + Q1–Q8 | Fully read |
| 2 | `cnc.jpg` + `cnc2.jpg` | **A. Actual PYQ (MSE)** | CS3001-1 MSE-2 **November 2025**, pp.1–2 (graph on p.2) | Fully read |
| 3 | `WhatsApp Image 2026-09-12 at 18.43.38 (2).jpeg` | **A. Actual PYQ (MSE)** | CS3001-1 MSE-1 **September 2025**, single page, complete | Fully read |
| 4 | `WhatsApp Image 2026-11-28 at 13.02.29.jpeg` | **A. Actual PYQ (MSE)** | CS3001-1 MSE-1 **September 2026**, p.1 | Fully read |
| 5 | `WhatsApp Image 2026-11-28 at 13.02.48.jpeg` | **A. Actual PYQ (MSE)** | Same MSE-1 Sep 2026, p.2 | Fully read |
| 6 | `WhatsApp Image 2026-11-28 at 12.58.14.jpeg` | **A. Actual PYQ (MSE)** | CS3001-1 MSE-2 **October 2026**, p.1 | Fully read |
| 7 | `WhatsApp Image 2026-11-28 at 12.58.27.jpeg` | **A. Actual PYQ (MSE)** | Same MSE-2 Oct 2026, p.2 (Q3b distance-vector numerical) | Fully read |
| 8 | `WhatsApp Image 2026-09-12 at 18.43.34 (1).jpeg` | **C. Handwritten question list** | "MSE-I and SEE" list by *Akanksha Phatty*, Unit I + data-link, with "Imp" markings | Fully read |
| 9 | `WhatsApp Image 2026-09-12 at 18.43.35.jpeg` | **C. Handwritten question list** | Separate list (own heading, numbering restarts): "IMP Questions – MSE & SEE", 13 Unit-I items + data-link list, stars on OSI, TCP/IP, data-rate limits, digital-to-digital, transmission media, switching, CRC | Fully read |
| 10 | `WhatsApp Image 2026-10-29 at 14.10.02.jpeg` | **C. Handwritten question list** | CNC Unit II/III list: IPv6, classful, ARP, distance-vector, Ethernet frame, services. Partly cropped at right edge. | Read; **right edge cut off** |

**No official faculty important-question list exists for CNC.** Items 8–10 are peer/student notes.

> **Filename trap:** `unit2_cnc(imp) .pdf` is **not CNC**. It is an OS handwritten question list. See `01_OS.md`.

### Duplicate handling
`cnc.jpg` and `cnc2.jpg` are two photos of one paper — counted once. The Sep-2025 and Sep-2026 MSE-1 papers are **different papers**, not duplicates.

### GitHub supplement — additional peer lists (Category C)
Five further handwritten CNC lists were extracted from `vardhan23v/sem5` (one more is a byte-identical duplicate of the workspace's `18.43.34 (1).jpeg`). They add three coverage items not present in the five-paper corpus: **HDLC** (listed at 6 marks), **multiplexing**, and **network components** (6 marks). They also repeat **three persistence methods** and **CRC encoder/decoder**.

These are **peer notes, not paper evidence**. One list says CRC "division problem not required"; the actual papers include CRC numericals, so **ignore that advice and drill the division**. See `08_GITHUB_SUPPLEMENT.md`.

---

## B. OBSERVED PAPER PATTERN

**SEE (Dec 2025):**

| Component | Detail |
|---|---|
| MCQ | 20 × 1. Unit I ≈ 6, Unit II ≈ 6, Unit III ≈ 5, plus 3 general. Heavy on definitions, protocol numbers, one-liners, and small calculations. |
| Unit I | Q1–Q3, attempt 2. Marks split 8+5+3, 10+6, 6+6+4. |
| Unit II | Q4–Q6, attempt 2. Marks split 8+8, 8+8, 4+6+6. |
| Unit III | Q7–Q8, attempt 1. 8+8. |

**MSE (20 marks):** 4 MCQ × 1 + 2 descriptive × 8. Each full question is usually 4+4 or 5+3.

**Unit mapping in the SEE (authoritative):**
- **Unit I:** data communication, networks, topologies, OSI & TCP/IP, physical layer (signals, impairment, media, switching), **data link layer** (framing, error detection, Ethernet, CSMA/CD).
- **Unit II:** network layer — VCN/datagram, classful & classless addressing, IPv4 header, routing (link-state, distance-vector), congestion control (leaky/token bucket).
- **Unit III:** transport layer (TCP/UDP, connection services) + application layer (HTTP, email, DNS).

> **Inconsistency to be aware of:** the MSE papers label line coding, CRC and CSMA/CD as "Unit II", while the SEE places them in Unit I. Treat unit numbers from MSEs as unreliable; the SEE split above governs.

---

## C. QUESTION REGISTER — DECEMBER 2025 SEE

| Q | Question (normalised) | Unit | Marks | Type |
|---|---|---|---|---|
| A1 | Fully connected mesh, 6 computers → number of links | I | 1 | MCQ (calc) |
| A2 | Address consulted to deliver to correct application (port) | III | 1 | MCQ |
| A3 | Impairment where signal loses strength due to medium resistance (attenuation) | I | 1 | MCQ |
| A4 | Conversion using line coding, block coding, scrambling (digital-to-digital) | I | 1 | MCQ |
| A5 | Transmission medium with highest speed (optical fibre) | I | 1 | MCQ |
| A6 | Baseband transmission requires a ___ channel (bandpass) | I | 1 | MCQ |
| A7 | Sublayer handling CSMA/CD and framing (MAC) | I | 1 | MCQ |
| A8 | Collection of computers appearing as a single coherent system (distributed system) | I | 1 | MCQ |
| A9 | Zoom audio delayed, video in sync — QoS metric (jitter) | I | 1 | MCQ |
| A10 | IPv6 main header size (40 bytes) | II | 1 | MCQ |
| A11 | In VCN each packet contains (short VC number) | II | 1 | MCQ |
| A12 | ICMP reports errors to (source) | II | 1 | MCQ |
| A13 | Correct sequence to build routing table in link-state routing | II | 1 | MCQ |
| A14 | Algorithm based on link-state routing (OSPF) | II | 1 | MCQ |
| A15 | In subnetting, number of addresses per subnet must be (power of 2) | II | 1 | MCQ |
| A16 | Ethernet start frame delimiter (10101011) | I | 1 | MCQ |
| A17 | HTTP ___ server keeps copies of recent responses (proxy) | III | 1 | MCQ |
| A18 | Allows remote login and keystroke passing (Telnet) | III | 1 | MCQ |
| A19 | DNS translates amazon.com; correct statement (application layer, usually UDP) | III | 1 | MCQ |
| A20 | Socket address = combination of (IP address + port number) | III | 1 | MCQ |
| 1a | Four basic network topologies with advantages and disadvantages | I | 8 | Theory + diagrams |
| 1b | Working principle of twisted pair cable | I | 5 | Theory + diagram |
| 1c | Propagation and transmission time: 2.5 kB message, 1 Gbps, 12,000 km, 2.4×10⁸ m/s | I | 3 | **Numerical** |
| 2a | ISO-OSI reference model with neat diagram | I | 10 | Theory + diagram |
| 2b | Ethernet frame format with diagram | I | 6 | Theory + diagram |
| 3a | CRC encoding and decoding: dataword 1001, divisor 1011 | I | 6 | **Numerical** |
| 3b | CSMA/CD + flow diagram | I | 6 | Theory + diagram |
| 3c | Transmission impairment causes | I | 4 | Theory |
| 4a | VCN definition, 3 phases, virtual circuit packet switching with diagram | II | 8 | Theory + diagram |
| 4b | Classful addressing with diagram | II | 8 | Theory + diagram |
| 5a | IPv4 header format with diagram | II | 8 | Theory + diagram |
| 5b | Link-state algorithm on given 6-node graph (A–F) | II | 8 | **Numerical** |
| 6a | Criteria to measure network performance | II | 4 | Theory |
| 6b | Subnetting 172.24.16.0/24 into 15, 62, 125 hosts; first/last addresses; design subblocks | II | 6 | **Numerical** |
| 6c | Leaky bucket and token bucket algorithms | II | 6 | Theory + diagram |
| 7a | TCP header format with diagram | III | 8 | Theory + diagram |
| 7b | Features of HTTP and how HTTP works | III | 8 | Theory |
| 8a | Connectionless and connection-oriented services of transport layer | III | 8 | Theory |
| 8b | Electronic mail working + Mail Transfer Phases | III | 8 | Theory + diagram |

---

## D. QUESTION REGISTER — MSEs

### MSE-1, September 2025
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | Waveform position relative to time 0 (phase); system within a building (LAN); UDP commonly used in (DNS?); sublayer for CSMA/CD and framing (MAC) | 4×1 |
| 1a | TCP/IP protocol suite with block diagram | 5 |
| 1b | Attenuation, amplification, bandwidth, latency | 3 |
| 2a | Basic network topologies; mesh and star with examples | 5 |
| 2b | Line coding for 00101011: NRZ-I, Manchester, Differential Manchester | 3 |
| 3a | Bit stuffing and byte stuffing with examples | 5 |
| 3b | Optical fibre working + two advantages over copper | 3 |
| 4a | CSMA/CD with frame diagrams and flowcharts | 5 |
| 4b | Simple parity check code with block diagram | 3 |

### MSE-1, September 2026
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | Mesh advantage; OSI layer for a modem; bit-rate from pages/min; Nyquist for 3000 Hz, 2 levels | 4×1 |
| 1a | Layers of TCP/IP model and function of each | 4 |
| 1b | Data communication concept + characteristics with examples | 4 |
| 2a | Signal impairment and major causes, with examples | 4 |
| 2b | Shannon capacity: 3000 Hz (300–3300), SNR = 3162 | 4 |
| 3a | Polar line coding for 0110101000111010: NRZ-L, NRZ-I, RZ, Manchester, differential Manchester | 4 |
| 3b | Major functionalities of Data Link Control | 4 |
| 4a | CRC: dataword 1101011011, divisor 10011 — codeword and remainder | 4 |
| 4b | CSMA protocol + persistence strategies with diagrams | 4 |

### MSE-2, November 2025
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | Dijkstra-based routing (link-state); QoS technique for high-priority traffic (policing?); distance-vector shares with neighbours; technique to control rate into network (traffic shaping) | 4×1 |
| 1a | Ethernet frame format with diagram, function of each field | 4 |
| 1b | Dijkstra vs Distance Vector; describe Dijkstra's algorithm | 4 |
| 2a | IPv4 datagram format, purpose of each field | 5 |
| 2b | Advantage of classless addressing; 192.168.10.18/28 → subnet mask, host bits, total addresses | 3 |
| 3a | Distance-vector on 4-node graph (A,B,C,D): initial tables, one round, shortest path A→C | 5 |
| 3b | Congestion control: traffic throttling, admission control | 3 |
| 4a | Leaky bucket vs token bucket — mechanism and flexibility | 4 |
| 4b | Datagram vs virtual circuit in packet switching | 4 |

### MSE-2, October 2026
| Q | Question | Marks |
|---|---|---|
| MCQ 1–4 | Network address of 172.16.45.200/20; IPv6 transition strategy through IPv4 region; distance-vector shares with; flooding used by | 4×1 |
| 1a | IPv4→IPv6 migration justification; IPv6 base header + extension headers in routing | 4 |
| 1b | Admission control and traffic throttling | 4 |
| 2a | Datagram vs virtual circuit approach | 4 |
| 2b | Dijkstra from source D on given 7-node graph | 4 |
| 3a | 192.168.10.0/24 → 4 equal subnets: mask, hosts per subnet, address ranges | 4 |
| 3b | Distance-vector: router B, vectors from A/C/F, delays 6/3/5 → new routing table | 4 |
| 4a | Link-state routing with examples | 4 |
| 4b | Transparent vs non-transparent packet fragmentation with diagrams | 4 |

---

## E. REPEAT / REWORD ANALYSIS

Distinct CNC papers in workspace: **6** (Dec-2025 SEE, Sep-2025 MSE-1, Sep-2026 MSE-1, Nov-2025 MSE-2, Oct-2026 MSE-2, plus the handwritten lists which are not PYQs).

| Concept | Papers | Note |
|---|---|---|
| **Ethernet frame format** | Dec-2025 SEE (6), Nov-2025 MSE-2 (4), handwritten "v.imp" | 2 papers + strong peer emphasis |
| **CSMA/CD** | Dec-2025 SEE (6), Sep-2025 MSE-1 (5), Sep-2026 MSE-1 (4), handwritten | **3 papers** — highest-frequency data-link topic |
| **CRC numerical** | Dec-2025 SEE (6), Sep-2026 MSE-1 (4), handwritten "imp" | 2 papers, different datawords |
| **Line coding** | Sep-2025 MSE-1 (3), Sep-2026 MSE-1 (4), handwritten "v.imp" | 2 papers, near-identical task |
| **OSI / TCP-IP model** | Dec-2025 SEE (10), Sep-2025 MSE-1 (5), Sep-2026 MSE-1 (4), handwritten "**" | **3 papers** + strongest peer emphasis |
| **Topologies** | Dec-2025 SEE (8), Sep-2025 MSE-1 (5), handwritten | 2 papers |
| **Transmission impairment** | Dec-2025 SEE (4), Sep-2026 MSE-1 (4), Sep-2025 MSE-1 (3) | 3 papers |
| **IPv4 header / datagram** | Dec-2025 SEE (8), Nov-2025 MSE-2 (5) | 2 papers |
| **IPv6** | Oct-2026 MSE-2 (4), MCQs in Dec-2025 (header size) | 2 papers |
| **Classful / classless addressing** | Dec-2025 SEE (8), Nov-2025 MSE-2 (3), Oct-2026 MSE-2 (4), handwritten | 3 papers |
| **Subnetting numerical** | Dec-2025 SEE (6), Nov-2025 MSE-2 (3), Oct-2026 MSE-2 (4) | **3 papers** |
| **Distance vector** | Nov-2025 MSE-2 (5), Oct-2026 MSE-2 (4), handwritten "imp" | 2 papers + peer emphasis |
| **Link state / Dijkstra** | Dec-2025 SEE (8), Nov-2025 MSE-2 (4), Oct-2026 MSE-2 (4) | **3 papers** |
| **Leaky/token bucket** | Dec-2025 SEE (6), Nov-2025 MSE-2 (4), handwritten | 2 papers |
| **Congestion control** | Nov-2025 (3), Oct-2026 (4), Dec-2025 (6, bucket) | 3 papers |
| **TCP header** | Dec-2025 SEE (8) | 1 paper |
| **HTTP / email / DNS** | Dec-2025 SEE (8+8), MCQs | 1 paper + 3 MCQs |
| **VCN vs datagram** | Dec-2025 SEE (8), Nov-2025 MSE-2 (4), Oct-2026 MSE-2 (4) | **3 papers** |
| **Bit/byte stuffing** | Sep-2025 MSE-1 (5), handwritten | 1 paper |
| **Parity check** | Sep-2025 MSE-1 (3) | 1 paper |
| **Twisted pair / optical fibre** | Dec-2025 SEE (5), Sep-2025 MSE-1 (3) | 2 papers |
| **Propagation/transmission time** | Dec-2025 SEE (3) | 1 paper |
| **Network performance criteria** | Dec-2025 SEE (4) | 1 paper |

### Exact vs conceptual repeats
- **Exact/near-exact:** the line-coding task (same style, different bit string); CRC encoding (same procedure, different numbers); Ethernet frame format; subnetting.
- **Conceptual:** OSI vs TCP/IP; link-state vs distance-vector; leaky vs token bucket; datagram vs VCN. These are asked as *comparisons*, so prepare tables.

---

## F. UNIT-WISE PRIORITY TABLE

### UNIT I — Introduction, physical layer, data link (SEE: ~32 marks)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **OSI 7-layer model** — layers, functions, diagram, PDUs | 3 + peer "**" | 10 marks, diagram | **Very high** |
| **A** | **TCP/IP model** — 4/5 layers, functions, OSI vs TCP/IP comparison | 3 + peer "**" | 5–10 marks, diagram + table | **Very high** |
| **A** | **Network topologies** — mesh, star, bus, ring, hybrid; advantages/disadvantages; cable count formula n(n−1)/2 | 3 | 5–8 marks + diagrams | **Very high** |
| **A** | **CSMA/CD** — working, flow diagram, frame, persistence | 3 | 4–6 marks + diagram | **Very high** |
| **A** | **Ethernet frame format** — preamble, SFD, DA, SA, type/length, data, FCS | 2 + peer "v.imp" | 4–6 marks + diagram | **Very high** |
| **A** | **CRC** — encoding and decoding, binary division, remainder | 2 + peer | 4–6 marks **numerical** | **Very high** |
| **A** | **Transmission impairment** — attenuation, distortion, noise; causes | 3 | 3–4 marks | High |
| **B** | **Line coding** — NRZ-L, NRZ-I, RZ, Manchester, differential Manchester; waveforms | 2 + peer "v.imp" | 3–4 marks **drawing** | High |
| **B** | **Transmission media** — guided (twisted pair, coaxial, fibre) vs unguided; working, advantages | 2 | 3–5 marks | High |
| **B** | **Data communication** — components, characteristics, data flow (simplex/half/full duplex) | 1 + peer | 4 marks | High |
| **B** | **Switching** — circuit, packet, message; datagram vs VC | 3 (VCN counted in Unit II) | 4–8 marks | High |
| **B** | **Bit stuffing / byte stuffing** | 1 + peer | 5 marks | Medium-high |
| **B** | **Parity check / checksum / error types / redundancy** | 1 + peer | 3–4 marks | Medium |
| **C** | Network types LAN/MAN/WAN/PAN; connection-oriented vs connectionless; network components/devices | peer list only | 1–6 marks | Medium |
| **C** | **HDLC** — frame format, station types, modes, bit stuffing | peer list only (6M) | 6 marks | Low–medium (not in 5-paper corpus) |
| **C** | **Multiplexing** — FDM, TDM, WDM; concept and diagram | peer list only | 2–4 marks | Low–medium |
| **C** | Nyquist / Shannon capacity numericals | 2 (MCQ + 4-mark) | 1–4 marks | Medium |

### UNIT II — Network layer (~32 marks)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **IPv4 addressing** — classful (A–E), classless/CIDR, subnet mask, network/broadcast/first/last, subnetting | 4 | 3–8 marks **numerical** | **Very high** |
| **A** | **Routing algorithms** — link-state (Dijkstra) and distance-vector (Bellman-Ford), tables, convergence | 3 + peer "imp" | 4–8 marks **numerical** | **Very high** |
| **A** | **IPv4 datagram header** — fields and purpose, diagram | 2 | 5–8 marks | **Very high** |
| **A** | **IPv6** — need, base header, extension headers, transition (dual stack, tunnelling, translation) | 2 + MCQ | 4 marks | High |
| **A** | **Congestion control** — leaky bucket, token bucket, traffic throttling, admission control | 3 + peer | 4–6 marks + diagram | **Very high** |
| **B** | **Virtual circuit vs datagram** — VCN, 3 phases, comparison table | 3 | 4–8 marks | **Very high** |
| **B** | **Network performance** — bandwidth, throughput, latency, BDP, jitter, QoS | 1 + peer | 4 marks | Medium-high |
| **B** | **ARP** — format, working | peer "imp" only | 4 marks | Medium (weak evidence) |
| **C** | ICMP, NAT, DHCP, routing protocols (RIP/OSPF/BGP) | MCQs only | 1 mark | Medium |
| **C** | Fragmentation (transparent/non-transparent) | 1 (Oct-2026) | 4 marks | Medium |

### UNIT III — Transport + application (SEE: 16 marks, compulsory 1 of 2)

| Priority | Topic & subtopics | Appearances | Format | Confidence |
|---|---|---|---|---|
| **A** | **TCP** — header format, features, connection management, flow control | 1 + MCQs | 8 marks + diagram | High |
| **A** | **HTTP** — features, working, request/response, proxy, persistent vs non-persistent | 1 + MCQ | 8 marks | High |
| **A** | **Electronic mail** — architecture, MTA/MUA, SMTP, POP3/IMAP, MIME, phases | 1 | 8 marks + diagram | High |
| **A** | **Transport services** — connectionless vs connection-oriented; UDP vs TCP | 1 + MCQs | 8 marks | High |
| **B** | **DNS** — hierarchy, resolution, UDP port 53 | MCQ + peer | 1–4 marks | Medium |
| **B** | Socket addressing, port numbers | MCQ | 1 mark | Medium |
| **C** | FTP, Telnet, SMTP vs HTTP comparison | MCQs | 1 mark | Medium |

---

## G. MUST-PREPARE QUESTIONS (CNC)

1. **OSI model + TCP/IP model + comparison table.** 10-mark favourite. Draw both, map layers, list PDU and one protocol per layer.
2. **Subnetting numerical.** Given a block, design subnets for stated host counts (largest first), give mask, first/last, broadcast. Practise 172.24.16.0/24 → 15/62/125 and 192.168.10.0/24 → 4 equal subnets.
3. **Link-state (Dijkstra) numerical.** Build the table (node, cost, predecessor), then the shortest-path tree, then the routing table. Appears in 3 papers.
4. **Distance-vector numerical.** Initial vectors → one round → converged table. Practise the B-router problem from Oct-2026.
5. **CRC encoding and decoding.** Dataword + divisor → append zeros, divide, remainder, transmitted codeword, then verify at receiver.
6. **Ethernet frame format** with every field and its size/purpose.
7. **CSMA/CD** — flow diagram + persistence strategies.
8. **IPv4 header** — 13 fields, sizes, purpose; and **IPv6 header** — 8 fields, why simpler.
9. **Leaky bucket vs token bucket** — diagram + comparison + when each is used.
10. **VCN vs datagram** — 3 phases of VCN, comparison table.
11. **TCP header** — 11 fields + diagram.
12. **HTTP working** — client/server, request/response, methods, status codes, proxy, cookies.
13. **Email** — MUA/MTA/MDA, SMTP, POP3/IMAP, MIME, the four/five phases.
14. **Topologies** — 4 diagrams + table of advantages, disadvantages, cable count.
15. **Line coding** — draw all five schemes for a given bit string.

---

## H. HIGH-VALUE ADDITIONAL QUESTIONS

- Classful addressing: all five classes with first-bit pattern, range, default mask, number of networks/hosts.
- Classless addressing: CIDR notation, prefix, mask, block size, network address derivation.
- Transmission media comparison table (twisted pair vs coax vs fibre vs unguided).
- Switching comparison: circuit vs packet vs message; datagram vs VC.
- Error detection: parity, checksum, CRC — comparison and where each is used.
- Framing: character count, byte stuffing, bit stuffing — with examples.
- Network performance: bandwidth vs throughput vs latency vs BDP; jitter and QoS.
- Congestion control: open-loop vs closed-loop; traffic throttling, admission control.
- DNS resolution: iterative vs recursive.
- TCP vs UDP comparison table (10 rows).

---

## I. BACKUP QUESTIONS

- Network devices: hub, switch, router, bridge, repeater, gateway.
- LAN/MAN/WAN/PAN definitions and examples.
- Connection-oriented vs connectionless service.
- Data flow modes (simplex, half-duplex, full-duplex).
- Nyquist and Shannon theorems with derivations.
- Guided vs unguided media; unguided propagation modes.
- ICMP, ARP, DHCP, NAT basics.
- Socket address and port ranges.
- FTP and Telnet basics.

---

## J. UNIT-WISE CHECKLIST

### Unit I
- [ ] Data communication: 5 components, 4 characteristics, 3 data-flow modes
- [ ] Network criteria; LAN/MAN/WAN/PAN
- [ ] Topologies: 4 + hybrid, diagrams, pros/cons, cable count
- [ ] OSI: 7 layers, functions, PDU, protocols, diagram
- [ ] TCP/IP: layers, functions, OSI comparison table
- [ ] Analog vs digital signals; periodic/non-periodic; amplitude/frequency/phase
- [ ] Impairment: attenuation, distortion, noise — causes and remedies
- [ ] Data rate limits: Nyquist (noiseless), Shannon (noisy) — formulas + one solved example each
- [ ] Performance: bandwidth, throughput, latency, BDP, jitter
- [ ] Digital-to-digital: line coding (NRZ-L, NRZ-I, RZ, Manchester, diff. Manchester), block coding, scrambling
- [ ] Transmission media: twisted pair, coax, fibre — construction, working, pros/cons
- [ ] Switching: circuit, packet, message — diagrams and comparison
- [ ] Data link: framing, character/bit stuffing, error detection (parity, checksum, CRC), HDLC
- [ ] Multiplexing: FDM/TDM/WDM concept + diagram
- [ ] Ethernet frame format + SFD
- [ ] CSMA/CD: working, flow diagram, persistence methods
- [ ] CRC numerical — encode and decode

### Unit II
- [ ] IPv4 address, classful A–E, default masks
- [ ] Classless addressing, CIDR, subnet mask, block size
- [ ] Subnetting numerical — 3 solved
- [ ] Supernetting (brief)
- [ ] IPv4 header — 13 fields with diagram
- [ ] IPv6 header — 8 fields; extension headers; transition strategies
- [ ] VCN: definition, 3 phases, diagram; datagram vs VC table
- [ ] Routing: static vs dynamic; link-state vs distance-vector table
- [ ] Dijkstra — 2 solved graphs
- [ ] Distance-vector — 2 solved graphs (incl. B-router)
- [ ] ARP — working and packet format
- [ ] Congestion: causes, open/closed loop, leaky bucket, token bucket
- [ ] Traffic throttling and admission control
- [ ] Network performance metrics

### Unit III
- [ ] Transport layer services; connection-oriented vs connectionless
- [ ] UDP: header, features, use cases
- [ ] TCP: header (11 fields), features, connection setup/teardown, flow control
- [ ] TCP vs UDP table
- [ ] HTTP: features, working, methods, status codes, proxy, versions
- [ ] DNS: hierarchy, resolution, records
- [ ] Email: architecture, SMTP, POP3, IMAP, MIME, phases
- [ ] FTP, Telnet (brief)
- [ ] Socket address and port numbers

---

## K. PREPARATION DEPTH REQUIRED

| Topic | Depth |
|---|---|
| Subnetting | **Must be fast and error-free.** Convert to binary, find block size, list network/broadcast/first/last for every subnet. |
| Dijkstra / distance-vector | **Table-driven.** Show every iteration. For DV, show the min over neighbours for each destination. |
| CRC | **Long division in binary.** Show the appended zeros, the XOR steps, the remainder, and the final codeword. |
| Line coding | **Draw to scale.** Mark bit boundaries, voltage levels, and the mid-bit transition for Manchester. |
| OSI/TCP-IP | **Diagram + table.** Memorise layer → function → PDU → protocol → device. |
| Header formats | **Label every field with its bit size.** Draw the 32-bit rows for IPv4/TCP. |
| CSMA/CD | **Flowchart.** Sense → transmit → detect collision → jam → backoff → retry. |
| Congestion control | **Diagram + comparison.** Bucket depth, input rate, output rate, burst handling. |
| Application protocols | **Sequence diagrams.** HTTP request/response; email MUA→MTA→MDA. |
| Theory topics | Bullet answers with a diagram where one exists. |

---

## L. RISK ANALYSIS

| Risk | Why | Mitigation |
|---|---|---|
| **Unit III is compulsory and only 2 questions** | 16 marks at stake; if both are HTTP/email/TCP you cannot dodge. | Prepare all four: TCP header, HTTP, email, transport services. |
| **Unit III has the *least* PYQ evidence** (one SEE paper) | You may under-prepare it. | Treat it as high-risk, not low-priority. |
| **Subnetting/Dijkstra are guaranteed but error-prone** | A single arithmetic slip loses 6–8 marks. | Practise under timed conditions; verify broadcast and host counts. |
| **MSE unit labels conflict with SEE** | You may study the wrong grouping. | Use the SEE split; topics are the same either way. |
| **IPv6 and ARP rest mainly on MSEs/peer notes** | Weak direct SEE evidence. | Prepare at definition + header + transition level; do not skip. |
| **Diagram marks** | Ethernet, IPv4, TCP, OSI all demand labelled diagrams. | Practise drawing each from memory in under 3 minutes. |

---

## M. CONFIDENCE

**High.** Five distinct papers (2025–2026), including a complete SEE, plus three independent handwritten question lists that agree closely with the paper evidence. Frequencies are reliable for the current syllabus.

**Limits:** (1) only one SEE paper for this subject; (2) Unit III rests on a single paper, so its topic mix is the least certain; (3) the 2026-10-29 handwritten list is cropped at the right edge and some items are incomplete; (4) no official faculty list.
