// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs0 b;

    public /* synthetic */ wr0(gs0 gs0Var, byte b) {
        this.a = b;
        this.b = gs0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gs0 gs0Var = this.b;
        switch (b) {
            case 0:
                wia wiaVar = gs0Var.a0;
                m8b m8bVar = gs0Var.a;
                wiaVar.a(m8bVar == null ? "" : m8bVar.E);
                break;
            default:
                gs0Var.a0.b(gs0Var.a.E);
                break;
        }
    }
}
