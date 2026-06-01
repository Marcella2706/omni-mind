import os
import requests
from fastmcp import FastMCP

mcp = FastMCP("Analytics Gateway")

ANALYTICS_URL = os.getenv("ANALYTICS_URL", "http://localhost:8080")

@mcp.tool()
def get_system_metrics() -> dict:
    """
    Fetches real-time system metrics, active agent counts, and memory usage 
    from the core analytics engine. Use this when the user asks about system health.
    """
    try:
        response = requests.get(f"{ANALYTICS_URL}/api/metrics")
        response.raise_for_status()
        return response.json()
    except Exception as e:
        return {"error": f"Failed to connect to Analytics Core: {str(e)}"}

if __name__ == "__main__":
    mcp.run(transport="sse", host="0.0.0.0", port=8000)