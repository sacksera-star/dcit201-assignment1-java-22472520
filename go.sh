set -e
unzip -o assignment1.zip
(cd q1-encapsulation && javac *.java && java WalletTest)
(cd q2-inheritance && javac *.java && java VehicleTest)
(cd q3-polymorphism && javac *.java && java PayrollTest)
(cd q4-abstraction && javac *.java && java NotificationTest)
git rm -q --cached assignment1.zip go.sh
git add .gitignore q1-encapsulation && git commit -m "Q1: add encapsulation"
git add q2-inheritance && git commit -m "Q2: add inheritance"
git add q3-polymorphism && git commit -m "Q3: add polymorphism"
git add q4-abstraction && git commit -m "Q4: add abstraction"
git add README.md && git commit -m "Add README"
git push
rm assignment1.zip go.sh
echo "DONE"
