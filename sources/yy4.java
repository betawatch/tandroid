// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$-CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yy4 extends pg0 {
    public static volatile yy4[] h = new yy4[4];
    public final em4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final be9 f;

    public yy4(int i) {
        super(i);
        this.a = new em4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new be9(0, false);
    }

    public static yy4 c(int i) {
        yy4 yy4Var;
        yy4 yy4Var2 = h[i];
        if (yy4Var2 != null) {
            return yy4Var2;
        }
        synchronized (yy4.class) {
            yy4Var = h[i];
            if (yy4Var == null) {
                yy4[] yy4VarArr = h;
                yy4 yy4Var3 = new yy4(i);
                yy4VarArr[i] = yy4Var3;
                yy4Var = yy4Var3;
            }
        }
        return yy4Var;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        vy4 d = d(starGift.id);
        uy4 uy4Var = d.b;
        if (uy4Var == null) {
            uy4 uy4Var2 = new uy4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = uy4Var2;
            uy4Var2.h = d.c;
        } else {
            uy4Var.d = starGift;
            uy4Var.a(starGiftAuctionState);
            uy4 uy4Var3 = d.b;
            uy4Var3.e = tL_StarGiftAuctionUserState;
            uy4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final uy4 b(long j) {
        vy4 vy4Var = (vy4) this.b.get(j);
        if (vy4Var != null) {
            return vy4Var.b;
        }
        return null;
    }

    public final vy4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        vy4 vy4Var = (vy4) longSparseArray.get(j);
        if (vy4Var != null) {
            return vy4Var;
        }
        vy4 vy4Var2 = new vy4(j);
        longSparseArray.put(j, vy4Var2);
        return vy4Var2;
    }

    public final void e(long j, qic qicVar) {
        uy4 uy4Var;
        vy4 vy4Var = (vy4) this.b.get(j);
        if (vy4Var == null || (uy4Var = vy4Var.b) == null) {
            qicVar.a(null);
            return;
        }
        ArrayList arrayList = vy4Var.g;
        if (arrayList != null && uy4Var.e.acquired_count == arrayList.size()) {
            qicVar.a(vy4Var.g);
            return;
        }
        TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
        tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new qc((byte) 0), new p((Object) this, (Object) qicVar, (Object) vy4Var, (byte) 9));
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        vy4 vy4Var = (vy4) this.b.get(j);
        if (vy4Var == null || !vy4Var.e) {
            return;
        }
        lg2 lg2Var = new lg2((Object) this, (Object) vy4Var, j, (byte) 22);
        vy4Var.d = lg2Var;
        pl.f3(lg2Var, tL_StarGiftAuctionState.timeout * 1000);
    }

    public final void g(long j) {
        Iterator it;
        uy4 b = b(j);
        em4 em4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) em4Var.c)) {
            be9 be9Var = (be9) ((HashMap) em4Var.c).get(valueOf);
            it = be9Var != null ? be9Var.iterator() : null;
        }
        if (b == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((xy4) it.next()).q(b);
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        uy4 uy4Var;
        vy4 vy4Var = (vy4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (vy4Var == null || (uy4Var = vy4Var.b) == null || !uy4Var.a(tL_updateStarGiftAuctionState.state)) {
            return;
        }
        o();
        g(vy4Var.a);
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        uy4 uy4Var;
        vy4 vy4Var = (vy4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (vy4Var == null || (uy4Var = vy4Var.b) == null) {
            return;
        }
        uy4Var.e = tL_updateStarGiftAuctionUserState.user_state;
        uy4Var.h();
        o();
        g(vy4Var.a);
    }

    public final void j(long j, qic qicVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        byte b = 0;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new qc(b), new ty4(qicVar, b));
    }

    public final void k(long j, sz szVar, long j2, jz jzVar) {
        vy4 vy4Var = (vy4) this.b.get(j);
        if (vy4Var == null || vy4Var.f) {
            jzVar.a(Boolean.FALSE, null);
            return;
        }
        byte b = 0;
        if (!c3b.v(this.currentAccount, false).e) {
            c3b.v(this.currentAccount, false).o(new ry4(this, jzVar, j, szVar, j2));
            return;
        }
        uy4 uy4Var = vy4Var.b;
        boolean z = uy4Var != null && uy4Var.e.bid_amount > 0;
        vy4Var.f = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
        tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
        tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
        tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
        if (szVar != null) {
            long j3 = szVar.a;
            if (j3 == 0) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
            }
            tL_inputInvoiceStarGiftAuctionBid.message = szVar.c;
            tL_inputInvoiceStarGiftAuctionBid.hide_name = szVar.b;
        } else if (!z) {
            tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
        getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new qc(b), new mv0((Object) this, (Object) jzVar, (Object) vy4Var, (Object) tL_payments_getPaymentForm, (byte) 1));
    }

    public final uy4 l(long j, xy4 xy4Var) {
        em4 em4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) em4Var.c)) {
            be9 be9Var = (be9) ((HashMap) em4Var.c).get(valueOf);
            if (be9Var == null) {
                be9Var = (be9) em4Var.b;
                if (be9Var != null) {
                    em4Var.b = be9Var.h;
                    be9Var.h = null;
                } else {
                    be9Var = new be9(0, false);
                }
                ((HashMap) em4Var.c).put(valueOf, be9Var);
            }
            be9Var.add(xy4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        vy4 d = d(j);
        d.e = true;
        lg2 lg2Var = d.d;
        if (lg2Var != null) {
            pl.r(lg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        uy4 uy4Var = d.b;
        byte b = 0;
        if (uy4Var != null) {
            if (uy4Var.f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = uy4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new qc(b), new jz((Object) this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new qc(b), new jz((Object) this, j, (byte) 2));
    }

    public final void n(long j, xy4 xy4Var) {
        em4 em4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) em4Var.c)) {
            be9 be9Var = (be9) ((HashMap) em4Var.c).get(valueOf);
            if (be9Var != null) {
                be9Var.remove(xy4Var);
                if (be9Var.isEmpty()) {
                    ((HashMap) em4Var.c).remove(valueOf);
                    be9Var.h = (be9) em4Var.b;
                    em4Var.b = be9Var;
                }
            }
        }
        vy4 vy4Var = (vy4) this.b.get(j);
        if (vy4Var != null) {
            vy4Var.e = this.a.q(Long.valueOf(j));
            lg2 lg2Var = vy4Var.d;
            if (lg2Var != null) {
                pl.r(lg2Var);
                vy4Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().a4;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            vy4 vy4Var = (vy4) longSparseArray.valueAt(i);
            uy4 uy4Var = vy4Var.b;
            if (uy4Var != null && !uy4Var.f()) {
                uy4 uy4Var2 = vy4Var.b;
                if (uy4Var2.e.bid_amount > 0) {
                    arrayList.add(uy4Var2);
                }
            }
        }
        List.-EL.sort(arrayList, Comparator$-CC.comparingInt(new vm((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((wy4) it.next()).c(arrayList);
        }
        es7.f(this.currentAccount).k(es7.S3, new Object[0]);
    }
}
