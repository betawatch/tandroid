// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zr5 extends gr5 {
    @Override // hr5
    public final /* bridge */ /* synthetic */ hr5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final as5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = as5.c;
            return ke9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            as5 p = as5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = as5.c;
        return new ora(obj);
    }
}
