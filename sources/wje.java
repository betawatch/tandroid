// default package

import android.view.Menu;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wje implements d66, c66 {
    public final /* synthetic */ lx3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ wje(lx3 lx3Var, Menu menu) {
        this.a = lx3Var;
        this.b = menu;
    }

    @Override // d66
    public final void a(String str) {
        lx3 lx3Var = this.a;
        lx3Var.b = str;
        lx3Var.b(this.b);
    }

    @Override // c66
    public final void l(Exception exc) {
        ug4.d("mlkit: failed to detect language in selection");
        ug4.g(exc, true);
        lx3 lx3Var = this.a;
        lx3Var.b = null;
        lx3Var.b(this.b);
    }
}
