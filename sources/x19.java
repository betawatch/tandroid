// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x19 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public c59 f;
    public b59 g;
    public int h;

    public x19(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        c59 c59Var = this.f;
        if (c59Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = c59Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b59 b59Var = (b59) obj;
            String str = ((a59) ((ArrayList) b59Var.b.b).get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = b59Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = b59Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = e41.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        b59 b59Var = this.g;
        return b59Var == null ? "" : ((a59) ((ArrayList) b59Var.b.b).get(0)).c;
    }

    public final int c() {
        if (this.b == 0) {
            if (h() == 0) {
                return 0;
            }
            if (this.e != 0) {
                int i = (int) ((1.0d - (i() / this.e)) * 100.0d);
                this.b = i;
                if (i == 0) {
                    this.b = -1;
                }
            }
        }
        return this.b;
    }

    public final String d() {
        if (e41.b() || this.a.store_product == null) {
            return yk0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        yk0.h();
        return yk0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (e41.b() || this.a.store_product == null) {
            return yk0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        yk0.h();
        return yk0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (e41.b() || this.a.store_product == null) {
            return yk0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        yk0.h();
        return yk0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = e41.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        b59 b59Var = this.g;
        if (b59Var == null) {
            return 0L;
        }
        return ((a59) ((ArrayList) b59Var.b.b).get(0)).b;
    }

    public final long h() {
        if (this.c == 0) {
            long g = g();
            if (g != 0) {
                this.c = g / this.a.months;
            }
        }
        return this.c;
    }

    public final long i() {
        if (this.d == 0) {
            long g = g();
            if (g != 0) {
                this.d = (long) ((g / this.a.months) * 12.0d);
            }
        }
        return this.d;
    }
}
