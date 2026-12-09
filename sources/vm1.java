// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ vm1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                ss1 ss1Var = kw1Var.m2;
                if (ss1Var != null) {
                    ss1Var.c(false);
                    break;
                }
                break;
            case 1:
                kw1Var.D9();
                break;
            case 2:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 3:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 4:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 5:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 6:
                kw1Var.y6(false, true, 0.0f);
                break;
            case 7:
                kw1Var.Ec = null;
                break;
            default:
                kw1Var.y6(false, true, 0.0f);
                break;
        }
    }
}
