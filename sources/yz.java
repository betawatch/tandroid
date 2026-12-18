// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k00 b;

    public /* synthetic */ yz(k00 k00Var, byte b) {
        this.a = b;
        this.b = k00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k00 k00Var = this.b;
        switch (b) {
            case 0:
                k00Var.dismiss();
                break;
            case 1:
                int value = k00Var.W1.getValue();
                int e = (int) k00Var.f2.e();
                if (value >= e) {
                    k00Var.W0(value);
                    break;
                } else {
                    cm.C3(k00Var.U1);
                    y40.w(on6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new d51(k00Var.c, k00Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                k00Var.W1.setValueAnimated((int) k00Var.f2.e());
                break;
        }
    }
}
