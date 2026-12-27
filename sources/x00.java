// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i10 b;

    public /* synthetic */ x00(i10 i10Var, byte b) {
        this.a = b;
        this.b = i10Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i10 i10Var = this.b;
        switch (b) {
            case 0:
                i10Var.dismiss();
                break;
            case 1:
                int value = i10Var.W1.getValue();
                int e = (int) i10Var.f2.e();
                if (value >= e) {
                    i10Var.X0(value);
                    break;
                } else {
                    an.E3(i10Var.U1);
                    w50.w(qo6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new x51(i10Var.c, i10Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                i10Var.W1.setValueAnimated((int) i10Var.f2.e());
                break;
        }
    }
}
