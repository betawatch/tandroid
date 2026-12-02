// default package

import android.view.Menu;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
