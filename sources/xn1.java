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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xn1(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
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
        dmc dmcVar;
        boolean z;
        tub O0;
        qzc b2;
        byte b = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.c;
                g16 g16Var = (g16) this.d;
                long j = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                q2a q2aVar = (q2a) this.h;
                g16Var.J0 = true;
                Activity parentActivity = yv1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date;
                ip1 ip1Var = new ip1((Object) yv1Var, (Object) arrayList, j, (Object) q2aVar, (byte) 0);
                on1 on1Var = new on1(q2aVar, b3);
                Pattern pattern = qk.a;
                qk.H(parentActivity, j, j2, 0, true, ip1Var, on1Var, new nk(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$6((RequestDelegate) this.d, (TLObject) this.e, (TLRPC.TL_error) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                ni7 ni7Var = (ni7) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                zk4 zk4Var = (zk4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof z6d) {
                        z6d z6dVar = (z6d) tLObject;
                        eVar.getMessagesController().j4(z6dVar.chats, false);
                        eVar.getMessagesController().q4(z6dVar.users, false);
                        new vj4(eVar, ni7Var, z6dVar.invites).show();
                    } else if (tL_error == null || !"FILTER_ID_INVALID".equals(tL_error.text) || ni7Var.d()) {
                        emb.w(null, 2131743328, u41.b0(eVar), null);
                    } else {
                        new vj4(eVar, ni7Var, null).show();
                    }
                    if (zk4Var != null) {
                        nm.i3(zk4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                gu7 gu7Var = (gu7) this.c;
                g16 g16Var2 = (g16) this.d;
                long j4 = this.b;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate2 = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                q2a q2aVar2 = (q2a) this.h;
                g16Var2.J0 = true;
                Activity parentActivity2 = gu7Var.a.getParentActivity();
                long j5 = tL_messageEntityFormattedDate2.date;
                ip1 ip1Var2 = new ip1((Object) gu7Var, (Object) arrayList2, j4, (Object) q2aVar2, (byte) 5);
                on1 on1Var2 = new on1(q2aVar2, b3);
                Pattern pattern2 = qk.a;
                qk.H(parentActivity2, j4, j5, 0, true, ip1Var2, on1Var2, new nk(null), null);
                break;
            case 4:
                c3b c3bVar = (c3b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                f7c f7cVar = (f7c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof gfd)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!gj7.w1(c3bVar.a).p5()) {
                            c3bVar.e2.setLoading(false);
                            o5b.d0(c3bVar.getContext(), c3bVar.K0);
                            break;
                        } else {
                            o5b v = o5b.v(c3bVar.a, false);
                            nza nzaVar = new nza(c3bVar, j6, (byte) 4);
                            v.e = false;
                            v.n(nzaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        c3bVar.i().g0(tL_error2, false);
                        break;
                    }
                } else {
                    gfd gfdVar = (gfd) tLObject2;
                    gj7.w1(c3bVar.a).q4(gfdVar.updates.users, false);
                    gj7.w1(c3bVar.a).j4(gfdVar.updates.chats, false);
                    o5b.v(c3bVar.a, false).Q(false);
                    o5b.v(c3bVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (dmcVar = c3bVar.C2) != null) {
                        dmcVar.flags &= -65537;
                        dmcVar.prepaid_upgrade_hash = null;
                    }
                    c3bVar.o2 = true;
                    c3bVar.w3 = null;
                    c3bVar.Z0(f7cVar, gfdVar.updates, new iza(c3bVar, str, (byte) 7));
                    Utilities.d.b(new s0b(c3bVar, gfdVar, b));
                    break;
                }
                break;
            case 5:
                o5b o5bVar = (o5b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                w7f w7fVar = (w7f) this.h;
                zArr[0] = true;
                o5bVar.e(j7, tLObject3, tL_textWithEntities, w7fVar);
                break;
            case 6:
                seb sebVar = (seb) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                qeb qebVar = (qeb) this.f;
                gj7 gj7Var = (gj7) this.h;
                if (tLObject4 != null) {
                    thd thdVar = (thd) tLObject4;
                    gj7.w1(sebVar.a).q4(thdVar.users, false);
                    gj7.w1(sebVar.a).j4(thdVar.chats, false);
                    nic nicVar = thdVar.stories;
                    if (!nicVar.stories.isEmpty()) {
                        gj7.w1(sebVar.a).S1().c0(j8, nicVar);
                        teb.n(nicVar, new o99((Object) sebVar, (Object) view, j8, (Object) qebVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = gj7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            xl7.b0(sebVar.a).r1(Collections.singletonList(b2), null, false, true);
                            gj7Var.p4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = gj7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            xl7.b0(sebVar.a).r1(null, Collections.singletonList(O0), false, true);
                            gj7Var.h4(O0, false);
                        }
                        if (!z) {
                            view.invalidate();
                            gj7.w1(sebVar.a).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    xl7.b0(sebVar.a).r1(Collections.singletonList(b2), null, false, true);
                    gj7Var.p4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    xl7.b0(sebVar.a).r1(null, Collections.singletonList(O0), false, true);
                    gj7Var.h4(O0, false);
                }
                if (!z) {
                }
                break;
            default:
                tte tteVar = (tte) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                acd acdVar = (acd) this.e;
                xo6 xo6Var = (xo6) this.f;
                p50 p50Var = (p50) this.h;
                acd acdVar2 = (acd) tLObject5;
                tteVar.getMessagesController().q4(acdVar2.users, false);
                tteVar.getMessagesController().j4(acdVar2.chats, false);
                tteVar.v(j9, acdVar.topics, xo6Var, false, 2, -1);
                tteVar.getMessagesStorage().H1(tteVar.getConnectionsManager().getCurrentTime(), -j9, (List) tteVar.a.f(j9), true);
                tteVar.getMessagesStorage().o1(acdVar.messages, false, true, false, 0, false, 0, 0L);
                if (p50Var != null) {
                    p50Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xn1(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
