package service;

import entity.Group;
import entity.User;
import factory.EntityFactory;
import repository.GroupRepository;

import java.util.List;

public class GroupService {
    private GroupRepository groupRepository;
    public GroupService(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    public Group createGroup(String name, String description, List<User> users) {
        Group group = EntityFactory.createGroup(name, description, users);
        groupRepository.save(group);
        return group;
    }
}
