// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x5a extends xcb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ vl3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x5a(vl3 vl3Var, Activity activity, ro4 ro4Var, byte b) {
        super(activity, ro4Var, 1, null);
        this.L = b;
        this.M = vl3Var;
    }

    @Override // xcb, android.view.View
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
