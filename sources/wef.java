// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class wef {
    public static /* synthetic */ boolean a(Unsafe unsafe, cmf cmfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(cmfVar, j, obj, obj2)) {
            if (unsafe.getObject(cmfVar, j) != obj && unsafe.getObject(cmfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
