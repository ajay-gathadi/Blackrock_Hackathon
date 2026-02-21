# BlackRock Hackathon Submission Guide

## Overview
This guide provides step-by-step instructions to submit your project following the hackathon requirements:
1. Public GitHub repository with README
2. Docker image on DockerHub or GitHub Container Registry (runs on port 5477)

---

## Part 1: Push to GitHub (Public Repository)

### Step 1.1: Create a GitHub Repository

1. Go to https://github.com/new
2. Fill in the form:
   - **Repository name:** `BlackRock_Hackathon` (or your preferred name)
   - **Description:** "Automated retirement savings through expense based microinvestments"
   - **Public:** ✅ Select "Public"
   - **Initialize repository:** ❌ Don't initialize (we already have local commits)
3. Click "Create repository"

### Step 1.2: Add Remote and Push

```bash
# Navigate to your project directory
cd /Users/ajaydeepakgathadi/Desktop/BlackRock_Hackathon

# Add GitHub as remote (replace USERNAME with your GitHub username)
git remote add origin https://github.com/USERNAME/BlackRock_Hackathon.git

# Verify the remote was added
git remote -v

# Push all commits to GitHub
git branch -M main
git push -u origin main
```

### Step 1.3: Verify on GitHub

1. Visit: `https://github.com/USERNAME/BlackRock_Hackathon`
2. Verify:
   - ✅ All commits are visible
   - ✅ All files are present
   - ✅ README.md is displayed
   - ✅ Repository is marked "Public"

### Step 1.4: Share the Link

Your public repository link: `https://github.com/USERNAME/BlackRock_Hackathon`

**Share this link with the hackathon team!**

---

## Part 2: Docker Image (DockerHub or GitHub Container Registry)

### Option A: Push to DockerHub (Recommended for Beginners)

#### Step 2A.1: Create DockerHub Account

1. Go to https://hub.docker.com/
2. Sign up for a free account
3. Verify your email

#### Step 2A.2: Create a Repository on DockerHub

1. Log in to DockerHub
2. Click "Create Repository"
3. Fill in:
   - **Name:** `blackrock-hackathon`
   - **Description:** "BlackRock Hackathon - Automated retirement savings application"
   - **Visibility:** Public
4. Click "Create"

#### Step 2A.3: Build and Push Docker Image

```bash
# Navigate to project directory
cd /Users/ajaydeepakgathadi/Desktop/BlackRock_Hackathon

# Login to DockerHub (enter your credentials when prompted)
docker login

# Build the Docker image
# Replace USERNAME with your DockerHub username
docker build -t USERNAME/blackrock-hackathon:latest .

# Tag the image (optional, for versioning)
docker tag USERNAME/blackrock-hackathon:latest USERNAME/blackrock-hackathon:1.0.0

# Push to DockerHub
docker push USERNAME/blackrock-hackathon:latest
docker push USERNAME/blackrock-hackathon:1.0.0

# Verify the push was successful
docker image ls
```

#### Step 2A.4: Verify on DockerHub

1. Log in to DockerHub
2. Visit: `https://hub.docker.com/r/USERNAME/blackrock-hackathon`
3. Verify:
   - ✅ Image is listed
   - ✅ Latest tag is present
   - ✅ Repository is marked "Public"
   - ✅ Shows number of pulls/stars

#### Step 2A.5: Test the Docker Image

```bash
# Pull and run the image from DockerHub
docker run -p 5477:5477 USERNAME/blackrock-hackathon:latest

# The application should start on port 5477
# You'll see: "Tomcat started on port(s): 5477 (http)"

# Test an endpoint (in another terminal)
curl http://localhost:5477/blackrock/challenge/v1/transactions/parse \
  -H "Content-Type: application/json" \
  -d '{"expenses":[{"timestamp":"2026-02-21 10:30:00","amount":500.50}]}'

# Expected response:
# [{"timestamp":"2026-02-21 10:30:00","amount":500.5,"ceiling":600.0,"remanent":99.5}]
```

#### Step 2A.6: Share the Link

Your Docker image link: `docker pull USERNAME/blackrock-hackathon:latest`

Or view it at: `https://hub.docker.com/r/USERNAME/blackrock-hackathon`

---

### Option B: Push to GitHub Container Registry (GHCR)

#### Step 2B.1: Create a GitHub Token

1. Go to https://github.com/settings/tokens/new
2. Select scopes:
   - ✅ `write:packages`
   - ✅ `read:packages`
   - ✅ `delete:packages`
3. Generate token and **copy it** (you won't see it again!)

#### Step 2B.2: Login to GitHub Container Registry

```bash
# Create a token file (optional, for security)
echo YOUR_GITHUB_TOKEN | docker login ghcr.io -u USERNAME --password-stdin

# Or login interactively
docker login ghcr.io
# Username: YOUR_GITHUB_USERNAME
# Password: YOUR_GITHUB_TOKEN
```

#### Step 2B.3: Build and Push Docker Image

```bash
# Navigate to project directory
cd /Users/ajaydeepakgathadi/Desktop/BlackRock_Hackathon

# Build the Docker image
# Username must be lowercase
docker build -t ghcr.io/your-username/blackrock-hackathon:latest .

# Push to GitHub Container Registry
docker push ghcr.io/your-username/blackrock-hackathon:latest

# Also tag as version 1.0.0
docker tag ghcr.io/your-username/blackrock-hackathon:latest ghcr.io/your-username/blackrock-hackathon:1.0.0
docker push ghcr.io/your-username/blackrock-hackathon:1.0.0
```

#### Step 2B.4: Verify on GitHub

1. Go to: `https://github.com/USERNAME?tab=packages`
2. Verify:
   - ✅ `blackrock-hackathon` package is listed
   - ✅ Container type is shown
   - ✅ Package is marked "Public"

#### Step 2B.5: Test the Docker Image

```bash
# Pull and run the image from GHCR
docker run -p 5477:5477 ghcr.io/your-username/blackrock-hackathon:latest

# Test endpoints
curl http://localhost:5477/blackrock/challenge/v1/transactions/parse \
  -H "Content-Type: application/json" \
  -d '{"expenses":[{"timestamp":"2026-02-21 10:30:00","amount":500.50}]}'
```

#### Step 2B.6: Share the Link

Your Docker image pull command: `docker pull ghcr.io/USERNAME/blackrock-hackathon:latest`

Or view it at: `https://github.com/USERNAME/packages`

---

## Final Submission Checklist

Before submitting to the hackathon team, verify:

### GitHub Repository
- [ ] Repository is created and public
- [ ] All commits are pushed
- [ ] README.md is visible and clear
- [ ] Source code is accessible
- [ ] Link format: `https://github.com/USERNAME/BlackRock_Hackathon`

### Docker Image
- [ ] Image is built successfully
- [ ] Image is pushed to DockerHub or GHCR
- [ ] Image is marked as "Public"
- [ ] Application runs on port 5477
- [ ] All 3 API endpoints respond correctly
- [ ] Image can be pulled and run without errors

### API Verification
Test all endpoints work through Docker:

```bash
# 1. Parse endpoint
curl -X POST http://localhost:5477/blackrock/challenge/v1/transactions/parse \
  -H "Content-Type: application/json" \
  -d '{"expenses":[{"timestamp":"2026-02-21 10:30:00","amount":500.50}]}'

# 2. Validator endpoint
curl -X POST http://localhost:5477/blackrock/challenge/v1/transactions/validator \
  -H "Content-Type: application/json" \
  -d '{"wage":10000,"transactions":[{"timestamp":"2026-02-21 10:30:00","amount":500.5,"ceiling":600.0,"remanent":99.5}]}'

# 3. Filter endpoint
curl -X POST http://localhost:5477/blackrock/challenge/v1/transactions/filter \
  -H "Content-Type: application/json" \
  -d '{"q":[],"p":[],"k":[{"start":"2026-01-01 00:00:00","end":"2026-12-31 23:59:59","fixed":100.0,"extra":50.0}],"transactions":[{"timestamp":"2026-02-21 10:30:00","amount":500.5,"ceiling":600.0,"remanent":99.5}]}'
```

---

## Submission Information for Hackathon Team

Provide them with:

```
## Project Submission

**Project Name:** BlackRock Hackathon - Automated Retirement Savings

**GitHub Repository (Public):**
https://github.com/USERNAME/BlackRock_Hackathon

**Docker Image (DockerHub):**
docker pull USERNAME/blackrock-hackathon:latest
Available at: https://hub.docker.com/r/USERNAME/blackrock-hackathon

OR

**Docker Image (GitHub Container Registry):**
docker pull ghcr.io/USERNAME/blackrock-hackathon:latest
Available at: https://github.com/USERNAME/packages

**Port:** 5477

**How to Run:**
docker run -p 5477:5477 USERNAME/blackrock-hackathon:latest

**API Endpoints:**
- POST /blackrock/challenge/v1/transactions/parse
- POST /blackrock/challenge/v1/transactions/validator
- POST /blackrock/challenge/v1/transactions/filter
```

---

## Troubleshooting

### Docker Login Issues
```bash
# If login fails, ensure you're using correct credentials
# For DockerHub: Use your DockerHub username and password/token
# For GHCR: Use your GitHub username and personal access token

# Clear old credentials
docker logout
```

### Port Already in Use
```bash
# If port 5477 is already in use, map to a different port
docker run -p 9999:5477 USERNAME/blackrock-hackathon:latest

# Then access on http://localhost:9999
```

### Image Build Fails
```bash
# Clean build artifacts
docker system prune -a

# Rebuild with verbose output
docker build -t USERNAME/blackrock-hackathon:latest . -v
```

---

## Commands Cheat Sheet

```bash
# Git commands
git remote add origin https://github.com/USERNAME/BlackRock_Hackathon.git
git push -u origin main

# Docker commands
docker login
docker build -t USERNAME/blackrock-hackathon:latest .
docker push USERNAME/blackrock-hackathon:latest
docker run -p 5477:5477 USERNAME/blackrock-hackathon:latest
docker pull USERNAME/blackrock-hackathon:latest
```

---

**Ready to submit! 🚀**
