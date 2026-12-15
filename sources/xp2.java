// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp2 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq2 b;

    public /* synthetic */ xp2(bq2 bq2Var, byte b) {
        this.a = b;
        this.b = bq2Var;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        bq2 bq2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(gic.l(0, bq2Var.h));
                gic c = gic.c(1, R.drawable.msg_groups_create, hi6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(gic.G(2, bm.M(14.0f)));
                ArrayList arrayList2 = bq2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(gic.u(3, hi6.M0(2131751928, null)));
                    ArrayList arrayList3 = bq2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = bq2Var.getMessagesController().N0(chat.id);
                        gic x = gic.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = hi6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = hi6.M0(2131748497, null);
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
                    rr2.d(0, bq2Var.b, bq2Var);
                    break;
                } else {
                    m41.b0(bq2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
