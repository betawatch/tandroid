// default package

import java.util.Comparator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class zt2 {
    public static final xt2 a = new xt2();
    public static final yt2 b = new yt2(-1);
    public static final yt2 c = new yt2(1);

    public zt2 a(int i, int i2) {
        return xt2.g(Integer.compare(i, i2));
    }

    public zt2 b(long j, long j2) {
        return xt2.g(Long.compare(j, j2));
    }

    public zt2 c(Object obj, Object obj2, Comparator comparator) {
        return xt2.g(comparator.compare(obj, obj2));
    }

    public zt2 d(boolean z, boolean z2) {
        return xt2.g(Boolean.compare(z, z2));
    }

    public zt2 e(boolean z, boolean z2) {
        return xt2.g(Boolean.compare(z2, z));
    }

    public int f() {
        return 0;
    }
}
