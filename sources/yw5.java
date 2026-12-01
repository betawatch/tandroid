// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ yw5(ix5 ix5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ix5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (ix5Var.O) {
                    ix5Var.v();
                    break;
                }
                break;
            case 1:
                ix5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -ix5Var.P;
                    ix5Var.P = i;
                    gl.B3(i, view, null);
                    jx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (ix5Var.O) {
                    ix5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (ix5Var.O) {
                    ix5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (ix5Var.O) {
                    ix5Var.v();
                    break;
                }
                break;
        }
    }
}
