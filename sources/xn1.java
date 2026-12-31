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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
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
        etc etcVar;
        boolean z;
        iqb O0;
        s8d b2;
        byte b = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                wu1 wu1Var = (wu1) this.c;
                wx5 wx5Var = (wx5) this.d;
                long j = this.b;
                sec secVar = (sec) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                ny9 ny9Var = (ny9) this.h;
                wx5Var.J0 = true;
                Activity parentActivity = wu1Var.getParentActivity();
                long j2 = secVar.date;
                bo1 bo1Var = new bo1((Object) wu1Var, (Object) arrayList, j, (Object) ny9Var, (byte) 0);
                wm1 wm1Var = new wm1(ny9Var, b3);
                Pattern pattern = sk.a;
                sk.H(parentActivity, j, j2, 0, true, bo1Var, wm1Var, new pk(null), null);
                break;
            case 1:
                ((ConnectionsManager) this.c).lambda$sendRequestInternal$6((RequestDelegate) this.d, (TLObject) this.e, (jxb) this.f, (RequestDelegateTimestamp) this.h, this.b);
                break;
            case 2:
                e eVar = (e) this.c;
                TLObject tLObject = (TLObject) this.d;
                mf7 mf7Var = (mf7) this.e;
                jxb jxbVar = (jxb) this.f;
                lj4 lj4Var = (lj4) this.h;
                long j3 = this.b;
                if (eVar.getContext() != null) {
                    if (tLObject instanceof vhd) {
                        vhd vhdVar = (vhd) tLObject;
                        eVar.getMessagesController().h4(vhdVar.chats, false);
                        eVar.getMessagesController().o4(vhdVar.users, false);
                        new ph4(eVar, mf7Var, vhdVar.invites).show();
                    } else if (jxbVar == null || !"FILTER_ID_INVALID".equals(jxbVar.text) || mf7Var.d()) {
                        loa.v(null, 2131743292, j41.b0(eVar), null);
                    } else {
                        new ph4(eVar, mf7Var, null).show();
                    }
                    if (lj4Var != null) {
                        pm.i3(lj4Var, Math.max(0L, 200 - (System.currentTimeMillis() - j3)));
                        break;
                    }
                }
                break;
            case 3:
                sca scaVar = (sca) this.c;
                wx5 wx5Var2 = (wx5) this.d;
                long j4 = this.b;
                sec secVar2 = (sec) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                ny9 ny9Var2 = (ny9) this.h;
                wx5Var2.J0 = true;
                Context context = ((e) scaVar.b).getContext();
                long j5 = secVar2.date;
                bo1 bo1Var2 = new bo1((Object) scaVar, (Object) arrayList2, j4, (Object) ny9Var2, (byte) 5);
                wm1 wm1Var2 = new wm1(ny9Var2, b3);
                Pattern pattern2 = sk.a;
                sk.H(context, j4, j5, 0, true, bo1Var2, wm1Var2, new pk(null), null);
                break;
            case 4:
                zxa zxaVar = (zxa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str = (String) this.e;
                y5c y5cVar = (y5c) this.f;
                jxb jxbVar2 = (jxb) this.h;
                long j6 = this.b;
                if (!(tLObject2 instanceof pqd)) {
                    if (jxbVar2 != null && "BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                        if (!gg7.w1(zxaVar.a).n5()) {
                            zxaVar.e2.setLoading(false);
                            l0b.d0(zxaVar.getContext(), zxaVar.K0);
                            break;
                        } else {
                            l0b v = l0b.v(zxaVar.a, false);
                            kua kuaVar = new kua(zxaVar, j6, (byte) 6);
                            v.e = false;
                            v.n(kuaVar, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        zxaVar.j().f0(jxbVar2, false);
                        break;
                    }
                } else {
                    pqd pqdVar = (pqd) tLObject2;
                    gg7.w1(zxaVar.a).o4(pqdVar.updates.users, false);
                    gg7.w1(zxaVar.a).h4(pqdVar.updates.chats, false);
                    l0b.v(zxaVar.a, false).Q(false);
                    l0b.v(zxaVar.a, false).L();
                    if (!TextUtils.isEmpty(str) && (etcVar = zxaVar.C2) != null) {
                        etcVar.flags &= -65537;
                        etcVar.prepaid_upgrade_hash = null;
                    }
                    zxaVar.o2 = true;
                    zxaVar.w3 = null;
                    zxaVar.Z0(y5cVar, pqdVar.updates, new tua(zxaVar, str, (byte) 7));
                    Utilities.d.b(new xva(zxaVar, pqdVar, b));
                    break;
                }
                break;
            case 5:
                l0b l0bVar = (l0b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                long j7 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                rjf rjfVar = (rjf) this.h;
                zArr[0] = true;
                l0bVar.e(j7, tLObject3, tL_textWithEntities, rjfVar);
                break;
            case 6:
                pe peVar = (pe) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                long j8 = this.b;
                View view = (View) this.e;
                f9b f9bVar = (f9b) this.f;
                gg7 gg7Var = (gg7) this.h;
                if (tLObject4 != null) {
                    htd htdVar = (htd) tLObject4;
                    gg7.w1(peVar.b).o4(htdVar.users, false);
                    gg7.w1(peVar.b).h4(htdVar.chats, false);
                    qnc qncVar = htdVar.stories;
                    if (!qncVar.stories.isEmpty()) {
                        gg7.w1(peVar.b).S1().c0(j8, qncVar);
                        h9b.n(qncVar, new a69((Object) peVar, (Object) view, j8, (Object) f9bVar, (byte) 13));
                        z = false;
                        if (j8 > 0 && (b2 = gg7Var.b2(Long.valueOf(j8))) != null) {
                            b2.stories_unavailable = true;
                            wi7.c0(peVar.b).s1(Collections.singletonList(b2), null, false, true);
                            gg7Var.n4(b2, false, false);
                        }
                        if (j8 < 0 && (O0 = gg7Var.O0(Long.valueOf(-j8))) != null) {
                            O0.stories_unavailable = true;
                            wi7.c0(peVar.b).s1(null, Collections.singletonList(O0), false, true);
                            gg7Var.f4(false, O0);
                        }
                        if (!z) {
                            view.invalidate();
                            gg7.w1(peVar.b).S1().g0(j8, false);
                            break;
                        }
                    }
                }
                z = true;
                if (j8 > 0) {
                    b2.stories_unavailable = true;
                    wi7.c0(peVar.b).s1(Collections.singletonList(b2), null, false, true);
                    gg7Var.n4(b2, false, false);
                }
                if (j8 < 0) {
                    O0.stories_unavailable = true;
                    wi7.c0(peVar.b).s1(null, Collections.singletonList(O0), false, true);
                    gg7Var.f4(false, O0);
                }
                if (!z) {
                }
                break;
            default:
                r5f r5fVar = (r5f) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                long j9 = this.b;
                bnd bndVar = (bnd) this.e;
                bm6 bm6Var = (bm6) this.f;
                k50 k50Var = (k50) this.h;
                bnd bndVar2 = (bnd) tLObject5;
                r5fVar.getMessagesController().o4(bndVar2.users, false);
                r5fVar.getMessagesController().h4(bndVar2.chats, false);
                r5fVar.v(j9, bndVar.topics, bm6Var, false, 2, -1);
                r5fVar.getMessagesStorage().I1(r5fVar.getConnectionsManager().getCurrentTime(), -j9, (List) r5fVar.a.f(j9), true);
                r5fVar.getMessagesStorage().p1(bndVar.messages, false, true, false, 0, false, 0, 0L);
                if (k50Var != null) {
                    k50Var.run();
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
