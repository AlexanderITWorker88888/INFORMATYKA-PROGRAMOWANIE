################################################################################
################ Methods versus function (metoda vs funkcja)
################################################################################
################################## Example 1: 
# a = [2, 70, 5, 6]
# a.sort(reverse=True)  # call method on object
# print(a)
#
# a = [2, 70, 5, 6]
# a = sorted(a, reverse=True)  # override of a variable
# print(a)

################################################################################
######## Function: break() and continue()
################################################################################
## Funkcja break() jest używana często do zakończenia programu/pętli (for, while)
## podczas gdy funkcja continue() pozwala opuścić blok instrukcji
## i wrócić do początku pętli.

################### Example 1: the program only prints the numbers 0 1 2 3 4
# list_1 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
# licz = 0
# while licz in list_1:
#     print(list_1[licz]),
#     licz += 1  # licz = licz + 1
#     if licz >= 5:
#         break

####### Example: the program prints out only odd numbers: 1 3 5 7 9
# for x in range(1, 10):
#     if x % 2 == 0:  # Sprawdź, czy x jest parzystą liczbą
#         continue
#     print(x)

################################################################################
## Function with multiple arguments: args, kwargs
################################################################################

################################## Example 1:  sum of a sequence of numbers
# def suma(*args):
#     if not args:                        # case: no input parameters
#         return('no parameters')
#     return(sum(args))
#
# print(suma(1,2,3))
# print(suma(1,2,3,4,5,6))


############# Example 2: Sum of arithmetic sequence
## functional requirements:  
##  minimum number of input parameters: 1

# def suma2(x,*args):
#     sumaLiczb = x + sum(args)
#     return(sumaLiczb)
#
# print(suma2(100,1,2,3))

############  Example 3:   Sum the first four elements of arithmetic sequence
## functional requirements:  
##  minimum number of input parameters: 4

# def sum2(*args):
#     if bool(args):
#         sumaLiczb = args[0] + args[1] + args[2] + args[3]
#     else:
#         sumaLiczb = 0
#     
#      print(sumaLiczb)
#     return(None)
#
# sum2(1,2,3,4,5,6,7,8,9,10)
# sum2()

############  Example 3:   Sum the three elements 
## functional requirements:  
## minimum number of input parameters: 3
## user enter the name of input parameters

# def dict1(**kwargs):
#    for klucz, wartosc in kwargs.items():
#        print(klucz, wartosc)
#
# dict1(a=1, b=2, c=3)

############  Example 4: Say hello to a friend
## functional requirements:  
## minimum number of input parameters: unknown
## name of input parameters: unknown

# def hello(**kwargs):
#     for key, value in kwargs.items():
#         print("{0} = {1}".format(key, value))
#
# hallo(firstname="John", secondname='Smith')
# hallo(user="John")

############  Example 5: unpack list

# list_arg = [1, 3, 5]
#
# def unpack1(arg1, arg2, arg3):
#     print(arg1)
#     print(arg2)
#     print(arg3)
#
#
# unpack1(*list_arg)     
#####################################################
################################################################################
################################################################################


########################## Zadania do wykonania
# # ################################ Task 1
## A website requires the users to input username and password to register. 
## Create function to check the validity of password input by users.
## Using continue() or break().
## Following are the criteria for checking the password:
## 1. At least 1 letter between [a-z]
## 2. At least 1 number between [0-9]
## 3. At least 1 letter between [A-Z]
## 4. Minimum length of transaction password: 4
## 5. Maximum length of transaction password: 8
## You should to document your code by using python docstrings (google)
## Save result to *.txt file
def is_valid_password(password):
    """
    Checks if the given password meets the specified criteria.
    
    Args:
        password (str): The password to validate.
    
    Returns:
        bool: True if the password is valid, False otherwise.
    """
    # Check the length of the password
    if len(password) < 4 or len(password) > 8:
        return False
    
    # Initialize flags for lowercase, uppercase, and digit presence
    has_lowercase = False
    has_uppercase = False
    has_digit = False
    
    # Iterate through each character in the password
    for char in password:
        if char.islower():
            has_lowercase = True
        elif char.isupper():
            has_uppercase = True
        elif char.isdigit():
            has_digit = True
    
    # Check if all criteria are met
    return has_lowercase and has_uppercase and has_digit

# Example usage:
user_password = input("Enter a password: ")
if is_valid_password(user_password):
    print("Valid password!")
else:
    print("Invalid password. Please check the criteria.")

################ Task 2
## Write a function which will find all such numbers which are divisible by 7 but
## are not a multiple of 5  in range  from x to y (both included).
## The numbers obtained should be printed in a comma-separated sequence on a 
## single line. 
## You should to document your code by using python docstrings 
## (dokumentacja kodu styl google)
## Don't forget to handle exceptions (obsłudze wyjątków)
## Save result to *.pkl file use picle package
# '''
# ##### do testów możesz użyć:
# x = 1000
# # y = 2101
# # my_list = list(range(x,y,1))
# # print(my_list)
# 
import pickle

def find_numbers(x, y):
    """
    Finds numbers in the range [x, y] that are divisible by 7 but not multiples of 5.
    
    Args:
        x (int): Start of the range (inclusive).
        y (int): End of the range (inclusive).
    
    Returns:
        list: List of valid numbers.
    """
    try:
        valid_numbers = [num for num in range(x, y + 1) if num % 7 == 0 and num % 5 != 0]
        return valid_numbers
    except Exception as e:
        raise ValueError(f"Error occurred: {e}")

def save_to_pickle(numbers, filename):
    """
    Saves a list of numbers to a .pkl file.
    
    Args:
        numbers (list): List of numbers.
        filename (str): Name of the .pkl file.
    """
    try:
        with open(filename, 'wb') as file:
            pickle.dump(numbers, file)
    except Exception as e:
        raise ValueError(f"Error occurred while saving to {filename}: {e}")

if __name__ == "__main__":
    try:
        start_range = int(input("Enter the start of the range: "))
        end_range = int(input("Enter the end of the range: "))
        
        valid_numbers = find_numbers(start_range, end_range)
        print(f"Valid numbers: {', '.join(map(str, valid_numbers))}")
        
        filename = "valid_numbers.pkl"
        save_to_pickle(valid_numbers, filename)
        print(f"Result saved to {filename}")
    except ValueError:
        print("Invalid input. Please enter valid integers for the range.")

################ Task 3
## Create function with multiple arguments (x1,x2,...,xn) that accepts a sequence of 
## comma-separated numbers from console and returns:
## x1^x1  if number of input parameters equals 1 than y = x1^x1 
## x1^x1, x2^x2 if number of input parameters equals 2
## x1^x1, x2^x2, x3^x3 if number of input parameters equals 3  
## .... 
## x1^x1, ... , x99^x99 if number of input parameters equals 99 
## if number of input parameters equals greater than 100 will display an error message.
## Requirements: 
## You should to document your code by using python docstrings (google)
############### 
def calculate_powers(*args):
    """
    Calculates the powers of the input numbers and returns the results.

    Args:
        *args: Variable-length argument list containing the input numbers.

    Returns:
        str: Comma-separated sequence of results.
    """
    if len(args) == 1:
        # If only one argument, return x1^x1
        result = args[0] ** args[0]
        return str(result)
    elif len(args) == 2:
        # If two arguments, return x1^x1, x2^x2
        result1 = args[0] ** args[0]
        result2 = args[1] ** args[1]
        return f"{result1}, {result2}"
    elif len(args) == 3:
        # If three arguments, return x1^x1, x2^x2, x3^x3
        result1 = args[0] ** args[0]
        result2 = args[1] ** args[1]
        result3 = args[2] ** args[2]
        return f"{result1}, {result2}, {result3}"
    elif len(args) == 99:
        # If 99 arguments, return x1^x1, ..., x99^x99
        results = [f"{num}^{num}" for num in args]
        return ", ".join(results)
    else:
        # Display an error message for more than 100 arguments
        return "Error: Too many input parameters. Maximum allowed is 99."

# Example usage:
try:
    user_input = input("Enter comma-separated numbers: ")
    input_numbers = [float(num.strip()) for num in user_input.split(",")]
    result = calculate_powers(*input_numbers)
    print(f"Result: {result}")
except ValueError:
    print("Invalid input. Please enter valid numeric values.")

################ Task 4
## Create function with multiple arguments (x1,x2,...,xn) that accepts a sequence of 
## comma-separated numbers from console and returns:
## x1^x1  if number of input parameters equals 1 than y = x1^x1 
## x1^x1, x2^x2 if number of input parameters equals 2
## x1^x1, x2^x2, x3^x3 if number of input parameters equals 3  
## .... 
## x1^x1, ... , x99^x99 if number of input parameters equals 99 
## if number of input parameters equals greater than 100 will display an error message.
## Requirements: 
## Use: dynamic variable name (exec() or globals() or locals())
## Name of input parameters: x1, x2, ..., xn
## You should to document your code by using python docstrings (google)
## Don't forget to handle exceptions (obsłudze wyjątków)
###############
def calculate_powers(*args):
    """
    Calculates the powers of the input numbers and returns the results.

    Args:
        *args: Variable-length argument list containing the input numbers.

    Returns:
        str: Comma-separated sequence of results.
    """
    try:
        if len(args) == 1:
            # If only one argument, return x1^x1
            result = args[0] ** args[0]
            return str(result)
        elif len(args) == 2:
            # If two arguments, return x1^x1, x2^x2
            result1 = args[0] ** args[0]
            result2 = args[1] ** args[1]
            return f"{result1}, {result2}"
        elif len(args) == 3:
            # If three arguments, return x1^x1, x2^x2, x3^x3
            result1 = args[0] ** args[0]
            result2 = args[1] ** args[1]
            result3 = args[2] ** args[2]
            return f"{result1}, {result2}, {result3}"
        elif len(args) == 99:
            # If 99 arguments, return x1^x1, ..., x99^x99
            results = [f"{num}^{num}" for num in args]
            return ", ".join(results)
        else:
            # Display an error message for more than 100 arguments
            return "Error: Too many input parameters. Maximum allowed is 99."
    except Exception as e:
        raise ValueError(f"Error occurred: {e}")

# Example usage:
try:
    user_input = input("Enter comma-separated numbers: ")
    input_numbers = [float(num.strip()) for num in user_input.split(",")]
    result = calculate_powers(*input_numbers)
    print(f"Result: {result}")
except ValueError:
    print("Invalid input. Please enter valid numeric values.")

########################## Task 5 ########################
## The first step, 
## generate test data: create folder. Create 5 text files to this folder, 
## each file contains more than 5 sentences. 
## Filenames: Text1ID_ABC, Text2ID_405.txt, Text3ID_607.txt, Text4ID_ABC5.txt, Text5ID_DEF.txt
##
## Create function with multiple arguments that:
## a) print all file from folder
## b) if the file name contains 'ABC', count how many words in the text of file 
## contain words with more than 3 letters   
## Next step: decorate this function, add the following functionality:
## a) the function will check how many files have 0 in the filename 
## b) if the file has 0 in the filename then the function counts words in the text of the file 
## c) if the filename contains 'EF.txt', then the function copy this file to 
## 'DocumentLab5copy' directory

import os

def create_test_data_folder():
    folder_name = "TestDataFolder"
    if not os.path.exists(folder_name):
        os.mkdir(folder_name)
    return folder_name

def create_text_files(folder_name):
    filenames = [
        "Text1ID_ABC.txt",
        "Text2ID_405.txt",
        "Text3ID_607.txt",
        "Text4ID_ABC5.txt",
        "Text5ID_DEF.txt"
    ]
    for filename in filenames:
        file_path = os.path.join(folder_name, filename)
        with open(file_path, "w") as file:
            # Write more than 5 sentences to each file
            file.write("This is a sample text. " * 10)  # Adjust as needed

# Create the folder and text files
folder_name = create_test_data_folder()
create_text_files(folder_name)





def print_all_files(folder_name):
    for root, _, files in os.walk(folder_name):
        for file in files:
            print(os.path.join(root, file))

# Call the function to print all files
print_all_files(folder_name)





def count_words_with_ABC(folder_name):
    for root, _, files in os.walk(folder_name):
        for file in files:
            if "ABC" in file:
                with open(os.path.join(root, file), "r") as file:
                    content = file.read()
                    words = content.split()
                    long_words = [word for word in words if len(word) > 3]
                    print(f"File {file}: {len(long_words)} words with more than 3 letters")

# Call the function to count words in relevant files
count_words_with_ABC(folder_name)





import shutil

def process_files(folder_name):
    for root, _, files in os.walk(folder_name):
        for file in files:
            file_path = os.path.join(root, file)
            if "0" in file:
                with open(file_path, "r") as file:
                    content = file.read()
                    words = content.split()
                    print(f"File {file}: {len(words)} words")
            if "EF.txt" in file:
                destination_folder = "DocumentLab5copy"
                destination_path = os.path.join(destination_folder, file)
                shutil.copy(file_path, destination_path)
                print(f"File {file} copied to {destination_folder}")

# Call the decorated function
process_files(folder_name)





