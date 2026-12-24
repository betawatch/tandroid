// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w87 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g97 b;

    public /* synthetic */ w87(g97 g97Var, byte b) {
        this.a = b;
        this.b = g97Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g97 g97Var = this.b;
        switch (b) {
            case 0:
                g97Var.dismiss();
                break;
            default:
                if (g97Var.r.g()) {
                    g97Var.f.getClass();
                    v97.j(2);
                }
                g97Var.dismiss();
                break;
        }
    }
}
