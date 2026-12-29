// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class yl6 {
    public static yl6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            ll llVar = new ll((byte) 0);
            llVar.b = simpleName;
            return llVar;
        }
        String simpleName2 = cls.getSimpleName();
        ll llVar2 = new ll((byte) 1);
        llVar2.b = Logger.getLogger(simpleName2);
        return llVar2;
    }

    public abstract void b(String str);
}
