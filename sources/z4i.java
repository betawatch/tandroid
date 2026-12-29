// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class z4i {
    public static s4i a;

    public static synchronized n3i a(b2i b2iVar) {
        n3i n3iVar;
        synchronized (z4i.class) {
            s4i s4iVar = a;
            if (s4iVar == null) {
                s4iVar = new s4i((byte) 0);
                a = s4iVar;
            }
            n3iVar = (n3i) s4iVar.c(b2iVar);
        }
        return n3iVar;
    }
}
