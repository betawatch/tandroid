// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xhc extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ lic b;

    public xhc(lic licVar, Context context) {
        this.b = licVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        khc khcVar;
        int i3;
        boolean z;
        iic iicVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        lic licVar = this.b;
        khc khcVar2 = licVar.s;
        ArrayList arrayList = licVar.b;
        HashSet hashSet = licVar.e0;
        long j = licVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                licVar.finishFragment();
                return;
            }
            licVar.L0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                khc khcVar3 = licVar.getMessagesController().m4;
                khcVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = khcVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                khcVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new u2a(khcVar3, (byte) 16));
                licVar.M = true;
                zw1 zw1Var = new zw1(ny6.i(j, "chat_id"));
                zw1Var.Pa = true;
                licVar.presentFragment(zw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = licVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = licVar.N;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    cu6 cu6Var = new cu6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            cu6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) licVar).currentAccount;
                    vhc vhcVar = new vhc(this, this.a, i2, cu6Var, N0.id, licVar, j2);
                    vhcVar.e2 = new o22((Object) this, j2, (byte) 15);
                    vhcVar.show();
                    break;
                }
                break;
            case 3:
                qgc m0 = qgc.m0(j, 0L);
                licVar.presentFragment(m0);
                cm.g3(new lgc(m0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    licVar.G0 = true;
                    licVar.R0 = true;
                    khc khcVar4 = licVar.s;
                    long j3 = licVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        khcVar = khcVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        khcVar = khcVar4;
                        i3 = intValue;
                        z = false;
                    }
                    khcVar.t(j3, i3, z, licVar);
                }
                licVar.L0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    licVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), licVar.F0);
                }
                licVar.L0();
                break;
            case 7:
                licVar.M0(hashSet, new stb(this, (byte) 23));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = khcVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        licVar.getMessagesController().w3(-j, f.id);
                        ep7 messagesController = licVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        licVar.getMessagesStorage().j2(f.top_message, 0, licVar.a, f.id);
                    }
                }
                licVar.L0();
                break;
            case 9:
            case 10:
                licVar.R0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    khcVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                licVar.L0();
                break;
            case 11:
                TLRPC.Chat M0 = licVar.getMessagesController().M0(Long.valueOf(j));
                ek.r(licVar, false, M0, null, false, true, false, false, new g8a(this, M0, (byte) 18));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < licVar.R.getChildCount()) {
                        View childAt = licVar.R.getChildAt(i8);
                        if ((childAt instanceof iic) && (tL_forumTopic = (iicVar = (iic) childAt).Q) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        iicVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((eic) arrayList.get(i4)).c == null || ((eic) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((eic) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (licVar.y <= 0) {
                        licVar.I = true;
                        licVar.H = (byte) 2;
                    }
                    licVar.getMessagesController().m4.A(1, j, tL_forumTopic2.hidden);
                    if (iicVar != null) {
                        licVar.g1 = iicVar;
                    }
                    yhc yhcVar = licVar.R;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = jic.s3;
                    yhcVar.I1(z2, iicVar);
                    licVar.h1(true, true);
                    if (iicVar != null) {
                        iicVar.setTopicIcon(iicVar.f5);
                    }
                }
                licVar.L0();
                break;
            case 14:
                if (dg2.N(licVar.getMessagesController().M0(Long.valueOf(j)))) {
                    kq0 kq0Var = new kq0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = licVar.b0;
                    kq0Var.X = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        kq0Var.getMessagesController().G0().b(kq0Var.V, kq0Var.X, new bq0(kq0Var, (byte) 0));
                    }
                    licVar.presentFragment(kq0Var);
                    break;
                } else {
                    licVar.getNotificationCenter().k(v18.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                or9.A0(-j, licVar);
                break;
        }
    }
}
