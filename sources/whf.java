// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class whf {
    public static /* synthetic */ boolean a(Unsafe unsafe, xof xofVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(xofVar, j, obj, obj2)) {
            if (unsafe.getObject(xofVar, j) != obj && unsafe.getObject(xofVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
