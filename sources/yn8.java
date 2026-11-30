// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yn8 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public cr8 f;
    public br8 g;
    public int h;

    public yn8(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        cr8 cr8Var = this.f;
        if (cr8Var == null || this.g != null) {
            return;
        }
        ArrayList arrayList = cr8Var.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            br8 br8Var = (br8) obj;
            String str = ((ar8) br8Var.b.a.get(0)).d;
            int i2 = this.a.months;
            if (i2 != 12) {
                Locale locale = Locale.ROOT;
                if (str.equals("P" + i2 + "M")) {
                    this.g = br8Var;
                    return;
                }
            } else if (str.equals("P1Y")) {
                this.g = br8Var;
                return;
            }
        }
    }

    public final String b() {
        boolean b = g11.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.currency;
        }
        if (this.f == null) {
            return "";
        }
        a();
        br8 br8Var = this.g;
        return br8Var == null ? "" : ((ar8) br8Var.b.a.get(0)).c;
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
        if (g11.b() || this.a.store_product == null) {
            return di0.h().e(g(), b());
        }
        if (this.f == null) {
            return "";
        }
        di0.h();
        return di0.f(b(), 6, g(), false);
    }

    public final String e() {
        if (g11.b() || this.a.store_product == null) {
            return di0.h().e(h(), b());
        }
        if (this.f == null) {
            return "";
        }
        di0.h();
        return di0.f(b(), 6, h(), false);
    }

    public final String f() {
        if (g11.b() || this.a.store_product == null) {
            return di0.h().e(i(), b());
        }
        if (this.f == null) {
            return "";
        }
        di0.h();
        return di0.f(b(), 6, i(), false);
    }

    public final long g() {
        boolean b = g11.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (b || tL_premiumSubscriptionOption.store_product == null) {
            return tL_premiumSubscriptionOption.amount;
        }
        if (this.f == null) {
            return 0L;
        }
        a();
        br8 br8Var = this.g;
        if (br8Var == null) {
            return 0L;
        }
        return ((ar8) br8Var.b.a.get(0)).b;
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
