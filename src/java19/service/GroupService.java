package java19.service;

import java19.models.Group;

public interface GroupService {

    //  этот метод  default ный с телами у этого не
    //  будеть реализации на чайл классе
    default public void add(){
    }

     // crud
    void  addGroup(Group newGroup);
    void  getAllGroups();



}
