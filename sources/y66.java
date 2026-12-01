// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y66 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;

    public /* synthetic */ y66(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new uj5(p76Var, tLObject, (byte) 28));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(p76Var.y2);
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
                        p76 p76Var2 = this.b;
                        if (i >= min) {
                            gl.d3(new b76((Object) p76Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(p76Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? ve6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ve6.G(currentTime / 30, "Months", new Object[0]) : ve6.G(currentTime / 365, "Years", new Object[0]);
                            if (ae2.n0(chat)) {
                                arrayList.add(ve6.a0("InactiveChatSignature", null, 2131748957, ve6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ae2.T(chat)) {
                                arrayList.add(ve6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(ve6.a0("InactiveChatSignature", null, 2131748957, ve6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
