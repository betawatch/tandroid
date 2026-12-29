// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class va6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb6 b;

    public /* synthetic */ va6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new m66(kb6Var, tLObject, (byte) 11));
                break;
            case 1:
                if (mob.d(psb.b, tLObject)) {
                    nm.h3(kb6Var.B2);
                    break;
                }
                break;
            default:
                if (tL_error == null) {
                    dfd dfdVar = (dfd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(dfdVar.chats.size(), dfdVar.dates.size());
                    int i = 0;
                    while (true) {
                        kb6 kb6Var2 = this.b;
                        if (i >= min) {
                            nm.h3(new ya6((Object) kb6Var2, (Object) arrayList, min, (Object) dfdVar, (byte) 0));
                            break;
                        } else {
                            bxb bxbVar = dfdVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(kb6Var2.a).getCurrentTime() - dfdVar.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? fj6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? fj6.G(currentTime / 30, "Months", new Object[0]) : fj6.G(currentTime / 365, "Years", new Object[0]);
                            if (qe2.n0(bxbVar)) {
                                arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                            } else if (qe2.T(bxbVar)) {
                                arrayList.add(fj6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
