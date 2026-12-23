import java.util.*;

class LockingTree {

    private int[] parent;
    private List<Integer>[] children;
    private int[] lockedBy;

    public LockingTree(int[] parent) {
        int n = parent.length;
        this.parent = parent;
        children = new ArrayList[n];
        lockedBy = new int[n];

        Arrays.fill(lockedBy, -1);

        for (int i = 0; i < n; i++) {
            children[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            children[parent[i]].add(i);
        }
    }

    public boolean lock(int num, int user) {
        if (lockedBy[num] != -1)
            return false;

        lockedBy[num] = user;
        return true;
    }

    public boolean unlock(int num, int user) {
        if (lockedBy[num] != user)
            return false;

        lockedBy[num] = -1;
        return true;
    }

    public boolean upgrade(int num, int user) {
        // Node must be unlocked
        if (lockedBy[num] != -1)
            return false;

        // No locked ancestor
        int curr = parent[num];
        while (curr != -1) {
            if (lockedBy[curr] != -1)
                return false;
            curr = parent[curr];
        }

        // Unlock locked descendants
        if (!unlockDescendants(num))
            return false;

        // Lock current node
        lockedBy[num] = user;
        return true;
    }

    private boolean unlockDescendants(int node) {
        boolean foundLocked = false;

        for (int child : children[node]) {
            if (unlockDescendants(child))
                foundLocked = true;
        }

        if (lockedBy[node] != -1) {
            lockedBy[node] = -1;
            foundLocked = true;
        }

        return foundLocked;
    }
}

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree obj = new LockingTree(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */