// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo2 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap2 b;

    public /* synthetic */ wo2(ap2 ap2Var, byte b) {
        this.a = b;
        this.b = ap2Var;
    }

    @Override // lhc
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
                arrayList2.add(fdc.l(nr7.V1, ap2Var.s));
                if (ae2.y(1, ap2Var.J)) {
                    TLRPC.Chat chat = ap2Var.J;
                    fdc c = fdc.c(nr7.W1, R.drawable.outline_profile_photo, ve6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751808 : 2131751809, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(fdc.F(2, gl.M(14.0f)));
                    arrayList2.add(fdc.u(0, ve6.M0(2131751831, null)));
                    arrayList2.add(fdc.j(7, ap2Var.r));
                    arrayList2.add(fdc.F(1, gl.M(14.0f)));
                }
                if (ae2.w(2, ap2Var.J)) {
                    arrayList2.add(fdc.u(3, ve6.M0(2131751829, null)));
                    fdc z = fdc.z(nr7.f2, ve6.M0(2131751800, null), ve6.M0(2131751799, null));
                    z.M(ap2Var.n);
                    arrayList2.add(z);
                    fdc z2 = fdc.z(nr7.g2, ve6.M0(2131751798, null), ve6.M0(2131751797, null));
                    z2.M(!ap2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(fdc.F(4, gl.M(14.0f)));
                }
                if (ae2.N(ap2Var.J)) {
                    String M0 = ve6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = ap2Var.K;
                    arrayList2.add(fdc.d(nr7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = ve6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = ap2Var.K;
                    arrayList2.add(fdc.d(nr7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = ve6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = ap2Var.K;
                    arrayList2.add(fdc.d(nr7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(fdc.F(5, gl.M(14.0f)));
                fdc c2 = fdc.c(nr7.b2, R.drawable.msg_groups_create, ve6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = ap2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(fdc.x(ap2Var.getMessagesController().b2(bh3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
