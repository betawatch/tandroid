// default package

import android.view.Menu;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xrb implements b36, a36 {
    public final /* synthetic */ wv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ xrb(wv3 wv3Var, Menu menu) {
        this.a = wv3Var;
        this.b = menu;
    }

    @Override // b36
    public final void a(String str) {
        wv3 wv3Var = this.a;
        wv3Var.b = str;
        wv3Var.b(this.b);
    }

    @Override // a36
    public final void l(Exception exc) {
        ve4.d("mlkit: failed to detect language in selection");
        ve4.g(exc, true);
        wv3 wv3Var = this.a;
        wv3Var.b = null;
        wv3Var.b(this.b);
    }
}
