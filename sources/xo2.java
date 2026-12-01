// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo2 implements thc, uhc, vv7, mi7 {
    public final /* synthetic */ ap2 a;

    public /* synthetic */ xo2(ap2 ap2Var) {
        this.a = ap2Var;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(hdcVar, view));
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((hdc) obj);
    }

    @Override // mi7
    public final void i(boolean z) {
        ap2 ap2Var = this.a;
        ap2Var.finishFragment();
        ap2Var.getNotificationCenter().k(or7.J2, Long.valueOf(-ap2Var.c), null, ap2Var.J, Boolean.valueOf(z));
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        kt5 f = f8dVar.a.f(519);
        this.a.e.setPadding(0, f.b, 0, f.d);
        return f8d.b;
    }
}
