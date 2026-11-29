// default package

import java.util.Comparator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class vq2 {
    public static final tq2 a = new tq2();
    public static final uq2 b = new uq2(-1);
    public static final uq2 c = new uq2(1);

    public vq2 a(int i, int i2) {
        return tq2.f(Integer.compare(i, i2));
    }

    public vq2 b(Object obj, Object obj2, Comparator comparator) {
        return tq2.f(comparator.compare(obj, obj2));
    }

    public vq2 c(boolean z, boolean z2) {
        return tq2.f(Boolean.compare(z, z2));
    }

    public vq2 d(boolean z, boolean z2) {
        return tq2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
