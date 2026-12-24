// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vp2 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp2 b;

    public /* synthetic */ vp2(zp2 zp2Var, byte b) {
        this.a = b;
        this.b = zp2Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        zp2 zp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(ykc.l(0, zp2Var.h));
                ykc c = ykc.c(1, R.drawable.msg_groups_create, wi6.M0(2131751895, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(ykc.G(2, bm.M(14.0f)));
                ArrayList arrayList2 = zp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(ykc.u(3, wi6.M0(2131751925, null)));
                    ArrayList arrayList3 = zp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = zp2Var.getMessagesController().N0(chat.id);
                        ykc x = ykc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = wi6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = wi6.M0(2131748448, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    break;
                }
                break;
            default:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    pr2.d(0, zp2Var.b, zp2Var);
                    break;
                } else {
                    j41.b0(zp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
