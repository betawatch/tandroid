// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y05 {
    public final TLRPC.TL_premiumGiftOption a;
    public final qpc b;
    public final qpc c;
    public int d;
    public long e;
    public long f;
    public zt8 g;

    public y05(qpc qpcVar, qpc qpcVar2) {
        this.a = null;
        this.b = qpcVar;
        this.c = qp8.B(qpcVar2) ? qpcVar2 : null;
    }

    public final String a() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption == null) {
            qpc qpcVar = this.b;
            if (qpcVar != null && (n21.b() || qpcVar.store_product == null)) {
                return qpcVar.currency;
            }
        } else if (n21.b() || tL_premiumGiftOption.store_product == null) {
            return tL_premiumGiftOption.currency;
        }
        zt8 zt8Var = this.g;
        return zt8Var == null ? "" : zt8Var.a().c;
    }

    public final int b() {
        if (this.d == 0) {
            if (f() == 0) {
                return 0;
            }
            if (this.f != 0) {
                int f = (int) ((1.0d - (f() / this.f)) * 100.0d);
                this.d = f;
                if (f == 0) {
                    this.d = -1;
                }
            }
        }
        return this.d;
    }

    public final String c() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption;
        qpc qpcVar;
        if (n21.b() || (((tL_premiumGiftOption = this.a) != null && tL_premiumGiftOption.store_product == null) || ((qpcVar = this.b) != null && qpcVar.store_product == null))) {
            return wj0.h().e(e(), a());
        }
        if (this.g == null) {
            return "";
        }
        wj0.h();
        return wj0.f(a(), 6, e(), false);
    }

    public final int d() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.months;
        }
        qpc qpcVar = this.b;
        if (qpcVar != null) {
            return qpcVar.months;
        }
        return 1;
    }

    public final long e() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption == null) {
            qpc qpcVar = this.b;
            if (qpcVar != null && (n21.b() || qpcVar.store_product == null)) {
                return qpcVar.amount;
            }
        } else if (n21.b() || tL_premiumGiftOption.store_product == null) {
            return tL_premiumGiftOption.amount;
        }
        zt8 zt8Var = this.g;
        if (zt8Var == null) {
            return 0L;
        }
        return zt8Var.a().b;
    }

    public final long f() {
        if (this.e == 0) {
            long e = e();
            if (e != 0) {
                this.e = e / d();
            }
        }
        return this.e;
    }

    public final long g() {
        qpc qpcVar = this.c;
        if (qpcVar != null) {
            return qpcVar.amount;
        }
        return 0L;
    }

    public final String h() {
        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = this.a;
        if (tL_premiumGiftOption != null) {
            return tL_premiumGiftOption.store_product;
        }
        qpc qpcVar = this.b;
        if (qpcVar != null) {
            return qpcVar.store_product;
        }
        return null;
    }

    public y05(TLRPC.TL_premiumGiftOption tL_premiumGiftOption) {
        this.a = tL_premiumGiftOption;
        this.b = null;
        this.c = null;
    }
}
