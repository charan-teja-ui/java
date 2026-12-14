
n = int(input("Enter a number: "))

temp = n
count = len(str(n))
sum = 0

while temp > 0:
    digit = temp % 10
    sum += digit ** count
    count -= 1
    temp //= 10

if sum == n:
    print(n, "is a Disarium Number")
else:
    print(n, "is not a Disarium Number")
