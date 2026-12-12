public class Codec {

    int i = 0; // Class-level variable

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {

        List<String> res = new ArrayList<>();

        dfsSerialize(root, res);

        return String.join(",", res);
    }

    private void dfsSerialize(TreeNode node, List<String> res) {

        if (node == null) {
            res.add("N");
            return;
        }

        res.add(String.valueOf(node.val));

        dfsSerialize(node.left, res);
        dfsSerialize(node.right, res);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] vals = data.split(",");

        // i = 0; // Reset index for every deserialization

        return dfsDeserialize(vals);
    }

    private TreeNode dfsDeserialize(String[] vals) {

        if (vals[i].equals("N")) {
            i++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(vals[i]));

        i++;

        node.left = dfsDeserialize(vals);
        node.right = dfsDeserialize(vals);

        return node;
    }
}