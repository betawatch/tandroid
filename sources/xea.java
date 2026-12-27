// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xea extends hmb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ gp3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xea(gp3 gp3Var, Activity activity, it4 it4Var, byte b) {
        super(activity, it4Var, 1, null);
        this.O = b;
        this.P = gp3Var;
    }

    @Override // hmb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        gp3 gp3Var = this.P;
        switch (b) {
            case 0:
                if (gp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (gp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (gp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (gp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
