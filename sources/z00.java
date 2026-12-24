// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                    y50.w(xo6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new d61(k10Var.c, k10Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                k10Var.W1.setValueAnimated((int) k10Var.f2.e());
                break;
        }
    }
}
