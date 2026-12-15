// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w5a extends wcb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ vl3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w5a(vl3 vl3Var, Activity activity, qo4 qo4Var, byte b) {
        super(activity, qo4Var, 1, null);
        this.L = b;
        this.M = vl3Var;
    }

    @Override // wcb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        vl3 vl3Var = this.M;
        switch (b) {
            case 0:
                if (vl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (vl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (vl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (vl3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
