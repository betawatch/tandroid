// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;

    public /* synthetic */ y81(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                w91 w91Var = this.b;
                yd2 g1 = w91Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = w91Var.getMessagesController().M0(l);
                w91Var.M = M0;
                if (g1 == null) {
                    w91Var.N = l;
                    w91Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    dqc.l(M0, null, false, null, w91Var.getParentActivity(), w91Var, w91Var.getAccountInstance());
                    break;
                }
            default:
                w91.j0(this.b);
                break;
        }
    }
}
