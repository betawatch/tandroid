// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ wu5(gv5 gv5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = gv5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (gv5Var.O) {
                    gv5Var.v();
                    break;
                }
                break;
            case 1:
                gv5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -gv5Var.P;
                    gv5Var.P = i;
                    gl.B3(i, view, null);
                    yw0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (gv5Var.O) {
                    gv5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (gv5Var.O) {
                    gv5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (gv5Var.O) {
                    gv5Var.v();
                    break;
                }
                break;
        }
    }
}
