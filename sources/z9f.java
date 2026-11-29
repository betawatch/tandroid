// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class z9f {
    public static x6f a;

    public static int a(int i, int i2) {
        if (i2 < 0) {
            c17.c("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            i3 = Integer.highestOneBit(i2 - 1) << 1;
        }
        return i3 < 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : i3;
    }

    public static synchronized f9f b(k8f k8fVar) {
        f9f f9fVar;
        synchronized (z9f.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 1);
                a = x6fVar;
            }
            f9fVar = (f9f) x6fVar.c(k8fVar);
        }
        return f9fVar;
    }
}
