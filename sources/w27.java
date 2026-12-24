// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class w27 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g37 b;

    public /* synthetic */ w27(g37 g37Var, byte b) {
        this.a = b;
        this.b = g37Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g37 g37Var = this.b;
        switch (b) {
            case 0:
                g37Var.dismiss();
                break;
            default:
                if (g37Var.r.g()) {
                    g37Var.f.getClass();
                    u37.j(2);
                }
                g37Var.dismiss();
                break;
        }
    }
}
