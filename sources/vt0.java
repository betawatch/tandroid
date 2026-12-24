// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du0 b;

    public /* synthetic */ vt0(du0 du0Var, byte b) {
        this.a = b;
        this.b = du0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        du0 du0Var = this.b;
        switch (b) {
            case 0:
                cza czaVar = du0Var.J;
                gpb gpbVar = du0Var.a;
                czaVar.a(gpbVar == null ? "" : gpbVar.E);
                break;
            default:
                du0Var.J.b(du0Var.a.E);
                break;
        }
    }
}
