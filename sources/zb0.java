// default package

import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zb0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public zb0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = to9.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = dkc.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static zb0 b(byte[] bArr) {
        try {
            ef1 ef1Var = new ef1(bArr.length, bArr);
            ef1Var.m();
            int f = ef1Var.f(7);
            if (f != 1) {
                vnd.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = ef1Var.f(3);
            int f3 = ef1Var.f(5);
            boolean e = ef1Var.e();
            int i = ef1Var.e() ? ef1Var.e() ? 12 : 10 : 8;
            ef1Var.n(13);
            String a = a(f2, f3, i, e);
            if (ef1Var.b() <= 0) {
                return new zb0(i, a);
            }
            ef1Var.m();
            int f4 = ef1Var.f(4);
            if (f4 != 1) {
                vnd.e("Av1Config", "Unsupported obu_type: " + f4);
                return new zb0(i, a);
            }
            if (ef1Var.e()) {
                vnd.e("Av1Config", "Unsupported obu_extension_flag");
                return new zb0(i, a);
            }
            boolean e2 = ef1Var.e();
            ef1Var.m();
            if (e2 && ef1Var.f(8) > 127) {
                vnd.e("Av1Config", "Excessive obu_size");
                return new zb0(i, a);
            }
            int f5 = ef1Var.f(3);
            ef1Var.m();
            if (ef1Var.e()) {
                vnd.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new zb0(i, a);
            }
            if (ef1Var.e()) {
                vnd.e("Av1Config", "Unsupported timing_info_present_flag");
                return new zb0(i, a);
            }
            if (ef1Var.e()) {
                vnd.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new zb0(i, a);
            }
            int f6 = ef1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                ef1Var.n(12);
                if (ef1Var.f(5) > 7) {
                    ef1Var.m();
                }
            }
            int f7 = ef1Var.f(4);
            int f8 = ef1Var.f(4);
            ef1Var.n(f7 + 1);
            ef1Var.n(f8 + 1);
            if (ef1Var.e()) {
                ef1Var.n(7);
            }
            ef1Var.n(7);
            boolean e3 = ef1Var.e();
            if (e3) {
                ef1Var.n(2);
            }
            if ((ef1Var.e() ? 2 : ef1Var.f(1)) > 0 && !ef1Var.e()) {
                ef1Var.n(1);
            }
            if (e3) {
                ef1Var.n(3);
            }
            ef1Var.n(3);
            boolean e4 = ef1Var.e();
            if (f5 == 2 && e4) {
                ef1Var.m();
            }
            if (f5 != 1 && ef1Var.e()) {
                z = true;
            }
            if (!ef1Var.e()) {
                return new zb0(i, a);
            }
            int f9 = ef1Var.f(8);
            int f10 = ef1Var.f(8);
            return new zb0(i, wn2.f(f9), ((z || f9 != 1 || f10 != 13 || ef1Var.f(8) != 0) ? ef1Var.f(1) : 1) == 1 ? 1 : 2, wn2.g(f10), a);
        } catch (RuntimeException e5) {
            throw u48.a("Error parsing AV1 config", e5);
        }
    }

    public zb0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
