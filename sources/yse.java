// default package

import android.view.Menu;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yse implements s26, r26 {
    public final /* synthetic */ uv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ yse(uv3 uv3Var, Menu menu) {
        this.a = uv3Var;
        this.b = menu;
    }

    @Override // s26
    public final void a(String str) {
        uv3 uv3Var = this.a;
        uv3Var.b = str;
        uv3Var.b(this.b);
    }

    @Override // r26
    public final void m(Exception exc) {
        qe4.d("mlkit: failed to detect language in selection");
        qe4.g(exc, true);
        uv3 uv3Var = this.a;
        uv3Var.b = null;
        uv3Var.b(this.b);
    }
}
