// default package

import android.view.Menu;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wrb implements a36, z26 {
    public final /* synthetic */ wv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ wrb(wv3 wv3Var, Menu menu) {
        this.a = wv3Var;
        this.b = menu;
    }

    @Override // a36
    public final void a(String str) {
        wv3 wv3Var = this.a;
        wv3Var.b = str;
        wv3Var.b(this.b);
    }

    @Override // z26
    public final void l(Exception exc) {
        ue4.d("mlkit: failed to detect language in selection");
        ue4.g(exc, true);
        wv3 wv3Var = this.a;
        wv3Var.b = null;
        wv3Var.b(this.b);
    }
}
