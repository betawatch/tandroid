// default package

import android.app.Activity;
import android.content.Context;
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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        voc vocVar;
        boolean z;
        bxb O0;
        k2d b2;
        byte b = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.c;
                h16 h16Var = (h16) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                l4a l4aVar = (l4a) this.h;
                h16Var.J0 = true;
                Activity parentActivity = yv1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                fp1 fp1Var = new fp1((Object) yv1Var, (Object) arrayList, j, (Object) l4aVar, (byte) 0);
                pn1 pn1Var = new pn1(l4aVar, b3);
                Pattern pattern = qk.a;
                qk.H(parentActivity, j, j2, 0, true, fp1Var, pn1Var, new nk(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$6((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                sj7 sj7Var = (sj7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                al4 al4Var = (al4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof s9d) {
                        s9d s9dVar = (s9d) tLObject;
                        eVar.getMessagesController().h4(s9dVar.chats, false);
                        eVar.getMessagesController().o4(s9dVar.users, false);
                        new wj4(eVar, sj7Var, s9dVar.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || sj7Var.d()) {
                        mob.w(null, 2131743294, v41.b0(eVar), null);
                    } else {
                        new wj4(eVar, sj7Var, null).show();
                    }
                    if (al4Var != null) {
                        nm.i3(al4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                ov7 ov7Var = (ov7) this.c;
                h16 h16Var2 = (h16) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                l4a l4aVar2 = (l4a) this.h;
                h16Var2.J0 = true;
                Context context = ov7Var.a.getContext();
                long j5 = tL_messageEntityFormattedDate2.date;
                fp1 fp1Var2 = new fp1((Object) ov7Var, (Object) arrayList2, j4, (Object) l4aVar2, (byte) 5);
                pn1 pn1Var2 = new pn1(l4aVar2, b3);
                Pattern pattern2 = qk.a;
                qk.H(context, j4, j5, 0, true, fp1Var2, pn1Var2, new nk(null), null);
                break;
            case 4:
                v4b v4bVar = (v4b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                w9c w9cVar = (w9c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof aid)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!mk7.w1(v4bVar.a).n5()) {
                            v4bVar.e2.setLoading(false);
                            h7b.d0(v4bVar.getContext(), v4bVar.K0);
                            break;
                        } else {
                            h7b v = h7b.v(v4bVar.a, false);
                            h1b h1bVar = new h1b(v4bVar, j6, (byte) 4);
                            v.e = false;
                            v.n(h1bVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        v4bVar.i().g0(tL_error2, false);
                        break;
                    }
                } else {
                    aid aidVar = (aid) tLObject2;
                    mk7.w1(v4bVar.a).o4(aidVar.updates.users, false);
                    mk7.w1(v4bVar.a).h4(aidVar.updates.chats, false);
                    h7b.v(v4bVar.a, false).Q(false);
                    h7b.v(v4bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (vocVar = v4bVar.C2) != null) {
                        vocVar.flags &= -65537;
                        vocVar.prepaid_upgrade_hash = null;
                    }
                    v4bVar.o2 = true;
                    v4bVar.w3 = null;
                    v4bVar.Z0(w9cVar, aidVar.updates, new c1b(v4bVar, str, (byte) 7));
                    Utilities.d.b(new m2b(v4bVar, aidVar, b));
                    break;
                }
                break;
            case 5:
                h7b h7bVar = (h7b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                nbf nbfVar = (nbf) this.h;
                zArr[0] = true;
                h7bVar.e(j7, tLObject3, tL_textWithEntities, nbfVar);
                break;
            case 6:
                lgb lgbVar = (lgb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                jgb jgbVar = (jgb) this.f;
                mk7 mk7Var = (mk7) this.h;
                if (tLObject4 != null) {
                    nkd nkdVar = (nkd) tLObject4;
                    mk7.w1(lgbVar.a).o4(nkdVar.users, false);
                    mk7.w1(lgbVar.a).h4(nkdVar.chats, false);
                    flc flcVar = nkdVar.stories;
                    if (!flcVar.stories.isEmpty()) {
                        mk7.w1(lgbVar.a).S1().c0(j8, flcVar);
                        mgb.n(flcVar, new hb9((Object) lgbVar, (Object) view, j8, (Object) jgbVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = mk7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            cn7.c0(lgbVar.a).s1(Collections.singletonList(b2), null, false, true);
                            mk7Var.n4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = mk7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            cn7.c0(lgbVar.a).s1(null, Collections.singletonList(O0), false, true);
                            mk7Var.f4(O0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            mk7.w1(lgbVar.a).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    cn7.c0(lgbVar.a).s1(Collections.singletonList(b2), null, false, true);
                    mk7Var.n4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    cn7.c0(lgbVar.a).s1(null, Collections.singletonList(O0), false, true);
                    mk7Var.f4(O0, false);
                }
                if (!z) {
                }
                break;
            default:
                wwe wweVar = (wwe) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                ued uedVar = (ued) this.e;
                sp6 sp6Var = (sp6) this.f;
                p50 p50Var = (p50) this.h;
                ued uedVar2 = (ued) tLObject5;
                wweVar.getMessagesController().o4(uedVar2.users, false);
                wweVar.getMessagesController().h4(uedVar2.chats, false);
                wweVar.v(j9, uedVar.topics, sp6Var, false, 2, -1);
                wweVar.getMessagesStorage().I1(wweVar.getConnectionsManager().getCurrentTime(), -j9, (List) wweVar.a.f(j9), true);
                wweVar.getMessagesStorage().p1(uedVar.messages, false, true, false, 0, false, 0, 0L);
                if (p50Var != null) {
                    p50Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
