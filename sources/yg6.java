// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph6 b;

    public /* synthetic */ yg6(ph6 ph6Var, byte b) {
        this.a = b;
        this.b = ph6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ph6 ph6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new mc6(ph6Var, tLObject, (byte) 11));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(ph6Var.B2);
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
                        ph6 ph6Var2 = this.b;
                        if (i >= min) {
                            cn.g3(new bh6((Object) ph6Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(ph6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? uo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? uo6.G(currentTime / 30, "Months", new Object[0]) : uo6.G(currentTime / 365, "Years", new Object[0]);
                            if (fh2.n0(chat)) {
                                arrayList.add(uo6.a0("InactiveChatSignature", null, 2131748853, uo6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (fh2.T(chat)) {
                                arrayList.add(uo6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(uo6.a0("InactiveChatSignature", null, 2131748853, uo6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
