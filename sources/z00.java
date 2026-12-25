// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k10 b;

    public /* synthetic */ z00(k10 k10Var, byte b) {
        this.a = b;
        this.b = k10Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k10 k10Var = this.b;
        switch (b) {
            case 0:
                k10Var.dismiss();
                break;
            case 1:
                int value = k10Var.W1.getValue();
                int e = (int) k10Var.f2.e();
                if (value >= e) {
                    k10Var.X0(value);
                    break;
                } else {
                    cn.D3(k10Var.U1);
                    y50.w(uo6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new b61(k10Var.c, k10Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                k10Var.W1.setValueAnimated((int) k10Var.f2.e());
                break;
        }
    }
}
