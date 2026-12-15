// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z5a extends zcb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ vl3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z5a(vl3 vl3Var, Activity activity, ro4 ro4Var, byte b) {
        super(activity, ro4Var, 1, null);
        this.L = b;
        this.M = vl3Var;
    }

    @Override // zcb, android.view.View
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
