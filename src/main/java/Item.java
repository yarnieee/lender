/*
TLDR, learning objectives
RCS/VCS
- who defines coding standards?
- git show <commit hash> shows contents of specific commit
- git checkout <commit hash> go to a specific commit or another branch. 
- git diff <commit hash 1> <commit hash 2>

OOP
- Abstraction: hide low level implementation details and preserve only relevant information.
- Encapsulation: data and related functions are packaged within one object; access control (private methods/attributes cannot be accessed from outside the object)
- Inheritance & Polymorphism comes later -- 4 HORSEMEN OF OOP
*/

public class Item {
    private String name;
    private int count;
    
    // ctrl + . in vscode -> generate getter and setter methods
    // in intellij: alt + insert does the same thing

    //this is the constructor
    public Item(String name, int count) {
        this.name = name;
        this.count = count;
    }

    //these are the getter and setter methods. private attributes cannot be accessed outside the object so u need get/set methods for this
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }
}
