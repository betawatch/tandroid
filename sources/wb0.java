// default package

import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wb0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public wb0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = mk9.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = ifc.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static wb0 b(byte[] bArr) {
        try {
            ze1 ze1Var = new ze1(bArr.length, bArr);
            ze1Var.m();
            int f = ze1Var.f(7);
            if (f != 1) {
                rid.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = ze1Var.f(3);
            int f3 = ze1Var.f(5);
            boolean e = ze1Var.e();
            int i = ze1Var.e() ? ze1Var.e() ? 12 : 10 : 8;
            ze1Var.n(13);
            String a = a(f2, f3, i, e);
            if (ze1Var.b() <= 0) {
                return new wb0(i, a);
            }
            ze1Var.m();
            int f4 = ze1Var.f(4);
            if (f4 != 1) {
                rid.e("Av1Config", "Unsupported obu_type: " + f4);
                return new wb0(i, a);
            }
            if (ze1Var.e()) {
                rid.e("Av1Config", "Unsupported obu_extension_flag");
                return new wb0(i, a);
            }
            boolean e2 = ze1Var.e();
            ze1Var.m();
            if (e2 && ze1Var.f(8) > 127) {
                rid.e("Av1Config", "Excessive obu_size");
                return new wb0(i, a);
            }
            int f5 = ze1Var.f(3);
            ze1Var.m();
            if (ze1Var.e()) {
                rid.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new wb0(i, a);
            }
            if (ze1Var.e()) {
                rid.e("Av1Config", "Unsupported timing_info_present_flag");
                return new wb0(i, a);
            }
            if (ze1Var.e()) {
                rid.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new wb0(i, a);
            }
            int f6 = ze1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                ze1Var.n(12);
                if (ze1Var.f(5) > 7) {
                    ze1Var.m();
                }
            }
            int f7 = ze1Var.f(4);
            int f8 = ze1Var.f(4);
            ze1Var.n(f7 + 1);
            ze1Var.n(f8 + 1);
            if (ze1Var.e()) {
                ze1Var.n(7);
            }
            ze1Var.n(7);
            boolean e3 = ze1Var.e();
            if (e3) {
                ze1Var.n(2);
            }
            if ((ze1Var.e() ? 2 : ze1Var.f(1)) > 0 && !ze1Var.e()) {
                ze1Var.n(1);
            }
            if (e3) {
                ze1Var.n(3);
            }
            ze1Var.n(3);
            boolean e4 = ze1Var.e();
            if (f5 == 2 && e4) {
                ze1Var.m();
            }
            if (f5 != 1 && ze1Var.e()) {
                z = true;
            }
            if (!ze1Var.e()) {
                return new wb0(i, a);
            }
            int f9 = ze1Var.f(8);
            int f10 = ze1Var.f(8);
            return new wb0(i, in2.f(f9), ((z || f9 != 1 || f10 != 13 || ze1Var.f(8) != 0) ? ze1Var.f(1) : 1) == 1 ? 1 : 2, in2.g(f10), a);
        } catch (RuntimeException e5) {
            throw q08.a("Error parsing AV1 config", e5);
        }
    }

    public wb0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
