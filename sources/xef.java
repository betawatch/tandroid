// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
