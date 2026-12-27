// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl9 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;

    public /* synthetic */ zl9(em9 em9Var, byte b) {
        this.a = b;
        this.b = em9Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = em9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = cm3.n(messagePeerVote.peer);
                    TLObject f2 = wp7.w1(em9Var.a).f2(n);
                    int i2 = messagePeerVote.date;
                    a10 a10Var = new a10(em9Var, n, (byte) 5);
                    int i3 = bm9.b;
                    zae M = zae.M(bm9.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = a10Var;
                    arrayList.add(M);
                }
                if (!em9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = dm9.b;
                        arrayList.add(zae.M(dm9.class));
                        break;
                    } else {
                        int i5 = cm9.b;
                        arrayList.add(zae.M(cm9.class));
                        arrayList.add(zae.M(cm9.class));
                        arrayList.add(zae.M(cm9.class));
                        arrayList.add(zae.M(cm9.class));
                        arrayList.add(zae.M(cm9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = em9Var.a;
                em9Var.i = false;
                if (tL_messages_votesList == null) {
                    em9Var.g = null;
                    em9Var.h = true;
                    break;
                } else {
                    wp7.w1(i6).q4(tL_messages_votesList.users, false);
                    wp7.w1(i6).j4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    em9Var.g = str;
                    em9Var.h = str == null;
                    em9Var.j.addAll(tL_messages_votesList.votes);
                    em9Var.e.run();
                    break;
                }
        }
    }
}
