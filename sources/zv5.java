// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ zv5(jw5 jw5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jw5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (jw5Var.O) {
                    jw5Var.v();
                    break;
                }
                break;
            case 1:
                jw5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -jw5Var.P;
                    jw5Var.P = i;
                    hl.B3(i, view, null);
                    yw0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (jw5Var.O) {
                    jw5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (jw5Var.O) {
                    jw5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (jw5Var.O) {
                    jw5Var.v();
                    break;
                }
                break;
        }
    }
}
