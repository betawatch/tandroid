// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wr2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs2 b;

    public /* synthetic */ wr2(bs2 bs2Var, byte b) {
        this.a = b;
        this.b = bs2Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        bs2 bs2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(lce.l(0, bs2Var.h));
                lce c = lce.c(1, R.drawable.msg_groups_create, qo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(lce.G(2, an.M(14.0f)));
                ArrayList arrayList2 = bs2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(lce.u(3, qo6.M0(2131751892, null)));
                    ArrayList arrayList3 = bs2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull P0 = bs2Var.getMessagesController().P0(chat.id);
                        lce x = lce.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = P0.linked_peers;
                            M0 = qo6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = qo6.M0(2131748418, null);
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
                    rt2.d(0, bs2Var.b, bs2Var);
                    break;
                } else {
                    x51.b0(bs2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
