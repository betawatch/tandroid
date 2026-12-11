// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class xef {
    public static /* synthetic */ boolean a(Unsafe unsafe, qxd qxdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(qxdVar, j, obj, obj2)) {
            if (unsafe.getObject(qxdVar, j) != obj && unsafe.getObject(qxdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
