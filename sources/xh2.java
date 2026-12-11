// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xh2(yh2 yh2Var, String str, byte b) {
        this.a = b;
        this.b = yh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lp1 lp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                yh2 yh2Var = this.b;
                yh2Var.getClass();
                am.f3(new xh2(yh2Var, this.c, b));
                break;
            default:
                yh2 yh2Var2 = this.b;
                yh2Var2.n = null;
                zh2 zh2Var = yh2Var2.E;
                TLRPC.Chat chat = zh2Var.n;
                int i = zh2Var.e1;
                ArrayList arrayList = (ve2.T(chat) || zh2Var.r == null) ? null : new ArrayList(zh2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(zh2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    yh2Var2.s = false;
                    lp1Var = null;
                } else {
                    lp1Var = new lp1(yh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                yh2Var2.h.h(str, i != 0, false, true, false, false, ve2.T(zh2Var.n) ? zh2Var.N : 0L, false, zh2Var.O, 1, 0L, lp1Var);
                break;
        }
    }
}
