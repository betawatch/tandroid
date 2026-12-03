// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class wff {
    public static /* synthetic */ boolean a(Unsafe unsafe, cnf cnfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(cnfVar, j, obj, obj2)) {
            if (unsafe.getObject(cnfVar, j) != obj && unsafe.getObject(cnfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
