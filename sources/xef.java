// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class xef {
    public static /* synthetic */ boolean a(Unsafe unsafe, dmf dmfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(dmfVar, j, obj, obj2)) {
            if (unsafe.getObject(dmfVar, j) != obj && unsafe.getObject(dmfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
