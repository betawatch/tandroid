// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xc5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd5 b;

    public /* synthetic */ xc5(hd5 hd5Var, byte b) {
        this.a = b;
        this.b = hd5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hd5 hd5Var = this.b;
        switch (b) {
            case 0:
                if (!hd5Var.a() && !hd5Var.d) {
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        hd5Var.b.c();
                    }
                    if (!hd5Var.e) {
                        hd5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!hd5Var.a() && !hd5Var.d) {
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        hd5Var.b.c();
                    }
                    if (!hd5Var.e) {
                        hd5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
