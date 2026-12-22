package design_patterns.creational.prototype.gamebot;

public interface Cloneable<T> {
    T customizedClone();
}

//no hardcoded type. make it generic so that we can use it for any class and return the same type of object
//without generic, it can be a void or GameBotCharacters customizedClone()
