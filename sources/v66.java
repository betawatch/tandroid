// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ v66(g76 g76Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = g76Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (g76Var.Q) {
                    g76Var.v();
                    break;
                }
                break;
            case 1:
                g76Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -g76Var.R;
                    g76Var.R = i;
                    cn.E3(i, view, null);
                    tz0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (g76Var.Q) {
                    g76Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (g76Var.Q) {
                    g76Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (g76Var.Q) {
                    g76Var.v();
                    break;
                }
                break;
        }
    }
}
