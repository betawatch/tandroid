// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd5 b;

    public /* synthetic */ vc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                if (!fd5Var.a() && !fd5Var.d) {
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.c();
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!fd5Var.a() && !fd5Var.d) {
                    fd5Var.d = false;
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.c();
                    }
                    if (!fd5Var.e) {
                        fd5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
