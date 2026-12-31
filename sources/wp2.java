// default package

import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wp2 {
    public static final up2 a = new up2();
    public static final vp2 b = new vp2(-1);
    public static final vp2 c = new vp2(1);

    public wp2 a(int i, int i2) {
        return up2.g(Integer.compare(i, i2));
    }

    public wp2 b(long j, long j2) {
        return up2.g(Long.compare(j, j2));
    }

    public wp2 c(Object obj, Object obj2, Comparator comparator) {
        return up2.g(comparator.compare(obj, obj2));
    }

    public wp2 d(boolean z, boolean z2) {
        return up2.g(Boolean.compare(z, z2));
    }

    public wp2 e(boolean z, boolean z2) {
        return up2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}
