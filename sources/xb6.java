// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc6 b;

    public /* synthetic */ xb6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                m8 m8Var = fc6Var.s;
                if (m8Var != null) {
                    m8Var.d(true);
                }
                fc6Var.r.c();
                break;
            case 1:
                fc6Var.g();
                break;
            case 2:
                m8 m8Var2 = fc6Var.s;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                fc6Var.d();
                break;
            default:
                fc6Var.r.i();
                break;
        }
    }
}
