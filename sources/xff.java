// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class xff {
    public static /* synthetic */ boolean a(Unsafe unsafe, dnf dnfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(dnfVar, j, obj, obj2)) {
            if (unsafe.getObject(dnfVar, j) != obj && unsafe.getObject(dnfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
