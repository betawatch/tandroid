// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                te2 g1 = ta1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ta1Var.getMessagesController().M0(l);
                ta1Var.M = M0;
                if (g1 == null) {
                    ta1Var.N = l;
                    ta1Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    gtc.l(M0, null, false, null, ta1Var.getParentActivity(), ta1Var, ta1Var.getAccountInstance());
                    break;
                }
            default:
                ta1.l0(this.b);
                break;
        }
    }
}
