import java.util.ArrayList;
import java.util.Arrays;

public class S3Service {

    public static void main(String[] args) {
        
    }
}

class S3Object {

    private String objectName;
    private int objectSize;

    public S3Object(String objectName, int objectSize) {
        this.objectName = objectName;
        this.objectSize = objectSize;
    }

    public String getObjectName() {
        return objectName;
    }

    public int getObjectSize() {
        return objectSize;
    }

    public void setobjectName(String objName){
        this.objectName = objName;
    }

    public void setObjectSize(int objSize){
        this.objectSize = objSize;
    }
}

class S3Bucket{
    String bucketName;
    String region;
    ArrayList<S3Object> objects;

    S3Bucket(String bucketName, String region){
        this.bucketName = bucketName;
        this.region = region;
        this.objects = new ArrayList<>();
    }

    void uploadObject(String objectName, int objectSize){
        objects.add(new S3Object(objectName, objectSize));
    }

    boolean deleteObject (String objectName){

        for (int i=0;i<objects.size();i++){
            if(objects.get(i).getObjectName().equals(objectName)){
                objects.remove(i);
                return true;
            }
        }
        return false;

    }

    int getStorageUsed(){
        int sum =0;
        for (S3Object obj: objects){
            sum += obj.getObjectSize();
        }
        return sum;
    }

    
}