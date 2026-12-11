// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ wn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0111  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TL_stars.SavedStarGift savedStarGift;
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User X1;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                hw1 hw1Var = (hw1) this.c;
                uz5 uz5Var = (uz5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                a2a a2aVar = (a2a) this.h;
                uz5Var.G0 = true;
                Activity parentActivity = hw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                hp1 hp1Var = new hp1((Object) hw1Var, (Object) arrayList, j, (Object) a2aVar, (byte) 0);
                mn1 mn1Var = new mn1(a2aVar, b2);
                Pattern pattern = ck.a;
                ck.H(parentActivity, j, j2, 0, true, hp1Var, mn1Var, new zj(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                qh7 qh7Var = (qh7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                fy3 fy3Var = (fy3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new ki4(eVar, qh7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || qh7Var.d()) {
                        gwb.x(null, 2131743453, m41.b0(eVar), null);
                    } else {
                        new ki4(eVar, qh7Var, null).show();
                    }
                    if (fy3Var != null) {
                        am.g3(fy3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                bt7 bt7Var = (bt7) this.c;
                uz5 uz5Var2 = (uz5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                a2a a2aVar2 = (a2a) this.h;
                uz5Var2.G0 = true;
                Activity parentActivity2 = bt7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                hp1 hp1Var2 = new hp1((Object) bt7Var, (Object) arrayList2, j4, (Object) a2aVar2, (byte) 5);
                mn1 mn1Var2 = new mn1(a2aVar2, b2);
                Pattern pattern2 = ck.a;
                ck.H(parentActivity2, j4, j5, 0, true, hp1Var2, mn1Var2, new zj(null), null);
                break;
            case 4:
                d3b d3bVar = (d3b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!li7.s1(d3bVar.a).j5()) {
                            d3bVar.b2.setLoading(false);
                            o5b.d0(d3bVar.getContext(), d3bVar.H0);
                            break;
                        } else {
                            o5b v = o5b.v(d3bVar.a, false);
                            pza pzaVar = new pza(d3bVar, j6, (byte) 6);
                            v.e = false;
                            v.n(pzaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        d3bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    li7.s1(d3bVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    li7.s1(d3bVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    o5b.v(d3bVar.a, false).Q(false);
                    o5b.v(d3bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = d3bVar.z2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    d3bVar.l2 = true;
                    d3bVar.q3 = null;
                    d3bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new xza(d3bVar, str, (byte) 4));
                    Utilities.d.b(new u0b(d3bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                o5b o5bVar = (o5b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                qkc qkcVar = (qkc) this.h;
                zArr[0] = true;
                o5bVar.e(j7, tLObject3, tL_textWithEntities, qkcVar);
                break;
            case 6:
                bfb bfbVar = (bfb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                zeb zebVar = (zeb) this.f;
                li7 li7Var = (li7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    li7.s1(bfbVar.a).k4(tL_stories_peerStories.users, false);
                    li7.s1(bfbVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        li7.s1(bfbVar.a).O1().c0(j8, peerStories);
                        cfb.n(peerStories, new x89((Object) bfbVar, (Object) view, j8, (Object) zebVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = li7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            zk7.a0(bfbVar.a).o1(Collections.singletonList(X1), null, false, true);
                            li7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = li7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            zk7.a0(bfbVar.a).o1(null, Collections.singletonList(M0), false, true);
                            li7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            li7.s1(bfbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    zk7.a0(bfbVar.a).o1(Collections.singletonList(X1), null, false, true);
                    li7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    zk7.a0(bfbVar.a).o1(null, Collections.singletonList(M0), false, true);
                    li7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                z6c z6cVar = (z6c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                vn6 vn6Var = (vn6) this.f;
                v40 v40Var = (v40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                z6cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                z6cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                z6cVar.u(j9, tL_messages_forumTopics.topics, vn6Var, false, 2, -1);
                z6cVar.getMessagesStorage().E1(z6cVar.getConnectionsManager().getCurrentTime(), -j9, (List) z6cVar.a.f(j9), true);
                z6cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (v40Var != null) {
                    v40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
