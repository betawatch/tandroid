// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class yk6 {
    public static yk6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            zk zkVar = new zk((byte) 0);
            zkVar.b = simpleName;
            return zkVar;
        }
        String simpleName2 = cls.getSimpleName();
        zk zkVar2 = new zk((byte) 1);
        zkVar2.b = Logger.getLogger(simpleName2);
        return zkVar2;
    }

    public abstract void b(String str);
}
