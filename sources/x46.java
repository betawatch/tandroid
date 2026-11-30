// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x46 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o56 b;

    public /* synthetic */ x46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new sh5(o56Var, tLObject, (byte) 28));
                break;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(o56Var.C2);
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
                        o56 o56Var2 = this.b;
                        if (i >= min) {
                            gl.d3(new a56((Object) o56Var2, (Object) arrayList, min, (Object) tL_messages_inactiveChats, (byte) 0));
                            break;
                        } else {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(o56Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            String G = currentTime < 30 ? sc6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? sc6.G(currentTime / 30, "Months", new Object[0]) : sc6.G(currentTime / 365, "Years", new Object[0]);
                            if (fd2.n0(chat)) {
                                arrayList.add(sc6.a0("InactiveChatSignature", null, 2131748957, sc6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (fd2.T(chat)) {
                                arrayList.add(sc6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(sc6.a0("InactiveChatSignature", null, 2131748957, sc6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
