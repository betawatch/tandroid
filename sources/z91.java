// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                    lvc.l(M0, null, false, null, wa1Var.getParentActivity(), wa1Var, wa1Var.getAccountInstance());
                    break;
                }
            default:
                wa1.l0(this.b);
                break;
        }
    }
}
