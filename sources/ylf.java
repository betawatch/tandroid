// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ylf {
    public static x6f a;

    public static synchronized glf a(jkf jkfVar) {
        glf glfVar;
        synchronized (ylf.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 3);
                a = x6fVar;
            }
            glfVar = (glf) x6fVar.c(jkfVar);
        }
        return glfVar;
    }
}
