# Start with a lightweight version of Linux with Python pre-installed
FROM python:3.12-slim
WORKDIR /app

# Copy the requirements file and install the dependencies
# The --no-cache-dir flag keeps the image small by deleting leftover setup files
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy your actual Python script
COPY main.py .

# Expose port 8000 so the AI can connect to the SSE stream
EXPOSE 8000

# We don't need Uvicorn commands anymore since FastMCP handles it!
CMD ["python", "main.py"]