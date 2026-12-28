// default package

import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yc0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public yc0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = emb.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = t7f.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static yc0 b(byte[] bArr) {
        try {
            of1 of1Var = new of1(bArr.length, bArr);
            of1Var.m();
            int f = of1Var.f(7);
            if (f != 1) {
                cdg.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = of1Var.f(3);
            int f3 = of1Var.f(5);
            boolean e = of1Var.e();
            int i = of1Var.e() ? of1Var.e() ? 12 : 10 : 8;
            of1Var.n(13);
            String a = a(f2, f3, i, e);
            if (of1Var.b() <= 0) {
                return new yc0(i, a);
            }
            of1Var.m();
            int f4 = of1Var.f(4);
            if (f4 != 1) {
                cdg.f("Av1Config", "Unsupported obu_type: " + f4);
                return new yc0(i, a);
            }
            if (of1Var.e()) {
                cdg.f("Av1Config", "Unsupported obu_extension_flag");
                return new yc0(i, a);
            }
            boolean e2 = of1Var.e();
            of1Var.m();
            if (e2 && of1Var.f(8) > 127) {
                cdg.f("Av1Config", "Excessive obu_size");
                return new yc0(i, a);
            }
            int f5 = of1Var.f(3);
            of1Var.m();
            if (of1Var.e()) {
                cdg.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new yc0(i, a);
            }
            if (of1Var.e()) {
                cdg.f("Av1Config", "Unsupported timing_info_present_flag");
                return new yc0(i, a);
            }
            if (of1Var.e()) {
                cdg.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new yc0(i, a);
            }
            int f6 = of1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                of1Var.n(12);
                if (of1Var.f(5) > 7) {
                    of1Var.m();
                }
            }
            int f7 = of1Var.f(4);
            int f8 = of1Var.f(4);
            of1Var.n(f7 + 1);
            of1Var.n(f8 + 1);
            if (of1Var.e()) {
                of1Var.n(7);
            }
            of1Var.n(7);
            boolean e3 = of1Var.e();
            if (e3) {
                of1Var.n(2);
            }
            if ((of1Var.e() ? 2 : of1Var.f(1)) > 0 && !of1Var.e()) {
                of1Var.n(1);
            }
            if (e3) {
                of1Var.n(3);
            }
            of1Var.n(3);
            boolean e4 = of1Var.e();
            if (f5 == 2 && e4) {
                of1Var.m();
            }
            if (f5 != 1 && of1Var.e()) {
                z = true;
            }
            if (!of1Var.e()) {
                return new yc0(i, a);
            }
            int f9 = of1Var.f(8);
            int f10 = of1Var.f(8);
            return new yc0(i, wn2.i(f9), ((z || f9 != 1 || f10 != 13 || of1Var.f(8) != 0) ? of1Var.f(1) : 1) == 1 ? 1 : 2, wn2.j(f10), a);
        } catch (RuntimeException e5) {
            throw c78.a("Error parsing AV1 config", e5);
        }
    }

    public yc0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
