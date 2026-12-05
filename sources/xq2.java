// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class xq2 {
    public static SpannableStringBuilder a(e97 e97Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = e97Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = uh3.n(message.peer_id) == uh3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return pl.U2(ag6.M0(z2 ? 2131751825 : z ? 2131751819 : 2131751813, null));
            }
            return pl.U2(ag6.a0(null, null, z2 ? 2131751827 : z ? 2131751821 : 2131751815, str));
        }
        if (e97Var.O3()) {
            if (z4) {
                return pl.U2(ag6.M0(z2 ? 2131751823 : z ? 2131751817 : 2131751811, null));
            }
            return pl.U2(ag6.a0(null, null, z2 ? 2131751824 : z ? 2131751818 : 2131751812, str));
        }
        if (z4) {
            return pl.U2(ag6.a0(null, null, z2 ? 2131751826 : z ? 2131751820 : 2131751814, str2));
        }
        return pl.U2(ag6.a0(null, null, z2 ? 2131751828 : z ? 2131751822 : 2131751816, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat M0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull N0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            if (X1 == null) {
                return 0;
            }
            j2 = X1.linked_community_id;
            user = X1;
            M0 = null;
        } else {
            M0 = kh7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = kh7.s1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (uh3.n(communityPeer2.peer) == j) {
                    return c(M0, user != null ? kh7.s1(i).S0(user.id) : null, user, communityPeer2);
                }
            }
        }
        return 0;
    }

    public static int c(TLRPC.Chat chat, TLRPC.Dialog dialog, TLRPC.User user, TL_communities.CommunityPeer communityPeer) {
        if (user != null) {
            if (dialog == null) {
                return 2;
            }
        } else {
            if (chat == null) {
                return 0;
            }
            if (!ne2.j0(chat)) {
                if (ne2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!q1e.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
            }
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(int i, long j, e eVar) {
        zo5 zo5Var;
        bw1 bw1Var;
        int i2;
        List list = null;
        if (pl.Q1()) {
            zo5Var = null;
            bw1Var = null;
        } else {
            zo5Var = eVar.getParentLayout();
            if (zo5Var != null) {
                List fragmentStack = zo5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        bw1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof bw1) {
                        bw1Var = (bw1) eVar2;
                        if (bw1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = ne2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof rl3)) {
                        eVar.finishFragment();
                    }
                    f(c41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) zo5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                pl.f3(new zp1(i, bw1Var, U), 250L);
                return;
            }
            bw1Var = null;
        }
        i2 = -1;
        boolean U2 = ne2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(qd[] qdVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (qdVarArr[0] != null) {
            return;
        }
        kh7 s1 = kh7.s1(i);
        f fVar = new f((Object) qdVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new qc((byte) 0), new gg2(s1, fVar, (byte) 28));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        qd qdVar = new qd(3, null, eVar.getContext());
        qdVarArr[0] = qdVar;
        qdVar.q(500L);
        qdVarArr[0].setOnCancelListener(new pq2(i, sendRequestTyped, qdVarArr, b));
    }

    public static void f(c41 c41Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        if (i == 2) {
            i2 = R.raw.timer_toast;
            i3 = 24;
        } else {
            i2 = R.raw.contact_check;
            i3 = 36;
        }
        if (i == 0) {
            M0 = ag6.M0(2131751900, null);
        } else if (i == 1) {
            M0 = ag6.M0(z ? 2131751899 : 2131751898, null);
        } else {
            M0 = ag6.M0(2131751897, null);
        }
        c41Var.G(i2, i3, M0).j();
    }
}
