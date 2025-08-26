package java19.service.impl;

import java19.models.Group;
import java19.service.GroupService;

public class GroupServiceImpl implements GroupService {

    Group[] groupsMassiv = new Group[10];
    int groupCount;

    @Override
    public void addGroup(Group newGroup) {
    groupsMassiv[groupCount ++] = newGroup;
        System.out.println(" кошулдуу !");
    }

    @Override
    public void getAllGroups() {
        for (int i = 0; i < groupCount; i++) {
            System.out.println(" get all  group " + groupsMassiv[i]);
        }
    }


}
