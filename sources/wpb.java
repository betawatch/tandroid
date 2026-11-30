// default package

import android.view.Menu;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wpb implements j16, i16 {
    public final /* synthetic */ iu3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ wpb(iu3 iu3Var, Menu menu) {
        this.a = iu3Var;
        this.b = menu;
    }

    @Override // j16
    public final void a(String str) {
        iu3 iu3Var = this.a;
        iu3Var.b = str;
        iu3Var.b(this.b);
    }

    @Override // i16
    public final void n(Exception exc) {
        ed4.d("mlkit: failed to detect language in selection");
        ed4.g(exc, true);
        iu3 iu3Var = this.a;
        iu3Var.b = null;
        iu3Var.b(this.b);
    }
}
