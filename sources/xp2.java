// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp2 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq2 b;

    public /* synthetic */ xp2(bq2 bq2Var, byte b) {
        this.a = b;
        this.b = bq2Var;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        bq2 bq2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(kic.l(0, bq2Var.h));
                kic c = kic.c(1, R.drawable.msg_groups_create, ki6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(kic.G(2, bm.M(14.0f)));
                ArrayList arrayList2 = bq2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(kic.u(3, ki6.M0(2131751928, null)));
                    ArrayList arrayList3 = bq2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = bq2Var.getMessagesController().N0(chat.id);
                        kic x = kic.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = ki6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = ki6.M0(2131748497, null);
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
