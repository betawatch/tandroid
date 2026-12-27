// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vr2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as2 b;

    public /* synthetic */ vr2(as2 as2Var, byte b) {
        this.a = b;
        this.b = as2Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        as2 as2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(zae.l(0, as2Var.h));
                zae c = zae.c(1, R.drawable.msg_groups_create, oo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(zae.G(2, an.M(14.0f)));
                ArrayList arrayList2 = as2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(zae.u(3, oo6.M0(2131751892, null)));
                    ArrayList arrayList3 = as2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull P0 = as2Var.getMessagesController().P0(chat.id);
                        zae x = zae.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = P0.linked_peers;
                            M0 = oo6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = oo6.M0(2131748418, null);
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
                    qt2.d(0, as2Var.b, as2Var);
                    break;
                } else {
                    w51.b0(as2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
