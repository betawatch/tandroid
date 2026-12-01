// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x66 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o76 b;

    public /* synthetic */ x66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new tj5(o76Var, tLObject, (byte) 28));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(o76Var.y2);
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
                        o76 o76Var2 = this.b;
                        if (i >= min) {
                            gl.d3(new a76((Object) o76Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(o76Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? ue6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ue6.G(currentTime / 30, "Months", new Object[0]) : ue6.G(currentTime / 365, "Years", new Object[0]);
                            if (ae2.n0(chat)) {
                                arrayList.add(ue6.a0("InactiveChatSignature", null, 2131748957, ue6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ae2.T(chat)) {
                                arrayList.add(ue6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(ue6.a0("InactiveChatSignature", null, 2131748957, ue6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
