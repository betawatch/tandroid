// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yda extends ilb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ fp3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yda(fp3 fp3Var, Activity activity, ht4 ht4Var, byte b) {
        super(activity, ht4Var, 1, null);
        this.O = b;
        this.P = fp3Var;
    }

    @Override // ilb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        fp3 fp3Var = this.P;
        switch (b) {
            case 0:
                if (fp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (fp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (fp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (fp3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
