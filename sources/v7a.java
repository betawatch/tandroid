// default package

import android.app.Activity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v7a extends teb {
    public final /* synthetic */ byte L;
    public final /* synthetic */ ul3 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7a(ul3 ul3Var, Activity activity, po4 po4Var, byte b) {
        super(activity, po4Var, 1, null);
        this.L = b;
        this.M = ul3Var;
    }

    @Override // teb, android.view.View
    public final void setVisibility(int i) {
        byte b = this.L;
        ul3 ul3Var = this.M;
        switch (b) {
            case 0:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (ul3Var.P0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
