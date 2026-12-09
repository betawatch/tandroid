// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yh2(zh2 zh2Var, String str, byte b) {
        this.a = b;
        this.b = zh2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        np1 np1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                zh2 zh2Var = this.b;
                zh2Var.getClass();
                bm.f3(new yh2(zh2Var, this.c, b));
                break;
            default:
                zh2 zh2Var2 = this.b;
                zh2Var2.n = null;
                ai2 ai2Var = zh2Var2.E;
                TLRPC.Chat chat = ai2Var.n;
                int i = ai2Var.e1;
                ArrayList arrayList = (we2.T(chat) || ai2Var.r == null) ? null : new ArrayList(ai2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(ai2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    zh2Var2.s = false;
                    np1Var = null;
                } else {
                    np1Var = new np1(zh2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                zh2Var2.h.h(str, i != 0, false, true, false, false, we2.T(ai2Var.n) ? ai2Var.N : 0L, false, ai2Var.O, 1, 0L, np1Var);
                break;
        }
    }
}
