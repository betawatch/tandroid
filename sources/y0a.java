// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y0a extends r5b {
    public final /* synthetic */ byte O;
    public final /* synthetic */ sk3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y0a(sk3 sk3Var, Activity activity, zm4 zm4Var, byte b) {
        super(activity, zm4Var, 1, null);
        this.O = b;
        this.P = sk3Var;
    }

    @Override // r5b, android.view.View
    public final void setVisibility(int i) {
        byte b = this.O;
        sk3 sk3Var = this.P;
        switch (b) {
            case 0:
                if (sk3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 1:
                if (sk3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            case 2:
                if (sk3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
            default:
                if (sk3Var.S0.getTag() == null) {
                    super.setVisibility(i);
                    break;
                } else {
                    super.setVisibility(8);
                    break;
                }
        }
    }
}
