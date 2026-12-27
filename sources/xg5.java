// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh5 b;

    public /* synthetic */ xg5(hh5 hh5Var, byte b) {
        this.a = b;
        this.b = hh5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hh5 hh5Var = this.b;
        switch (b) {
            case 0:
                if (!hh5Var.a() && !hh5Var.d) {
                    hh5Var.d = false;
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        hh5Var.b.c();
                    }
                    if (!hh5Var.e) {
                        hh5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!hh5Var.a() && !hh5Var.d) {
                    hh5Var.d = false;
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        hh5Var.b.c();
                    }
                    if (!hh5Var.e) {
                        hh5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
