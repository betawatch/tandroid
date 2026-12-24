// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb6 b;

    public /* synthetic */ za6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new n86(qb6Var, tLObject, (byte) 3));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.g3(qb6Var.y2);
                    break;
                }
                break;
            default:
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(tL_messages_inactiveChats.chats.size(), tL_messages_inactiveChats.dates.size());
                    int i = 0;
                    while (true) {
                        qb6 qb6Var2 = this.b;
                        if (i >= min) {
                            bm.g3(new cb6((Object) qb6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(qb6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? wi6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? wi6.G(currentTime / 30, "Months", new Object[0]) : wi6.G(currentTime / 365, "Years", new Object[0]);
                            if (bf2.n0(chat)) {
                                arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (bf2.T(chat)) {
                                arrayList.add(wi6.a0("InactiveChannelSignature", null, 2131748884, G));
                            } else {
                                arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
