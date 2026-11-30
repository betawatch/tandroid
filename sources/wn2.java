// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wn2 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao2 b;

    public /* synthetic */ wn2(ao2 ao2Var, byte b) {
        this.a = b;
        this.b = ao2Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        ao2 ao2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(acc.l(0, ao2Var.h));
                acc c = acc.c(1, R.drawable.msg_groups_create, xd6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(acc.E(2, hl.M(14.0f)));
                ArrayList arrayList2 = ao2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(acc.t(3, xd6.M0(2131751926, null)));
                    ArrayList arrayList3 = ao2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = ao2Var.getMessagesController().N0(chat.id);
                        acc w = acc.w(chat);
                        long j = chat.id;
                        w.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = xd6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = xd6.M0(2131748525, null);
                        }
                        w.n = M0;
                        arrayList.add(w);
                    }
                    break;
                }
                break;
            default:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    qp2.d(0, ao2Var.b, ao2Var);
                    break;
                } else {
                    e31.b0(ao2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
