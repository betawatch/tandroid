// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g95 b;

    public /* synthetic */ w85(g95 g95Var, byte b) {
        this.a = b;
        this.b = g95Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g95 g95Var = this.b;
        switch (b) {
            case 0:
                if (!g95Var.a() && !g95Var.d) {
                    g95Var.d = false;
                    if (!g95Var.f) {
                        g95Var.f = true;
                        g95Var.b.c();
                    }
                    if (!g95Var.e) {
                        g95Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!g95Var.a() && !g95Var.d) {
                    g95Var.d = false;
                    if (!g95Var.f) {
                        g95Var.f = true;
                        g95Var.b.c();
                    }
                    if (!g95Var.e) {
                        g95Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
