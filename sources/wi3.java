// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ wi3(xi3 xi3Var, View view, byte b) {
        this.a = b;
        this.b = xi3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof fh3) {
                    xi3Var.S0.I0.i((fh3) view, false);
                    if (z) {
                        pm.i3(new ud((byte) 27), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof fh3) {
                    xi3Var.S0.I0.i((fh3) view, false);
                    if (z) {
                        pm.i3(new ud((byte) 27), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
