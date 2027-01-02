// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$-CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xw4 extends ih0 {
    public static volatile xw4[] h = new xw4[4];
    public final u38 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final l99 f;

    public xw4(int i) {
        super(i);
        this.a = new u38((byte) 9);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new l99(0, false);
    }

    public static xw4 c(int i) {
        xw4 xw4Var;
        xw4 xw4Var2 = h[i];
        if (xw4Var2 != null) {
            return xw4Var2;
        }
        synchronized (xw4.class) {
            xw4Var = h[i];
            if (xw4Var == null) {
                xw4[] xw4VarArr = h;
                xw4 xw4Var3 = new xw4(i);
                xw4VarArr[i] = xw4Var3;
                xw4Var = xw4Var3;
            }
        }
        return xw4Var;
    }

    public final void a(cwc cwcVar, bxc bxcVar, fxc fxcVar) {
        uw4 d = d(cwcVar.id);
        tw4 tw4Var = d.b;
        if (tw4Var == null) {
            tw4 tw4Var2 = new tw4(this.currentAccount, cwcVar, bxcVar, fxcVar);
            d.b = tw4Var2;
            tw4Var2.h = d.c;
        } else {
            tw4Var.d = cwcVar;
            tw4Var.a(bxcVar);
            tw4 tw4Var3 = d.b;
            tw4Var3.e = fxcVar;
            tw4Var3.h();
        }
        o();
        g(cwcVar.id);
    }

    public final tw4 b(long j) {
        uw4 uw4Var = (uw4) this.b.get(j);
        if (uw4Var != null) {
            return uw4Var.b;
        }
        return null;
    }

    public final uw4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        uw4 uw4Var = (uw4) longSparseArray.get(j);
        if (uw4Var != null) {
            return uw4Var;
        }
        uw4 uw4Var2 = new uw4(j);
        longSparseArray.put(j, uw4Var2);
        return uw4Var2;
    }

    public final void e(long j, xjf xjfVar) {
        tw4 tw4Var;
        uw4 uw4Var = (uw4) this.b.get(j);
        if (uw4Var == null || (tw4Var = uw4Var.b) == null) {
            xjfVar.a(null);
            return;
        }
        ArrayList arrayList = uw4Var.g;
        if (arrayList != null && tw4Var.e.acquired_count == arrayList.size()) {
            xjfVar.a(uw4Var.g);
            return;
        }
        eie eieVar = new eie();
        eieVar.gift_id = j;
        getConnectionsManager().sendRequestTyped(eieVar, new mc((byte) 0), new p((Object) this, (Object) xjfVar, (Object) uw4Var, (byte) 9));
    }

    public final void f(long j, erd erdVar) {
        a(erdVar.gift, erdVar.state, erdVar.user_state);
        uw4 uw4Var = (uw4) this.b.get(j);
        if (uw4Var == null || !uw4Var.e) {
            return;
        }
        ge2 ge2Var = new ge2((Object) this, (Object) uw4Var, j, (byte) 24);
        uw4Var.d = ge2Var;
        pm.i3(ge2Var, erdVar.timeout * 1000);
    }

    public final void g(long j) {
        Iterator it;
        tw4 b = b(j);
        u38 u38Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) u38Var.c)) {
            l99 l99Var = (l99) ((HashMap) u38Var.c).get(valueOf);
            it = l99Var != null ? l99Var.iterator() : null;
        }
        if (b == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((ww4) it.next()).q(b);
        }
    }

    public final void h(j7d j7dVar) {
        tw4 tw4Var;
        uw4 uw4Var = (uw4) this.b.get(j7dVar.gift_id);
        if (uw4Var == null || (tw4Var = uw4Var.b) == null || !tw4Var.a(j7dVar.state)) {
            return;
        }
        o();
        g(uw4Var.a);
    }

    public final void i(k7d k7dVar) {
        tw4 tw4Var;
        uw4 uw4Var = (uw4) this.b.get(k7dVar.gift_id);
        if (uw4Var == null || (tw4Var = uw4Var.b) == null) {
            return;
        }
        tw4Var.e = k7dVar.user_state;
        tw4Var.h();
        o();
        g(uw4Var.a);
    }

    public final void j(long j, xjf xjfVar) {
        hie hieVar = new hie();
        hieVar.gift_id = j;
        byte b = 0;
        getConnectionsManager().sendRequestTyped(hieVar, new mc(b), new sw4(xjfVar, b));
    }

    public final void k(long j, n00 n00Var, long j2, e00 e00Var) {
        uw4 uw4Var = (uw4) this.b.get(j);
        if (uw4Var == null || uw4Var.f) {
            e00Var.a(Boolean.FALSE, null);
            return;
        }
        byte b = 0;
        if (!nva.v(this.currentAccount, false).e) {
            nva.v(this.currentAccount, false).o(new qw4(this, e00Var, j, n00Var, j2));
            return;
        }
        tw4 tw4Var = uw4Var.b;
        boolean z = tw4Var != null && tw4Var.e.bid_amount > 0;
        uw4Var.f = true;
        whe wheVar = new whe();
        v0c v0cVar = new v0c();
        v0cVar.gift_id = j;
        v0cVar.bid_amount = j2;
        v0cVar.update_bid = z;
        if (n00Var != null) {
            long j3 = n00Var.a;
            if (j3 == 0) {
                v0cVar.peer = new a3c();
            } else {
                v0cVar.peer = getMessagesController().n1(j3);
            }
            v0cVar.message = (h1d) n00Var.c;
            v0cVar.hide_name = n00Var.b;
        } else if (!z) {
            v0cVar.peer = new a3c();
            v0cVar.hide_name = false;
        }
        wheVar.invoice = v0cVar;
        getConnectionsManager().sendRequestTyped(wheVar, new mc(b), new pv0((Object) this, (Object) e00Var, (Object) uw4Var, (Object) wheVar, (byte) 1));
    }

    public final tw4 l(long j, ww4 ww4Var) {
        u38 u38Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) u38Var.c)) {
            l99 l99Var = (l99) ((HashMap) u38Var.c).get(valueOf);
            if (l99Var == null) {
                l99Var = (l99) u38Var.b;
                if (l99Var != null) {
                    u38Var.b = l99Var.h;
                    l99Var.h = null;
                } else {
                    l99Var = new l99(0, false);
                }
                ((HashMap) u38Var.c).put(valueOf, l99Var);
            }
            l99Var.add(ww4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        uw4 d = d(j);
        d.e = true;
        ge2 ge2Var = d.d;
        if (ge2Var != null) {
            pm.r(ge2Var);
            d.d = null;
        }
        fie fieVar = new fie();
        y4c y4cVar = new y4c();
        y4cVar.gift_id = d.a;
        fieVar.auction = y4cVar;
        tw4 tw4Var = d.b;
        byte b = 0;
        if (tw4Var != null) {
            if (tw4Var.f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                cxc cxcVar = tw4Var.f;
                if (cxcVar != null) {
                    i = cxcVar.version;
                }
            }
            fieVar.version = i;
            getConnectionsManager().sendRequestTyped(fieVar, new mc(b), new e00((Object) this, j, (byte) 2));
        }
        i = 0;
        fieVar.version = i;
        getConnectionsManager().sendRequestTyped(fieVar, new mc(b), new e00((Object) this, j, (byte) 2));
    }

    public final void n(long j, ww4 ww4Var) {
        u38 u38Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) u38Var.c)) {
            l99 l99Var = (l99) ((HashMap) u38Var.c).get(valueOf);
            if (l99Var != null) {
                l99Var.remove(ww4Var);
                if (l99Var.isEmpty()) {
                    ((HashMap) u38Var.c).remove(valueOf);
                    l99Var.h = (l99) u38Var.b;
                    u38Var.b = l99Var;
                }
            }
        }
        uw4 uw4Var = (uw4) this.b.get(j);
        if (uw4Var != null) {
            uw4Var.e = this.a.H(Long.valueOf(j));
            ge2 ge2Var = uw4Var.d;
            if (ge2Var != null) {
                pm.r(ge2Var);
                uw4Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().d4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            uw4 uw4Var = (uw4) longSparseArray.valueAt(i);
            tw4 tw4Var = uw4Var.b;
            if (tw4Var != null && !tw4Var.f()) {
                tw4 tw4Var2 = uw4Var.b;
                if (tw4Var2.e.bid_amount > 0) {
                    arrayList.add(tw4Var2);
                }
            }
        }
        List.-EL.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((vw4) it.next()).c(arrayList);
        }
        jq7.f(this.currentAccount).k(jq7.X3, new Object[0]);
    }
}
