// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y6a extends scb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ im3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y6a(im3 im3Var, Activity activity, lp4 lp4Var, byte b) {
        super(activity, lp4Var, 1, null);
        this.O = b;
        this.P = im3Var;
    }

    @Override // scb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        im3 im3Var = this.P;
        switch (b) {
            case 0:
                if (im3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (im3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (im3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (im3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
