// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class zhi {
    public static /* synthetic */ boolean a(Unsafe unsafe, oxg oxgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(oxgVar, j, obj, obj2)) {
            if (unsafe.getObject(oxgVar, j) != obj && unsafe.getObject(oxgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
