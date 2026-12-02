// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ xw5(hx5 hx5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = hx5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
            case 1:
                hx5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -hx5Var.P;
                    hx5Var.P = i;
                    gl.B3(i, view, null);
                    jx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
        }
    }
}
