// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class zmf {
    public static x6f a;

    public static synchronized rmf a(fmf fmfVar) {
        rmf rmfVar;
        synchronized (zmf.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 4);
                a = x6fVar;
            }
            rmfVar = (rmf) x6fVar.c(fmfVar);
        }
        return rmfVar;
    }

    public static synchronized rmf b() {
        rmf a2;
        synchronized (zmf.class) {
            a2 = a(new fmf());
        }
        return a2;
    }
}
