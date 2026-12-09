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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ zn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
                kw1 kw1Var = (kw1) this.c;
                wz5 wz5Var = (wz5) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                j2a j2aVar = (j2a) this.h;
                wz5Var.G0 = true;
                Activity parentActivity = kw1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                kp1 kp1Var = new kp1((Object) kw1Var, (Object) arrayList, j, (Object) j2aVar, (byte) 0);
                pn1 pn1Var = new pn1(j2aVar, b2);
                Pattern pattern = dk.a;
                dk.H(parentActivity, j, j2, 0, true, kp1Var, pn1Var, new ak(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$7((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                di7 di7Var = (di7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ok4 ok4Var = (ok4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                        TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                        eVar.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                        eVar.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                        new mi4(eVar, di7Var, tL_chatlists_exportedInvites.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || di7Var.d()) {
                        kwb.x(null, 2131743467, m41.b0(eVar), null);
                    } else {
                        new mi4(eVar, di7Var, null).show();
                    }
                    if (ok4Var != null) {
                        bm.g3(ok4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                nt7 nt7Var = (nt7) this.c;
                wz5 wz5Var2 = (wz5) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                j2a j2aVar2 = (j2a) this.h;
                wz5Var2.G0 = true;
                Activity parentActivity2 = nt7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                kp1 kp1Var2 = new kp1((Object) nt7Var, (Object) arrayList2, j4, (Object) j2aVar2, (byte) 5);
                pn1 pn1Var2 = new pn1(j2aVar2, b2);
                Pattern pattern2 = dk.a;
                dk.H(parentActivity2, j4, j5, 0, true, kp1Var2, pn1Var2, new ak(null), null);
                break;
            case 4:
                h3b h3bVar = (h3b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!xi7.s1(h3bVar.a).j5()) {
                            h3bVar.b2.setLoading(false);
                            s5b.d0(h3bVar.getContext(), h3bVar.H0);
                            break;
                        } else {
                            s5b v = s5b.v(h3bVar.a, false);
                            vza vzaVar = new vza(h3bVar, j6, (byte) 7);
                            v.e = false;
                            v.n(vzaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        h3bVar.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    xi7.s1(h3bVar.a).k4(tL_payments_paymentResult.updates.users, false);
                    xi7.s1(h3bVar.a).d4(tL_payments_paymentResult.updates.chats, false);
                    s5b.v(h3bVar.a, false).Q(false);
                    s5b.v(h3bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (savedStarGift = h3bVar.w2) != null) {
                        savedStarGift.flags &= -65537;
                        savedStarGift.prepaid_upgrade_hash = null;
                    }
                    h3bVar.i2 = true;
                    h3bVar.n3 = null;
                    h3bVar.X0(inputSavedStarGift, tL_payments_paymentResult.updates, new c0b(h3bVar, str, (byte) 4));
                    Utilities.d.b(new b1b(h3bVar, tL_payments_paymentResult, b));
                    break;
                }
                break;
            case 5:
                s5b s5bVar = (s5b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                zkc zkcVar = (zkc) this.h;
                zArr[0] = true;
                s5bVar.e(j7, tLObject3, tL_textWithEntities, zkcVar);
                break;
            case 6:
                gfb gfbVar = (gfb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                efb efbVar = (efb) this.f;
                xi7 xi7Var = (xi7) this.h;
                if (tLObject4 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject4;
                    xi7.s1(gfbVar.a).k4(tL_stories_peerStories.users, false);
                    xi7.s1(gfbVar.a).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    if (!peerStories.stories.isEmpty()) {
                        xi7.s1(gfbVar.a).O1().c0(j8, peerStories);
                        hfb.n(peerStories, new g99((Object) gfbVar, (Object) view, j8, (Object) efbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (X1 = xi7Var.X1(Long.valueOf(j8))) != null) {
                            X1.stories_unavailable = true;
                            ml7.a0(gfbVar.a).o1(Collections.singletonList(X1), null, false, true);
                            xi7Var.j4(X1, false, false);
                        }
                        if (j8 < 0 && (M0 = xi7Var.M0(Long.valueOf(-j8))) != null) {
                            M0.stories_unavailable = true;
                            ml7.a0(gfbVar.a).o1(null, Collections.singletonList(M0), false, true);
                            xi7Var.b4(M0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            xi7.s1(gfbVar.a).O1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    X1.stories_unavailable = true;
                    ml7.a0(gfbVar.a).o1(Collections.singletonList(X1), null, false, true);
                    xi7Var.j4(X1, false, false);
                }
                if (j8 < 0) {
                    M0.stories_unavailable = true;
                    ml7.a0(gfbVar.a).o1(null, Collections.singletonList(M0), false, true);
                    xi7Var.b4(M0, false);
                }
                if (!z) {
                }
                break;
            default:
                f7c f7cVar = (f7c) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) this.e;
                wn6 wn6Var = (wn6) this.f;
                v40 v40Var = (v40) this.h;
                TLRPC.TL_messages_forumTopics tL_messages_forumTopics2 = (TLRPC.TL_messages_forumTopics) tLObject5;
                f7cVar.getMessagesController().k4(tL_messages_forumTopics2.users, false);
                f7cVar.getMessagesController().d4(tL_messages_forumTopics2.chats, false);
                f7cVar.u(j9, tL_messages_forumTopics.topics, wn6Var, false, 2, -1);
                f7cVar.getMessagesStorage().E1(f7cVar.getConnectionsManager().getCurrentTime(), -j9, (List) f7cVar.a.f(j9), true);
                f7cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
                if (v40Var != null) {
                    v40Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
