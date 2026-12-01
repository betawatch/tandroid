// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ yl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ur1 ur1Var = ov1Var.m2;
                if (ur1Var != null) {
                    ur1Var.c(false);
                    break;
                }
                break;
            case 1:
                ov1Var.D9();
                break;
            case 2:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 3:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 4:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 5:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 6:
                ov1Var.y6(false, true, 0.0f);
                break;
            case 7:
                ov1Var.zc = null;
                break;
            default:
                ov1Var.y6(false, true, 0.0f);
                break;
        }
    }
}
