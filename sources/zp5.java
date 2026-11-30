// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zp5 extends gp5 {
    @Override // hp5
    public final /* bridge */ /* synthetic */ hp5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final aq5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = aq5.c;
            return yb9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            aq5 p = aq5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = aq5.c;
        return new apa(obj);
    }
}
