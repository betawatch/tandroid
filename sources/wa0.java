// default package

import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wa0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public wa0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = ck9.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = xec.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static wa0 b(byte[] bArr) {
        try {
            be1 be1Var = new be1(bArr.length, bArr);
            be1Var.m();
            int f = be1Var.f(7);
            if (f != 1) {
                bid.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = be1Var.f(3);
            int f3 = be1Var.f(5);
            boolean e = be1Var.e();
            int i = be1Var.e() ? be1Var.e() ? 12 : 10 : 8;
            be1Var.n(13);
            String a = a(f2, f3, i, e);
            if (be1Var.b() <= 0) {
                return new wa0(i, a);
            }
            be1Var.m();
            int f4 = be1Var.f(4);
            if (f4 != 1) {
                bid.e("Av1Config", "Unsupported obu_type: " + f4);
                return new wa0(i, a);
            }
            if (be1Var.e()) {
                bid.e("Av1Config", "Unsupported obu_extension_flag");
                return new wa0(i, a);
            }
            boolean e2 = be1Var.e();
            be1Var.m();
            if (e2 && be1Var.f(8) > 127) {
                bid.e("Av1Config", "Excessive obu_size");
                return new wa0(i, a);
            }
            int f5 = be1Var.f(3);
            be1Var.m();
            if (be1Var.e()) {
                bid.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new wa0(i, a);
            }
            if (be1Var.e()) {
                bid.e("Av1Config", "Unsupported timing_info_present_flag");
                return new wa0(i, a);
            }
            if (be1Var.e()) {
                bid.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new wa0(i, a);
            }
            int f6 = be1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                be1Var.n(12);
                if (be1Var.f(5) > 7) {
                    be1Var.m();
                }
            }
            int f7 = be1Var.f(4);
            int f8 = be1Var.f(4);
            be1Var.n(f7 + 1);
            be1Var.n(f8 + 1);
            if (be1Var.e()) {
                be1Var.n(7);
            }
            be1Var.n(7);
            boolean e3 = be1Var.e();
            if (e3) {
                be1Var.n(2);
            }
            if ((be1Var.e() ? 2 : be1Var.f(1)) > 0 && !be1Var.e()) {
                be1Var.n(1);
            }
            if (e3) {
                be1Var.n(3);
            }
            be1Var.n(3);
            boolean e4 = be1Var.e();
            if (f5 == 2 && e4) {
                be1Var.m();
            }
            if (f5 != 1 && be1Var.e()) {
                z = true;
            }
            if (!be1Var.e()) {
                return new wa0(i, a);
            }
            int f9 = be1Var.f(8);
            int f10 = be1Var.f(8);
            return new wa0(i, km2.f(f9), ((z || f9 != 1 || f10 != 13 || be1Var.f(8) != 0) ? be1Var.f(1) : 1) == 1 ? 1 : 2, km2.g(f10), a);
        } catch (RuntimeException e5) {
            throw e08.a("Error parsing AV1 config", e5);
        }
    }

    public wa0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
