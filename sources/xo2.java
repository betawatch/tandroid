// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo2 implements qhc, rhc, uv7, ni7 {
    public final /* synthetic */ ap2 a;

    public /* synthetic */ xo2(ap2 ap2Var) {
        this.a = ap2Var;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(fdcVar, view));
    }

    @Override // ni7
    public final void i(boolean z) {
        ap2 ap2Var = this.a;
        ap2Var.finishFragment();
        ap2Var.getNotificationCenter().k(nr7.J2, Long.valueOf(-ap2Var.c), null, ap2Var.J, Boolean.valueOf(z));
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((fdc) obj);
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        lt5 f = e8dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return e8d.b;
    }
}
