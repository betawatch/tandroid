// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta1 b;

    public /* synthetic */ w91(ta1 ta1Var, byte b) {
        this.a = b;
        this.b = ta1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ta1 ta1Var = this.b;
                ze2 g1 = ta1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ta1Var.getMessagesController().M0(l);
                ta1Var.M = M0;
                if (g1 == null) {
                    ta1Var.N = l;
                    ta1Var.getMessagesController().g3(0, l.longValue(), true);
                    break;
                } else {
                    syc.l(M0, null, false, null, ta1Var.getParentActivity(), ta1Var, ta1Var.getAccountInstance());
                    break;
                }
            default:
                ta1.k0(this.b);
                break;
        }
    }
}
