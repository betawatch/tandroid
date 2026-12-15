// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                    zuc.l(M0, null, false, null, wa1Var.getParentActivity(), wa1Var, wa1Var.getAccountInstance());
                    break;
                }
            default:
                wa1.l0(this.b);
                break;
        }
    }
}
