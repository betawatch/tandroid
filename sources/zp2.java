// default package

import java.util.Comparator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class zp2 {
    public static final xp2 a = new xp2();
    public static final yp2 b = new yp2(-1);
    public static final yp2 c = new yp2(1);

    public zp2 a(int i, int i2) {
        return xp2.f(Integer.compare(i, i2));
    }

    public zp2 b(Object obj, Object obj2, Comparator comparator) {
        return xp2.f(comparator.compare(obj, obj2));
    }

    public zp2 c(boolean z, boolean z2) {
        return xp2.f(Boolean.compare(z, z2));
    }

    public zp2 d(boolean z, boolean z2) {
        return xp2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
