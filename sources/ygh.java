// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ygh {
    public static /* synthetic */ boolean a(Unsafe unsafe, ylh ylhVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ylhVar, j, obj, obj2)) {
            if (unsafe.getObject(ylhVar, j) != obj && unsafe.getObject(ylhVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
