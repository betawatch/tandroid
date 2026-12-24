// default package

import java.util.Comparator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class yr2 {
    public static final wr2 a = new wr2();
    public static final xr2 b = new xr2(-1);
    public static final xr2 c = new xr2(1);

    public yr2 a(int i, int i2) {
        return wr2.f(Integer.compare(i, i2));
    }

    public yr2 b(Object obj, Object obj2, Comparator comparator) {
        return wr2.f(comparator.compare(obj, obj2));
    }

    public yr2 c(boolean z, boolean z2) {
        return wr2.f(Boolean.compare(z, z2));
    }

    public yr2 d(boolean z, boolean z2) {
        return wr2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
