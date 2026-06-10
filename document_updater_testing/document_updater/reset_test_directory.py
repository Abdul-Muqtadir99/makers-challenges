import os
import shutil

test_directory = "test1_directory"

# If test1_directory already exists, delete it completely
if os.path.exists(test_directory):
    shutil.rmtree(test_directory)

# Create fresh folder structure
os.mkdir(test_directory)
os.mkdir(test_directory + "/originals")
os.mkdir(test_directory + "/updates")

# Create empty allowlist and droplist files
open(test_directory + "/allowlist", "w").close()
open(test_directory + "/droplist", "w").close()

print("test1_directory has been reset.")