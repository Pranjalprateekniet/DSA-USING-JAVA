import java.util.*;
public class practicetree {
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val1){
            this.val=val1;
        }
    }
    static class Pair<k,v>{
        private k key;
        private v value;
        public Pair(k key,v value){
            this.key=key;
            this.value=value;
        }
        public k getkey(){
            return key;
        }
        public v getvalue(){
            return value;
        }
    }
    private static TreeNode buildtree(int i,int arr[]){
        if(i>=arr.length)
            return null;
        TreeNode root=new TreeNode(arr[i]);
        root.left=buildtree(2*i+1, arr);
        root.right=buildtree(2*i+2, arr);
        return root;
    }
    private static void inordertraversal(TreeNode root,List<Integer>list){
        if(root==null)
            return;
        inordertraversal(root.left,list);
        list.add(root.val);
        inordertraversal(root.right,list);
        
    }
    private static List<Integer>inorder(TreeNode root){
        List<Integer>ans=new ArrayList<>();
        if(root==null)
            return ans;
        inordertraversal(root, ans);
        return ans;
    }
    private static void leftrecursion(TreeNode root,int level,List<Integer>list){
        if(root==null)
            return;
        if(level==list.size())
            list.add(root.val);
        leftrecursion(root.left, level+1, list);
        leftrecursion(root.right, level+1, list);
    }
    private static List<Integer>leftview(TreeNode root){
        List<Integer>list=new ArrayList<>();
        if(root==null)
            return list;
        leftrecursion(root, 0, list);
        return list;
    }
    private static void rightrecursion(TreeNode root,int level,List<Integer>list){
        if(root==null)
            return;
        if(level==list.size())
            list.add(root.val);
        rightrecursion(root.right, level+1, list);
        rightrecursion(root.left, level+1, list);
    }
    private static List<Integer>rightview(TreeNode root){
        List<Integer>list=new ArrayList<>();
        if(root==null)
            return list;
        rightrecursion(root, 0, list);
        return list;
    }
    private static List<Integer>topview(TreeNode root){
        List<Integer>ans=new ArrayList<>();
        if(root==null)
            return ans;
        TreeMap<Integer,Integer>map=new TreeMap<>();
        Queue<Pair<TreeNode,Integer>>q=new LinkedList<>();
        q.add(new Pair<>(root,0));
        while(!q.isEmpty()){
            Pair<TreeNode,Integer>it=q.poll();
            TreeNode node=it.getkey();
            int line=it.getvalue();
            if(!map.containsKey(line))
                map.put(line,node.val);
            if(node.left!=null){
                q.add(new Pair<TreeNode,Integer>(node.left,line-1));
            }
            if(node.right!=null)
                q.add(new Pair<TreeNode,Integer>(node.right,line+1));

        }
        for(Integer value : map.values())
            ans.add(value);
        return ans;
    }
    private static List<Integer>bottomview(TreeNode root){
        List<Integer>ans=new ArrayList<>();
        if(root==null)
            return ans;
        TreeMap<Integer,Integer>map=new TreeMap<>();
        Queue<Pair<TreeNode,Integer>>q=new LinkedList<>();
        q.add(new Pair<>(root,0));
        while(!q.isEmpty()){
            Pair<TreeNode,Integer>it=q.poll();
            TreeNode node=it.getkey();
            int line=it.getvalue();
            map.put(line,node.val);
            if(node.left!=null)
                q.add(new Pair<TreeNode,Integer>(node.left,line-1));
            if(node.right!=null)
                q.add(new Pair<TreeNode,Integer>(node.right,line+1));

        }
        for(Integer value : map.values()){
            ans.add(value);
        }
        return ans;
    }
    private static List<List<Integer>> levelordertraversal(TreeNode root){
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null)
            return ans;
        Queue<TreeNode>q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode node=q.poll();
                list.add(node.val);
                if(node.left!=null)
                    q.add(node.left);
                if(node.right!=null)
                    q.add(node.right);

            }
            ans.add(list);
        }
        return ans;

        
    }
    private static int maxdepth(TreeNode root){
        if(root==null)
            return 0;
        int left=maxdepth(root.left);
        int right=maxdepth(root.right);
        return 1+Math.max(left,right);
    }
    private static boolean identicaltree(TreeNode p,TreeNode q){
        if(p==null && q==null)
            return true;
        if(p==null || q==null)
            return false;
        if(p.val!=q.val)
            return false;
        return identicaltree(p.left, q.left) && identicaltree(p.right, q.right);
    }
    private int dfs(TreeNode root){
        if(root==null)
            return 0;
        int left=dfs(root.left);
        if(left==-1)
            return -1;
        int right=dfs(root.right);
        if(right==-1)
            return -1;
        if(Math.abs(left-right)>1)
            return -1;
        return 1+Math.max(left,right);
    }

    private boolean isbalanced(TreeNode root){
        return dfs(root)!=-1;
    }
    private static int height(TreeNode root){
        if(root==null)
            return 0;
        int left=height(root.left);
        int right=height(root.right);
        return 1+Math.max(left,right);
    }
    private int diameterofbinarytree(TreeNode root){
        if(root==null)
            return 0;
        int left=height(root.left);
        int right=height(root.right);
        int curr=left+right;
        int leftdia=diameterofbinarytree(root.left);
        int rightdia=diameterofbinarytree(root.right);
        return Math.max(curr,Math.max(leftdia,rightdia));
    }
    private int pathsum(TreeNode root,int max[]){
        if(root==null)
            return 0;
        int left=Math.max(0,pathsum(root.left, max));
        int right=Math.max(0,pathsum(root.right, max));
        max[0]=Math.max(left,right)+root.val;
        return Math.max(left,right)+root.val;
    }
    private int maxpathsum(TreeNode root){
        if(root==null)
            return 0;
        int max[]=new int[1];
        max[0]=Integer.MIN_VALUE;
        pathsum(root,max);
        return max[0];
    }
    private List<List<Integer>>bfs(TreeNode root){
        List<List<Integer>>ans=new ArrayList<>();
        if(root==null)
            return ans;
        Queue<TreeNode>q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode node=q.poll();
                list.add(node.val);
                if(node.left!=null)
                    q.add(node.left);
                if(node.right!=null)
                    q.add(node.right);
            }
            ans.add(list);
        }
        return ans;
    }
    private static boolean ismirror(TreeNode p,TreeNode q){
        if(p==null && q==null)
            return true;
        if(p==null || q==null)
            return false;
        return p.val==q.val && ismirror(p.left, q.right) && ismirror(p.right, q.left); 

    }
    private static boolean issymmetric(TreeNode root){
        return ismirror(root.left, root.right);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of nodes");
        int n=sc.nextInt();
        TreeNode root=null;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            root=buildtree(i,arr);
        }
        

        List<Integer>top=new ArrayList<>(topview(root));
        List<Integer>bottom=new ArrayList<>(bottomview(root));
        List<Integer>left=new ArrayList<>(leftview(root));
        List<Integer>right=new ArrayList<>(rightview(root));
        List<List<Integer>>bfs=new ArrayList<>(levelordertraversal(root));
        for(List<Integer>list : bfs){
            for(Integer value : list){
                System.out.print(value+" ");
            }
            System.out.println();
        }
    }
}
