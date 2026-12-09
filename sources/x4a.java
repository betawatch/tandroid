// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x4a extends kbb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ il3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x4a(il3 il3Var, Activity activity, bo4 bo4Var, byte b) {
        super(activity, bo4Var, 1, null);
        this.L = b;
        this.M = il3Var;
    }

    @Override // kbb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        il3 il3Var = this.M;
        switch (b) {
            case 0:
                if (il3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (il3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (il3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (il3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
