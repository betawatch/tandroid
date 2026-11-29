// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vq5 extends cq5 {
    @Override // dq5
    public final /* bridge */ /* synthetic */ dq5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final wq5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = wq5.c;
            return ic9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            wq5 p = wq5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = wq5.c;
        return new ipa(obj);
    }
}
