// default package

import android.app.Activity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class w1a extends a8b {
    public final /* synthetic */ byte L;
    public final /* synthetic */ fk3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w1a(fk3 fk3Var, Activity activity, rm4 rm4Var, byte b) {
        super(activity, rm4Var, 1, null);
        this.L = b;
        this.M = fk3Var;
    }

    @Override // a8b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        fk3 fk3Var = this.M;
        switch (b) {
            case 0:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (fk3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
