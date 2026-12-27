// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zv4 extends on9 {
    public final /* synthetic */ gw4 c;

    public zv4(gw4 gw4Var) {
        this.c = gw4Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        if (qo9Var.f != 2) {
            return false;
        }
        int b = qo9Var.b();
        gw4 gw4Var = this.c;
        return b >= gw4Var.l2 && qo9Var.b() <= gw4Var.m2;
    }

    @Override // un9
    public final int b() {
        return this.c.i2;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        gw4 gw4Var = this.c;
        if (i == gw4Var.j2 || i == gw4Var.n2 || i == gw4Var.r2) {
            return 1;
        }
        return (i == gw4Var.k2 || i == gw4Var.o2) ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        ArrayList arrayList;
        TLRPC.Peer peer;
        long j;
        TLRPC.Chat chat;
        String str;
        String str2;
        TLRPC.Chat chat2;
        CheckBoxBase checkBoxBase;
        float f;
        String M0;
        TLRPC.Chat chat3;
        gw4 gw4Var = this.c;
        ArrayList arrayList2 = gw4Var.a2;
        e eVar = gw4Var.q1;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                dw4 dw4Var = (dw4) view;
                if (i == gw4Var.o2) {
                    dw4Var.b(oo6.M0(2131750580, null), false);
                    dw4Var.a("", null);
                    return;
                } else {
                    gw4Var.s2 = dw4Var;
                    gw4Var.Z0();
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == 0) {
                    gw4Var.h2 = (fw4) view;
                    gw4Var.Y0(false);
                    return;
                }
                return;
            }
            ond ondVar = (ond) view;
            ondVar.setForeground(fqd.Y0(gw4Var.getContext(), R.drawable.greydivider, fqd.V6));
            if (i == gw4Var.r2 || i == gw4Var.j2 || arrayList2 == null || arrayList2.isEmpty()) {
                ondVar.setFixedSize(12);
                ondVar.setText("");
                return;
            }
            ondVar.setFixedSize(0);
            if (gw4Var.V1) {
                ondVar.setText(oo6.M0(2131750572, null));
                return;
            } else {
                ondVar.setText(oo6.M0(2131750573, null));
                return;
            }
        }
        bp5 bp5Var = (bp5) view;
        int i3 = gw4Var.l2;
        if (i < i3 || i > gw4Var.m2) {
            int i4 = gw4Var.p2;
            if (i >= i4 && i <= gw4Var.q2 && (arrayList = gw4Var.d2) != null) {
                peer = (TLRPC.Peer) arrayList.get(i - i4);
            }
            peer = null;
        } else {
            if (arrayList2 != null) {
                peer = (TLRPC.Peer) arrayList2.get(i - i3);
            }
            peer = null;
        }
        if (peer != null) {
            if (!(peer instanceof TLRPC.TL_peerUser)) {
                if (peer instanceof TLRPC.TL_peerChat) {
                    j = -peer.chat_id;
                    chat3 = eVar.getMessagesController().O0(Long.valueOf(peer.chat_id));
                } else if (peer instanceof TLRPC.TL_peerChannel) {
                    j = -peer.channel_id;
                    chat3 = eVar.getMessagesController().O0(Long.valueOf(peer.channel_id));
                }
                str = null;
                chat = chat3;
                str2 = str;
                chat2 = chat;
                if (chat2 instanceof TLRPC.Chat) {
                }
                bp5Var.setTag(Long.valueOf(j));
                checkBoxBase = bp5Var.getCheckBox().getCheckBoxBase();
                if (gw4Var.b2.contains(Long.valueOf(j))) {
                }
                if (checkBoxBase.h != f) {
                }
                bp5Var.c(gw4Var.c2.contains(Long.valueOf(j)), false);
                bp5Var.d(chat2, str, str2);
            }
            j = peer.user_id;
            TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(peer.user_id));
            str = nee.r(b2);
            if (b2 == null || !b2.bot) {
                str2 = oo6.M0(2131750662, null);
                chat2 = b2;
            } else {
                str2 = oo6.M0(2131750694, null);
                chat2 = b2;
            }
            if (chat2 instanceof TLRPC.Chat) {
                TLRPC.Chat chat4 = chat2;
                String str3 = chat4.title;
                if (chat4.participants_count != 0) {
                    boolean V = xg2.V(chat4);
                    int i5 = chat4.participants_count;
                    M0 = V ? oo6.H(',', "Subscribers", i5) : oo6.H(',', "Members", i5);
                } else {
                    M0 = xg2.V(chat4) ? oo6.M0(2131752247, null) : oo6.M0(2131748277, null);
                }
                str2 = M0;
                str = str3;
            }
            bp5Var.setTag(Long.valueOf(j));
            checkBoxBase = bp5Var.getCheckBox().getCheckBoxBase();
            f = gw4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
            if (checkBoxBase.h != f) {
                checkBoxBase.h = f;
                checkBoxBase.b();
            }
            bp5Var.c(gw4Var.c2.contains(Long.valueOf(j)), false);
            bp5Var.d(chat2, str, str2);
        }
        j = 0;
        chat = null;
        str = null;
        str2 = str;
        chat2 = chat;
        if (chat2 instanceof TLRPC.Chat) {
        }
        bp5Var.setTag(Long.valueOf(j));
        checkBoxBase = bp5Var.getCheckBox().getCheckBoxBase();
        if (gw4Var.b2.contains(Long.valueOf(j))) {
        }
        if (checkBoxBase.h != f) {
        }
        bp5Var.c(gw4Var.c2.contains(Long.valueOf(j)), false);
        bp5Var.d(chat2, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, dw4] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, bp5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, ond] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        fw4 fw4Var;
        fw4 fw4Var2;
        gw4 gw4Var = this.c;
        if (i == 0) {
            fw4Var = new fw4(gw4Var, gw4Var.getContext(), (gw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) || gw4Var.U1 != null, gw4Var.Z1, gw4Var.X1, gw4Var.Y1);
            gw4Var.h2 = fw4Var;
        } else {
            fw4Var = null;
            if (i == 1) {
                ?? ondVar = new ond(gw4Var.getContext());
                hrd.h(fqd.U6, null, ondVar);
                fw4Var2 = ondVar;
            } else if (i == 2) {
                ?? bp5Var = new bp5(gw4Var.getContext(), 1, 0, false);
                hrd.h(fqd.X5, null, bp5Var);
                fw4Var2 = bp5Var;
            } else if (i == 3) {
                ?? dw4Var = new dw4(gw4Var.getContext());
                hrd.h(fqd.X5, null, dw4Var);
                fw4Var2 = dw4Var;
            }
            fw4Var = fw4Var2;
        }
        return new zm9(fw4Var);
    }
}
