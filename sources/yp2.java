// default package

import java.util.Comparator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class yp2 {
    public static final wp2 a = new wp2();
    public static final xp2 b = new xp2(-1);
    public static final xp2 c = new xp2(1);

    public yp2 a(int i, int i2) {
        return wp2.f(Integer.compare(i, i2));
    }

    public yp2 b(Object obj, Object obj2, Comparator comparator) {
        return wp2.f(comparator.compare(obj, obj2));
    }

    public yp2 c(boolean z, boolean z2) {
        return wp2.f(Boolean.compare(z, z2));
    }

    public yp2 d(boolean z, boolean z2) {
        return wp2.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
