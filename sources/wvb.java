// default package

import android.view.Menu;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wvb implements p56, o56 {
    public final /* synthetic */ sw3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ wvb(sw3 sw3Var, Menu menu) {
        this.a = sw3Var;
        this.b = menu;
    }

    @Override // p56
    public final void a(String str) {
        sw3 sw3Var = this.a;
        sw3Var.b = str;
        sw3Var.b(this.b);
    }

    @Override // o56
    public final void k(Exception exc) {
        zf4.d("mlkit: failed to detect language in selection");
        zf4.g(exc, true);
        sw3 sw3Var = this.a;
        sw3Var.b = null;
        sw3Var.b(this.b);
    }
}
