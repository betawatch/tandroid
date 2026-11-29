// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f75 b;

    public /* synthetic */ v65(f75 f75Var, byte b) {
        this.a = b;
        this.b = f75Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f75 f75Var = this.b;
        switch (b) {
            case 0:
                if (!f75Var.a() && !f75Var.d) {
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.c();
                    }
                    if (!f75Var.e) {
                        f75Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!f75Var.a() && !f75Var.d) {
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.c();
                    }
                    if (!f75Var.e) {
                        f75Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
