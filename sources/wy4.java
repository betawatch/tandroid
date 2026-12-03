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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wy4 extends og0 {
    public static volatile wy4[] h = new wy4[4];
    public final dm4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final ae9 f;

    public wy4(int i) {
        super(i);
        this.a = new dm4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new ae9(0, false);
    }

    public static wy4 c(int i) {
        wy4 wy4Var;
        wy4 wy4Var2 = h[i];
        if (wy4Var2 != null) {
            return wy4Var2;
        }
        synchronized (wy4.class) {
            wy4Var = h[i];
            if (wy4Var == null) {
                wy4[] wy4VarArr = h;
                wy4 wy4Var3 = new wy4(i);
                wy4VarArr[i] = wy4Var3;
                wy4Var = wy4Var3;
            }
        }
        return wy4Var;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        ty4 d = d(starGift.id);
        sy4 sy4Var = d.b;
        if (sy4Var == null) {
            sy4 sy4Var2 = new sy4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = sy4Var2;
            sy4Var2.h = d.c;
        } else {
            sy4Var.d = starGift;
            sy4Var.a(starGiftAuctionState);
            sy4 sy4Var3 = d.b;
            sy4Var3.e = tL_StarGiftAuctionUserState;
            sy4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final sy4 b(long j) {
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null) {
            return ty4Var.b;
        }
        return null;
    }

    public final ty4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        ty4 ty4Var = (ty4) longSparseArray.get(j);
        if (ty4Var != null) {
            return ty4Var;
        }
        ty4 ty4Var2 = new ty4(j);
        longSparseArray.put(j, ty4Var2);
        return ty4Var2;
    }

    public final void e(long j, pic picVar) {
        sy4 sy4Var;
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var == null || (sy4Var = ty4Var.b) == null) {
            picVar.a(null);
            return;
        }
        ArrayList arrayList = ty4Var.g;
        if (arrayList != null && sy4Var.e.acquired_count == arrayList.size()) {
            picVar.a(ty4Var.g);
            return;
        }
        TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
        tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new pc((byte) 0), new p((Object) this, (Object) picVar, (Object) ty4Var, (byte) 9));
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var == null || !ty4Var.e) {
            return;
        }
        kg2 kg2Var = new kg2((Object) this, (Object) ty4Var, j, (byte) 22);
        ty4Var.d = kg2Var;
        ol.e3(kg2Var, tL_StarGiftAuctionState.timeout * 1000);
    }

    public final void g(long j) {
        Iterator it;
        sy4 b = b(j);
        dm4 dm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) dm4Var.c)) {
            ae9 ae9Var = (ae9) ((HashMap) dm4Var.c).get(valueOf);
            it = ae9Var != null ? ae9Var.iterator() : null;
        }
        if (b == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((vy4) it.next()).q(b);
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        sy4 sy4Var;
        ty4 ty4Var = (ty4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (ty4Var == null || (sy4Var = ty4Var.b) == null || !sy4Var.a(tL_updateStarGiftAuctionState.state)) {
            return;
        }
        o();
        g(ty4Var.a);
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        sy4 sy4Var;
        ty4 ty4Var = (ty4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (ty4Var == null || (sy4Var = ty4Var.b) == null) {
            return;
        }
        sy4Var.e = tL_updateStarGiftAuctionUserState.user_state;
        sy4Var.h();
        o();
        g(ty4Var.a);
    }

    public final void j(long j, pic picVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        byte b = 0;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new pc(b), new ry4(picVar, b));
    }

    public final void k(long j, rz rzVar, long j2, iz izVar) {
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var == null || ty4Var.f) {
            izVar.a(Boolean.FALSE, null);
            return;
        }
        byte b = 0;
        if (!b3b.v(this.currentAccount, false).e) {
            b3b.v(this.currentAccount, false).o(new py4(this, izVar, j, rzVar, j2));
            return;
        }
        sy4 sy4Var = ty4Var.b;
        boolean z = sy4Var != null && sy4Var.e.bid_amount > 0;
        ty4Var.f = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
        tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
        tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
        tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
        if (rzVar != null) {
            long j3 = rzVar.a;
            if (j3 == 0) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
            }
            tL_inputInvoiceStarGiftAuctionBid.message = rzVar.c;
            tL_inputInvoiceStarGiftAuctionBid.hide_name = rzVar.b;
        } else if (!z) {
            tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
        getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new pc(b), new lv0((Object) this, (Object) izVar, (Object) ty4Var, (Object) tL_payments_getPaymentForm, (byte) 1));
    }

    public final sy4 l(long j, vy4 vy4Var) {
        dm4 dm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) dm4Var.c)) {
            ae9 ae9Var = (ae9) ((HashMap) dm4Var.c).get(valueOf);
            if (ae9Var == null) {
                ae9Var = (ae9) dm4Var.b;
                if (ae9Var != null) {
                    dm4Var.b = ae9Var.h;
                    ae9Var.h = null;
                } else {
                    ae9Var = new ae9(0, false);
                }
                ((HashMap) dm4Var.c).put(valueOf, ae9Var);
            }
            ae9Var.add(vy4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        ty4 d = d(j);
        d.e = true;
        kg2 kg2Var = d.d;
        if (kg2Var != null) {
            ol.r(kg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        sy4 sy4Var = d.b;
        byte b = 0;
        if (sy4Var != null) {
            if (sy4Var.f()) {
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new pc(b), new iz((Object) this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new pc(b), new iz((Object) this, j, (byte) 2));
    }

    public final void n(long j, vy4 vy4Var) {
        dm4 dm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) dm4Var.c)) {
            ae9 ae9Var = (ae9) ((HashMap) dm4Var.c).get(valueOf);
            if (ae9Var != null) {
                ae9Var.remove(vy4Var);
                if (ae9Var.isEmpty()) {
                    ((HashMap) dm4Var.c).remove(valueOf);
                    ae9Var.h = (ae9) dm4Var.b;
                    dm4Var.b = ae9Var;
                }
            }
        }
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null) {
            ty4Var.e = this.a.q(Long.valueOf(j));
            kg2 kg2Var = ty4Var.d;
            if (kg2Var != null) {
                ol.r(kg2Var);
                ty4Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().Y3;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            ty4 ty4Var = (ty4) longSparseArray.valueAt(i);
            sy4 sy4Var = ty4Var.b;
            if (sy4Var != null && !sy4Var.f()) {
                sy4 sy4Var2 = ty4Var.b;
                if (sy4Var2.e.bid_amount > 0) {
                    arrayList.add(sy4Var2);
                }
            }
        }
        List.-EL.sort(arrayList, Comparator$-CC.comparingInt(new um((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((uy4) it.next()).c(arrayList);
        }
        ds7.f(this.currentAccount).k(ds7.S3, new Object[0]);
    }
}
