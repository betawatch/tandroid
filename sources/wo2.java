// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo2 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap2 b;

    public /* synthetic */ wo2(ap2 ap2Var, byte b) {
        this.a = b;
        this.b = ap2Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        ap2 ap2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    p31.b0(ap2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(hdc.l(or7.V1, ap2Var.s));
                if (ae2.y(1, ap2Var.J)) {
                    TLRPC.Chat chat = ap2Var.J;
                    hdc c = hdc.c(or7.W1, R.drawable.outline_profile_photo, ue6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751808 : 2131751809, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(hdc.F(2, gl.M(14.0f)));
                    arrayList2.add(hdc.u(0, ue6.M0(2131751831, null)));
                    arrayList2.add(hdc.j(7, ap2Var.r));
                    arrayList2.add(hdc.F(1, gl.M(14.0f)));
                }
                if (ae2.w(2, ap2Var.J)) {
                    arrayList2.add(hdc.u(3, ue6.M0(2131751829, null)));
                    hdc z = hdc.z(or7.f2, ue6.M0(2131751800, null), ue6.M0(2131751799, null));
                    z.M(ap2Var.n);
                    arrayList2.add(z);
                    hdc z2 = hdc.z(or7.g2, ue6.M0(2131751798, null), ue6.M0(2131751797, null));
                    z2.M(!ap2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(hdc.F(4, gl.M(14.0f)));
                }
                if (ae2.N(ap2Var.J)) {
                    String M0 = ue6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = ap2Var.K;
                    arrayList2.add(hdc.d(or7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = ue6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = ap2Var.K;
                    arrayList2.add(hdc.d(or7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = ue6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = ap2Var.K;
                    arrayList2.add(hdc.d(or7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(hdc.F(5, gl.M(14.0f)));
                hdc c2 = hdc.c(or7.b2, R.drawable.msg_groups_create, ue6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = ap2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(hdc.x(ap2Var.getMessagesController().b2(bh3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
