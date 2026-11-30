// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z89 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e99 b;

    public /* synthetic */ z89(e99 e99Var, byte b) {
        this.a = b;
        this.b = e99Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        e99 e99Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = e99Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = ig3.n(messagePeerVote.peer);
                    TLObject b2 = ef7.s1(e99Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    ly lyVar = new ly(e99Var, n, (byte) 5);
                    int i3 = b99.b;
                    acc K = acc.K(b99.class);
                    K.H = b2;
                    K.C = n;
                    K.A = i2;
                    K.E = lyVar;
                    arrayList.add(K);
                }
                if (!e99Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = d99.b;
                        arrayList.add(acc.K(d99.class));
                        break;
                    } else {
                        int i5 = c99.b;
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = e99Var.a;
                e99Var.i = false;
                if (tL_messages_votesList == null) {
                    e99Var.g = null;
                    e99Var.h = true;
                    break;
                } else {
                    ef7.s1(i6).j4(tL_messages_votesList.users, false);
                    ef7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    e99Var.g = str;
                    e99Var.h = str == null;
                    e99Var.j.addAll(tL_messages_votesList.votes);
                    e99Var.e.run();
                    break;
                }
        }
    }
}
