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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ vn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                gw1 gw1Var = (gw1) this.c;
                s06 s06Var = (s06) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                j3a j3aVar = (j3a) this.h;
                s06Var.G0 = true;
                Activity parentActivity = gw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                fp1 fp1Var = new fp1((Object) gw1Var, (Object) arrayList, j, (Object) j3aVar, (byte) 0);
                ln1 ln1Var = new ln1(j3aVar, b2);
                Pattern pattern = dk.a;
                dk.H(parentActivity, j, j2, 0, true, fp1Var, ln1Var, new ak(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                qi7 qi7Var = (qi7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                vy3 vy3Var = (vy3) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new zi4(eVar, qi7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || qi7Var.d()) {
                        j4c.x(null, 2131743437, m41.b0(eVar), null);
                    } else {
                        new zi4(eVar, qi7Var, null).show();
                    }
                    if (vy3Var != null) {
                        bm.g3(vy3Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                bu7 bu7Var = (bu7) this.c;
                s06 s06Var2 = (s06) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                j3a j3aVar2 = (j3a) this.h;
                s06Var2.G0 = true;
                Activity parentActivity2 = bu7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                fp1 fp1Var2 = new fp1((Object) bu7Var, (Object) arrayList2, j4, (Object) j3aVar2, (byte) 5);
                ln1 ln1Var2 = new ln1(j3aVar2, b2);
                Pattern pattern2 = dk.a;
                dk.H(parentActivity2, j4, j5, 0, true, fp1Var2, ln1Var2, new ak(null), null);
                break;
            case 4:
                s4b s4bVar = (s4b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!lj7.s1(s4bVar.a).j5()) {
                            s4bVar.b2.setLoading(false);
                            d7b.d0(s4bVar.getContext(), s4bVar.H0);
                            break;
                        } else {
                            d7b v = d7b.v(s4bVar.a, false);
                            c1b c1bVar = new c1b(s4bVar, j6, (byte) 6);
                            v.e = false;
                            v.n(c1bVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        s4bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    lj7.s1(s4bVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    lj7.s1(s4bVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    d7b.v(s4bVar.a, false).Q(false);
                    d7b.v(s4bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = s4bVar.z2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    s4bVar.l2 = true;
                    s4bVar.q3 = null;
                    s4bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new k1b(s4bVar, str, (byte) 4));
                    Utilities.d.b(new g2b(s4bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                d7b d7bVar = (d7b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                qmc qmcVar = (qmc) this.h;
                zArr[0] = true;
                d7bVar.e(j7, tLObject3, tL_textWithEntities, qmcVar);
                break;
            case 6:
                qgb qgbVar = (qgb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                ogb ogbVar = (ogb) this.f;
                lj7 lj7Var = (lj7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    lj7.s1(qgbVar.a).k4(tL_stories_peerStories.users, false);
                    lj7.s1(qgbVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        lj7.s1(qgbVar.a).O1().c0(j8, peerStories);
                        rgb.n(peerStories, new ba9((Object) qgbVar, (Object) view, j8, (Object) ogbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = lj7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            zl7.a0(qgbVar.a).q1(Collections.singletonList(X1), null, false, true);
                            lj7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = lj7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            zl7.a0(qgbVar.a).q1(null, Collections.singletonList(M0), false, true);
                            lj7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            lj7.s1(qgbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    zl7.a0(qgbVar.a).q1(Collections.singletonList(X1), null, false, true);
                    lj7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    zl7.a0(qgbVar.a).q1(null, Collections.singletonList(M0), false, true);
                    lj7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                z8c z8cVar = (z8c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                to6 to6Var = (to6) this.f;
                w40 w40Var = (w40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                z8cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                z8cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                z8cVar.u(j9, tL_messages_forumTopics.topics, to6Var, false, 2, -1);
                z8cVar.getMessagesStorage().G1(z8cVar.getConnectionsManager().getCurrentTime(), -j9, (List) z8cVar.a.f(j9), true);
                z8cVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (w40Var != null) {
                    w40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
