package repository;

import entity.Group;

import java.util.Optional;

public class GroupRepository extends InMemoryRepository<String, Group>{
    @Override
    String getId(Group group) {
        return group.getId();
    }

    public Optional<Group> findByGroupId(String groupId) {
        return store.values().stream().filter(group -> group.getId().equals(groupId)).findFirst();
    }
}
