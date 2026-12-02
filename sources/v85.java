// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f95 b;

    public /* synthetic */ v85(f95 f95Var, byte b) {
        this.a = b;
        this.b = f95Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f95 f95Var = this.b;
        switch (b) {
            case 0:
                if (!f95Var.a() && !f95Var.d) {
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        f95Var.b.c();
                    }
                    if (!f95Var.e) {
                        f95Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!f95Var.a() && !f95Var.d) {
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        f95Var.b.c();
                    }
                    if (!f95Var.e) {
                        f95Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
