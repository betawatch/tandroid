// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
