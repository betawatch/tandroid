// default package

import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        StringBuilder l = jl9.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = egc.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        l.append(z ? "H" : "M");
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static wa0 b(byte[] bArr) {
        try {
            ae1 ae1Var = new ae1(bArr.length, bArr);
            ae1Var.m();
            int f = ae1Var.f(7);
            if (f != 1) {
                xjd.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = ae1Var.f(3);
            int f3 = ae1Var.f(5);
            boolean e = ae1Var.e();
            int i = ae1Var.e() ? ae1Var.e() ? 12 : 10 : 8;
            ae1Var.n(13);
            String a = a(f2, f3, i, e);
            if (ae1Var.b() <= 0) {
                return new wa0(i, a);
            }
            ae1Var.m();
            int f4 = ae1Var.f(4);
            if (f4 != 1) {
                xjd.e("Av1Config", "Unsupported obu_type: " + f4);
                return new wa0(i, a);
            }
            if (ae1Var.e()) {
                xjd.e("Av1Config", "Unsupported obu_extension_flag");
                return new wa0(i, a);
            }
            boolean e2 = ae1Var.e();
            ae1Var.m();
            if (e2 && ae1Var.f(8) > 127) {
                xjd.e("Av1Config", "Excessive obu_size");
                return new wa0(i, a);
            }
            int f5 = ae1Var.f(3);
            ae1Var.m();
            if (ae1Var.e()) {
                xjd.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new wa0(i, a);
            }
            if (ae1Var.e()) {
                xjd.e("Av1Config", "Unsupported timing_info_present_flag");
                return new wa0(i, a);
            }
            if (ae1Var.e()) {
                xjd.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new wa0(i, a);
            }
            int f6 = ae1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                ae1Var.n(12);
                if (ae1Var.f(5) > 7) {
                    ae1Var.m();
                }
            }
            int f7 = ae1Var.f(4);
            int f8 = ae1Var.f(4);
            ae1Var.n(f7 + 1);
            ae1Var.n(f8 + 1);
            if (ae1Var.e()) {
                ae1Var.n(7);
            }
            ae1Var.n(7);
            boolean e3 = ae1Var.e();
            if (e3) {
                ae1Var.n(2);
            }
            if ((ae1Var.e() ? 2 : ae1Var.f(1)) > 0 && !ae1Var.e()) {
                ae1Var.n(1);
            }
            if (e3) {
                ae1Var.n(3);
            }
            ae1Var.n(3);
            boolean e4 = ae1Var.e();
            if (f5 == 2 && e4) {
                ae1Var.m();
            }
            if (f5 != 1 && ae1Var.e()) {
                z = true;
            }
            if (!ae1Var.e()) {
                return new wa0(i, a);
            }
            int f9 = ae1Var.f(8);
            int f10 = ae1Var.f(8);
            return new wa0(i, lm2.f(f9), ((z || f9 != 1 || f10 != 13 || ae1Var.f(8) != 0) ? ae1Var.f(1) : 1) == 1 ? 1 : 2, lm2.g(f10), a);
        } catch (RuntimeException e5) {
            throw l18.a("Error parsing AV1 config", e5);
        }
    }

    public wa0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
