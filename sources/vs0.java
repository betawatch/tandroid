// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt0 b;

    public /* synthetic */ vs0(dt0 dt0Var, byte b) {
        this.a = b;
        this.b = dt0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dt0 dt0Var = this.b;
        switch (b) {
            case 0:
                lxa lxaVar = dt0Var.J;
                inb inbVar = dt0Var.a;
                lxaVar.a(inbVar == null ? "" : inbVar.E);
                break;
            default:
                dt0Var.J.b(dt0Var.a.E);
                break;
        }
    }
}
