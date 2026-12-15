// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa1 b;

    public /* synthetic */ z91(wa1 wa1Var, byte b) {
        this.a = b;
        this.b = wa1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                wa1 wa1Var = this.b;
                ze2 g1 = wa1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = wa1Var.getMessagesController().M0(l);
                wa1Var.M = M0;
                if (g1 == null) {
                    wa1Var.N = l;
                    wa1Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    hvc.l(M0, null, false, null, wa1Var.getParentActivity(), wa1Var, wa1Var.getAccountInstance());
                    break;
                }
            default:
                wa1.l0(this.b);
                break;
        }
    }
}
