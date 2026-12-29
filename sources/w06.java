// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class w06 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h16 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ w06(h16 h16Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = h16Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (h16Var.Q) {
                    h16Var.v();
                    break;
                }
                break;
            case 1:
                h16Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -h16Var.R;
                    h16Var.R = i;
                    nm.F3(i, view, null);
                    oy0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (h16Var.Q) {
                    h16Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (h16Var.Q) {
                    h16Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (h16Var.Q) {
                    h16Var.v();
                    break;
                }
                break;
        }
    }
}
