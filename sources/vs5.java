// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vs5 extends cs5 {
    @Override // ds5
    public final /* bridge */ /* synthetic */ ds5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final ws5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = ws5.c;
            return af9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            ws5 p = ws5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = ws5.c;
        return new esa(obj);
    }
}
