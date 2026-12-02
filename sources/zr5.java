// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
