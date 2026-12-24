// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class zt2 {
    public static SpannableStringBuilder a(fi7 fi7Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = fi7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = km3.n(message.peer_id) == km3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return cn.W2(xo6.M0(z2 ? 2131751791 : z ? 2131751785 : 2131751779, null));
            }
            return cn.W2(xo6.a0(null, null, z2 ? 2131751793 : z ? 2131751787 : 2131751781, str));
        }
        if (fi7Var.Z3()) {
            if (z4) {
                return cn.W2(xo6.M0(z2 ? 2131751789 : z ? 2131751783 : 2131751777, null));
            }
            return cn.W2(xo6.a0(null, null, z2 ? 2131751790 : z ? 2131751784 : 2131751778, str));
        }
        if (z4) {
            return cn.W2(xo6.a0(null, null, z2 ? 2131751792 : z ? 2131751786 : 2131751780, str2));
        }
        return cn.W2(xo6.a0(null, null, z2 ? 2131751794 : z ? 2131751788 : 2131751782, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat N0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull O0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            if (a2 == null) {
                return 0;
            }
            j2 = a2.linked_community_id;
            user = a2;
            N0 = null;
        } else {
            N0 = pq7.v1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                return 0;
            }
            j2 = N0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (O0 = pq7.v1(i).O0(j2)) != null && (arrayList = O0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (km3.n(communityPeer2.peer) == j) {
                    return c(N0, user != null ? pq7.v1(i).T0(user.id) : null, user, communityPeer2);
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
            if (!hh2.j0(chat)) {
                if (hh2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!the.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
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
        hx5 hx5Var;
        yx1 yx1Var;
        int i2;
        List list = null;
        if (cn.S1()) {
            hx5Var = null;
            yx1Var = null;
        } else {
            hx5Var = eVar.getParentLayout();
            if (hx5Var != null) {
                List fragmentStack = hx5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        yx1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof yx1) {
                        yx1Var = (yx1) eVar2;
                        if (yx1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = hh2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof gq3)) {
                        eVar.finishFragment();
                    }
                    f(d61.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) hx5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                cn.h3(new as1(i, yx1Var, U), 250L);
                return;
            }
            yx1Var = null;
        }
        i2 = -1;
        boolean U2 = hh2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(ef[] efVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (efVarArr[0] != null) {
            return;
        }
        pq7 v1 = pq7.v1(i);
        e eVar2 = new e((Object) efVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
        tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = v1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new oc((byte) 0), new ej2(v1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ef efVar = new ef(3, null, eVar.getContext());
        efVarArr[0] = efVar;
        efVar.r(500L);
        efVarArr[0].setOnCancelListener(new rt2(i, sendRequestTyped, efVarArr, b));
    }

    public static void f(d61 d61Var, int i, boolean z) {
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
            M0 = xo6.M0(2131751866, null);
        } else if (i == 1) {
            M0 = xo6.M0(z ? 2131751865 : 2131751864, null);
        } else {
            M0 = xo6.M0(2131751863, null);
        }
        d61Var.G(i2, i3, M0).j();
    }
}
