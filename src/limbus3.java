/*
Menu System:

System.out.println("Pick Character Ally or Nemesis: ")
String Option1 = sc.nextLine;

while Option1 != Ready
{
    if Option1 == Ally
    {
        System.out.println("HP: " + HP);
        System.out.println("SP: " + SP);
        System.out.println("S1: " + S1);
        System.out.println("S2: " + S2);
        System.out.println("S3: " + S3);
    }
    if Option1 == Enemy
    {
        System.out.println("HP: " + HP);
        System.out.println("SP: " + SP);
        System.out.println("S1: " + S1);
        System.out.println("S2: " + S2);
        System.out.println("S3: " + S3);
    }
}

Attack DMG Roll:

Random rnd = new Random();
for (int coin : character)
{
    int roll = rnd.nextInt(100) + 1;
    int skillCheck = roll + character.sanity;

    if skillCheck >= 51
    {
        bonusAttack += character.bonusDamage;
        continue
    }
}
System.out.println("Total Attack: " + totalAttack);

Combat System:
if (allyHP < 0)
{
    allyHP = 0;
}
if (enemyHP < 0)
{
    enemyHP = 0;
}

while (allyHP > 0 && enemyHP > 0)
{
    System.out.println("Your Turn!");
    System.out.println("Ally HP: " + allyHP);
    System.out.println("Enemy HP: " + enemyHP);

    System.out.println("Choose Attack:");
    System.out.println("1. S1");
    System.out.println("2. S2");
    System.out.println("3. S3");

    int choice = sc.nextInt();
    int damage = 0;

    if choice = "1"
    {

    }
    if choice = "2"
    {
        
    }
    if choice = "3"
    {
        
    }

    enemyHP -= damage;


    System.out.println("Enemy HP: " + enemyHP);

    if (enemyHP <= 0)
    {
        System.out.println("The enemy hath been slain");
        break;
    }

    // ENEMY TURN
    
    switch (choice)
    System.out.println("Enemy Turn!");

    (Random to decide enemy attack and build combat from there)

    allyHP -= enemyDamage;


    System.out.println("Your HP: " + allyHP);
}

if (enemyHP > 0)
{
    System.out.println("VICTORY!");
}
if (allyHP < 0)
{
    System.out.println("DEFEAT!");
}
*/