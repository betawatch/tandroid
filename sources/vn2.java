// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vn2 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn2 b;

    public /* synthetic */ vn2(zn2 zn2Var, byte b) {
        this.a = b;
        this.b = zn2Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        zn2 zn2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(tac.l(0, zn2Var.h));
                tac c = tac.c(1, R.drawable.msg_groups_create, sc6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(tac.E(2, gl.M(14.0f)));
                ArrayList arrayList2 = zn2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(tac.t(3, sc6.M0(2131751926, null)));
                    ArrayList arrayList3 = zn2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = zn2Var.getMessagesController().N0(chat.id);
                        tac w = tac.w(chat);
                        long j = chat.id;
                        w.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = sc6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = sc6.M0(2131748525, null);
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
                    pp2.d(0, zn2Var.b, zn2Var);
                    break;
                } else {
                    e31.b0(zn2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
