// default package

import android.view.Menu;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xrb implements c36, b36 {
    public final /* synthetic */ xv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ xrb(xv3 xv3Var, Menu menu) {
        this.a = xv3Var;
        this.b = menu;
    }

    @Override // c36
    public final void a(String str) {
        xv3 xv3Var = this.a;
        xv3Var.b = str;
        xv3Var.b(this.b);
    }

    @Override // b36
    public final void l(Exception exc) {
        ve4.d("mlkit: failed to detect language in selection");
        ve4.g(exc, true);
        xv3 xv3Var = this.a;
        xv3Var.b = null;
        xv3Var.b(this.b);
    }
}
