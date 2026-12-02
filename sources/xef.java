// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
