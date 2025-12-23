# Spring Boot Batch – COVID-19 CSV to MySQL Processor

## Overview
This project demonstrates the use of **Spring Boot Batch** for bulk data processing.
It reads COVID-19 case data from a **CSV file**, transforms country names from
**lowercase to uppercase**, and stores the processed records into a **MySQL database**.

The application follows the standard **Spring Batch architecture** using
`ItemReader`, `ItemProcessor`, and `ItemWriter` with **chunk-oriented processing**
to efficiently handle large datasets.

---

## Batch Job Flow
1. **ItemReader**
   - Reads COVID-19 data from a CSV file.
   - Maps each row to a Java entity.

2. **ItemProcessor**
   - Applies transformation logic.
   - Converts country names from lowercase to uppercase.

3. **ItemWriter**
   - Writes the transformed records into a MySQL database.
   - Uses chunk processing for better performance.

---

## Tech Stack
- Java
- Spring Boot
- Spring Batch
- MySQL
- CSV File Processing
- Maven
