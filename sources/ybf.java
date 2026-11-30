// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ybf {
    public static /* synthetic */ boolean a(Unsafe unsafe, ijf ijfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ijfVar, j, obj, obj2)) {
            if (unsafe.getObject(ijfVar, j) != obj && unsafe.getObject(ijfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
