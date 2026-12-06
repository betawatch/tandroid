// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x6c extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ l7c b;

    public x6c(l7c l7cVar, Context context) {
        this.b = l7cVar;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.ChatParticipants chatParticipants;
        l6c l6cVar;
        int i3;
        boolean z;
        i7c i7cVar;
        TLRPC.TL_forumTopic tL_forumTopic;
        l7c l7cVar = this.b;
        l6c l6cVar2 = l7cVar.s;
        ArrayList arrayList = l7cVar.b;
        HashSet hashSet = l7cVar.b0;
        long j = l7cVar.a;
        if (i == -1) {
            if (hashSet.size() <= 0) {
                l7cVar.finishFragment();
                return;
            }
            l7cVar.D0();
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = null;
        int i4 = 0;
        switch (i) {
            case 1:
                l6c l6cVar3 = l7cVar.getMessagesController().j4;
                l6cVar3.getClass();
                TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
                tL_channels_toggleViewForumAsMessages.channel_id = l6cVar3.getMessagesController().h1(j);
                tL_channels_toggleViewForumAsMessages.enabled = true;
                l6cVar3.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new yt9(l6cVar3, (byte) 16));
                l7cVar.J = true;
                gw1 gw1Var = new gw1(ez6.k(j, "chat_id"));
                gw1Var.Ia = true;
                l7cVar.presentFragment(gw1Var);
                break;
            case 2:
                TLRPC.ChatFull N0 = l7cVar.getMessagesController().N0(j);
                TLRPC.ChatFull chatFull = l7cVar.K;
                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                    N0.participants = chatParticipants;
                }
                if (N0 != null) {
                    qm6 qm6Var = new qm6();
                    if (N0.participants != null) {
                        while (i4 < N0.participants.participants.size()) {
                            qm6Var.k(N0.participants.participants.get(i4).user_id, null);
                            i4++;
                        }
                    }
                    long j2 = N0.id;
                    i2 = ((e) l7cVar).currentAccount;
                    v6c v6cVar = new v6c(this, this.a, i2, qm6Var, N0.id, l7cVar, j2);
                    v6cVar.b2 = new m12((Object) this, j2, (byte) 13);
                    v6cVar.show();
                    break;
                }
                break;
            case 3:
                r5c f0 = r5c.f0(j, 0L);
                l7cVar.presentFragment(f0);
                ul.f3(new m5c(f0, (byte) 1), 200L);
                break;
            case 4:
            case 5:
                if (hashSet.size() > 0) {
                    l7cVar.D0 = true;
                    l7cVar.O0 = true;
                    l6c l6cVar4 = l7cVar.s;
                    long j3 = l7cVar.a;
                    int intValue = ((Integer) hashSet.iterator().next()).intValue();
                    if (i == 4) {
                        l6cVar = l6cVar4;
                        i3 = intValue;
                        z = true;
                    } else {
                        l6cVar = l6cVar4;
                        i3 = intValue;
                        z = false;
                    }
                    l6cVar.t(j3, i3, z, l7cVar);
                }
                l7cVar.D0();
                break;
            case 6:
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    l7cVar.getNotificationsController().G(-j, ((Integer) it.next()).intValue(), l7cVar.C0);
                }
                l7cVar.D0();
                break;
            case 7:
                l7cVar.E0(hashSet, new wub(this, (byte) 10));
                break;
            case 8:
                ArrayList arrayList2 = new ArrayList(hashSet);
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    TLRPC.TL_forumTopic f = l6cVar2.f(j, ((Integer) arrayList2.get(i5)).intValue());
                    if (f != null) {
                        l7cVar.getMessagesController().w3(-j, f.id);
                        qh7 messagesController = l7cVar.getMessagesController();
                        long j4 = -j;
                        int i6 = f.top_message;
                        TLRPC.Message message = f.topMessage;
                        messagesController.r3(j4, i6, 0, message != null ? message.date : 0, false, f.id, 0, true, 0);
                        l7cVar.getMessagesStorage().g2(f.top_message, 0, l7cVar.a, f.id);
                    }
                }
                l7cVar.D0();
                break;
            case 9:
            case 10:
                l7cVar.O0 = true;
                ArrayList arrayList3 = new ArrayList(hashSet);
                for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                    l6cVar2.z(((Integer) arrayList3.get(i7)).intValue(), j, i == 9);
                }
                l7cVar.D0();
                break;
            case 11:
                TLRPC.Chat M0 = l7cVar.getMessagesController().M0(Long.valueOf(j));
                xj.r(l7cVar, false, M0, null, false, true, false, false, new b7a(this, M0, (byte) 14));
                break;
            case 12:
            case 13:
                int i8 = 0;
                while (true) {
                    if (i8 < l7cVar.O.getChildCount()) {
                        View childAt = l7cVar.O.getChildAt(i8);
                        if ((childAt instanceof i7c) && (tL_forumTopic = (i7cVar = (i7c) childAt).N) != null && tL_forumTopic.id == 1) {
                            tL_forumTopic2 = tL_forumTopic;
                        } else {
                            i8++;
                        }
                    } else {
                        i7cVar = null;
                    }
                }
                if (tL_forumTopic2 == null) {
                    while (true) {
                        if (i4 < arrayList.size()) {
                            if (arrayList.get(i4) == null || ((e7c) arrayList.get(i4)).c == null || ((e7c) arrayList.get(i4)).c.id != 1) {
                                i4++;
                            } else {
                                tL_forumTopic2 = ((e7c) arrayList.get(i4)).c;
                            }
                        }
                    }
                }
                if (tL_forumTopic2 != null) {
                    if (l7cVar.y <= 0) {
                        l7cVar.F = true;
                        l7cVar.E = (byte) 2;
                    }
                    l7cVar.getMessagesController().j4.A(1, j, tL_forumTopic2.hidden);
                    if (i7cVar != null) {
                        l7cVar.d1 = i7cVar;
                    }
                    y6c y6cVar = l7cVar.O;
                    boolean z2 = !tL_forumTopic2.hidden;
                    int i9 = j7c.p3;
                    y6cVar.I1(z2, i7cVar);
                    l7cVar.Z0(true, true);
                    if (i7cVar != null) {
                        i7cVar.setTopicIcon(i7cVar.c5);
                    }
                }
                l7cVar.D0();
                break;
            case 14:
                if (se2.N(l7cVar.getMessagesController().M0(Long.valueOf(j)))) {
                    op0 op0Var = new op0(-j);
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = l7cVar.Y;
                    op0Var.U = tL_premium_boostsStatus;
                    if (tL_premium_boostsStatus != null) {
                        op0Var.getMessagesController().G0().b(op0Var.S, op0Var.U, new fp0(op0Var, (byte) 0));
                    }
                    l7cVar.presentFragment(op0Var);
                    break;
                } else {
                    l7cVar.getNotificationCenter().k(yt7.q3, Long.valueOf(-j));
                    break;
                }
            case 15:
                oi9.A0(-j, l7cVar);
                break;
        }
    }
}
