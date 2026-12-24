// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class wv5 extends dv5 {
    @Override // ev5
    public final /* bridge */ /* synthetic */ ev5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final xv5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = xv5.c;
            return nk9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            xv5 p = xv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = xv5.c;
        return new hya(obj);
    }
}
