// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo2 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp2 b;

    public /* synthetic */ zo2(dp2 dp2Var, byte b) {
        this.a = b;
        this.b = dp2Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        dp2 dp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d41.b0(dp2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(ebc.l(op7.V1, dp2Var.s));
                if (de2.y(1, dp2Var.J)) {
                    TLRPC.Chat chat = dp2Var.J;
                    ebc c = ebc.c(op7.W1, R.drawable.outline_profile_photo, nd6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751784 : 2131751785, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(ebc.E(2, hm.L(14.0f)));
                    arrayList2.add(ebc.t(0, nd6.M0(2131751807, null)));
                    arrayList2.add(ebc.j(7, dp2Var.r));
                    arrayList2.add(ebc.E(1, hm.L(14.0f)));
                }
                if (de2.w(2, dp2Var.J)) {
                    arrayList2.add(ebc.t(3, nd6.M0(2131751805, null)));
                    ebc y = ebc.y(op7.f2, nd6.M0(2131751776, null), nd6.M0(2131751775, null));
                    y.L(dp2Var.n);
                    arrayList2.add(y);
                    ebc y2 = ebc.y(op7.g2, nd6.M0(2131751774, null), nd6.M0(2131751773, null));
                    y2.L(!dp2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(ebc.E(4, hm.L(14.0f)));
                }
                if (de2.N(dp2Var.J)) {
                    String M0 = nd6.M0(2131751898, null);
                    TLRPC.ChatFull chatFull = dp2Var.K;
                    arrayList2.add(ebc.d(op7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = nd6.M0(2131751828, null);
                    TLRPC.ChatFull chatFull2 = dp2Var.K;
                    arrayList2.add(ebc.d(op7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = nd6.M0(2131751814, null);
                    TLRPC.ChatFull chatFull3 = dp2Var.K;
                    arrayList2.add(ebc.d(op7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(ebc.E(5, hm.L(14.0f)));
                ebc c2 = ebc.c(op7.b2, R.drawable.msg_groups_create, nd6.M0(2131751851, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = dp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(ebc.w(dp2Var.getMessagesController().c2(fh3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
