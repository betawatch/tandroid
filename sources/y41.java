// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class y41 implements cw4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ y41(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06d6  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    @Override // cw4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        CharSequence charSequence;
        Bitmap bitmap;
        boolean containsKey;
        float f;
        int i;
        String str;
        float f2;
        int i2;
        String str2;
        int i3;
        String str3;
        int i4;
        int i5;
        ii9 f3;
        ii9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((bb4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(h73.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(h73.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(j83.a);
                            int i8 = bundle2.getInt(j83.b);
                            int i9 = bundle2.getInt(j83.c);
                            int i10 = bundle2.getInt(j83.d, -1);
                            Bundle bundle3 = bundle2.getBundle(j83.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(s0a.c);
                                string.getClass();
                                charSequence2.setSpan(new s0a(string, bundle3.getInt(s0a.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new kvb(bundle3.getInt(kvb.d), bundle3.getInt(kvb.e), bundle3.getInt(kvb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new jo5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(nyc.b);
                                string2.getClass();
                                charSequence2.setSpan(new nyc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(h73.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(h73.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(h73.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(h73.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = h73.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = h73.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = h73.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = h73.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = h73.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = h73.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = h73.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = h73.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = h73.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = h73.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(h73.I, false) ? 0 : b3;
                                        str3 = h73.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = h73.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = h73.L;
                                        return new h73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = h73.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = h73.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = h73.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(h73.I, false)) {
                                }
                                str3 = h73.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = h73.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = h73.L;
                                return new h73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = h73.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = h73.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = h73.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = h73.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = h73.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = h73.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = h73.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(h73.I, false)) {
                        }
                        str3 = h73.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = h73.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = h73.L;
                        return new h73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = h73.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = h73.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = h73.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = h73.C;
                if (bundle.containsKey(str822)) {
                }
                str = h73.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = h73.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = h73.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = h73.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(h73.I, false)) {
                }
                str3 = h73.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = h73.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = h73.L;
                return new h73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((h73) obj).r);
            case 3:
                long j = ((k73) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return yu5.u(Integer.valueOf(((gk2) obj).a));
            case 5:
                acc accVar = (acc) obj;
                accVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = acc.e;
                ii9 ii9Var = accVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ii9Var.d);
                wu5 listIterator = ii9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((zbc) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new zc3((wqb) obj);
            case 7:
                k56 k56Var = (k56) obj;
                return k56Var.a + ": " + k56Var.b;
            case 8:
                eo5 eo5Var = (eo5) obj;
                eo5Var.b();
                return yu5.q(y3f.b(eo5Var.Z.b, new y41(b2)));
            case 9:
                umb umbVar = (umb) obj;
                umbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = umbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(umb.d, i16);
                }
                int i17 = umbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(umb.e, i17);
                }
                int i18 = umbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(umb.f, i18);
                }
                return bundle5;
            case 10:
                jz6 jz6Var = (jz6) obj;
                jz6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(jz6.h, jz6Var.a);
                String str15 = jz6Var.b;
                if (str15 != null) {
                    bundle6.putString(jz6.i, str15);
                }
                String str16 = jz6Var.c;
                if (str16 != null) {
                    bundle6.putString(jz6.j, str16);
                }
                int i19 = jz6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(jz6.k, i19);
                }
                int i20 = jz6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(jz6.l, i20);
                }
                String str17 = jz6Var.f;
                if (str17 != null) {
                    bundle6.putString(jz6.m, str17);
                }
                String str18 = jz6Var.g;
                if (str18 != null) {
                    bundle6.putString(jz6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(jz6.h);
                uri.getClass();
                String string3 = bundle7.getString(jz6.i);
                String string4 = bundle7.getString(jz6.j);
                int i21 = bundle7.getInt(jz6.k, 0);
                int i22 = bundle7.getInt(jz6.l, 0);
                String string5 = bundle7.getString(jz6.m);
                String string6 = bundle7.getString(jz6.n);
                iz6 iz6Var = new iz6();
                iz6Var.a = uri;
                iz6Var.b = tm7.n(string3);
                iz6Var.c = string4;
                iz6Var.d = i21;
                iz6Var.e = i22;
                iz6Var.f = string5;
                iz6Var.g = string6;
                return new jz6(iz6Var);
            case 12:
                String str19 = (String) obj;
                kl1 kl1Var = t67.g;
                kl1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (kl1Var.b(str19.charAt(length))) {
                            length--;
                        } else {
                            b3 = 0;
                        }
                    }
                }
                if (b3 != 0 && !str19.isEmpty()) {
                    return str19;
                }
                StringBuilder sb = new StringBuilder(str19.length() + 16);
                sb.append('\"');
                while (r6 < str19.length()) {
                    char charAt = str19.charAt(r6);
                    if (charAt == '\r' || charAt == '\\' || charAt == '\"') {
                        sb.append('\\');
                    }
                    sb.append(charAt);
                    r6++;
                }
                sb.append('\"');
                return sb.toString();
            case 13:
                Collection collection = (Collection) obj;
                int i23 = iv5.d;
                if (collection instanceof iv5) {
                    return (iv5) collection;
                }
                boolean z = collection instanceof iv5;
                if (z) {
                    oi9 oi9Var = (oi9) ((iv5) collection);
                    hv5 hv5Var = oi9Var.h;
                    if (hv5Var == null) {
                        hv5Var = new hv5(oi9Var, b3);
                        oi9Var.h = hv5Var;
                    }
                    i4 = hv5Var.size();
                } else {
                    i4 = 11;
                }
                gv5 gv5Var = new gv5();
                gv5Var.b = false;
                cz7 cz7Var = new cz7();
                cz7Var.d(i4);
                gv5Var.a = cz7Var;
                if (z) {
                    iv5 iv5Var = (iv5) collection;
                    cz7 cz7Var2 = iv5Var instanceof oi9 ? ((oi9) iv5Var).e : null;
                    if (cz7Var2 != null) {
                        cz7Var.a(Math.max(cz7Var.c, cz7Var2.c));
                        if (cz7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                k7f.j(i5, cz7Var2.c);
                                Object obj3 = cz7Var2.a[i5];
                                k7f.j(i5, cz7Var2.c);
                                gv5Var.c(cz7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= cz7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        kv5 o = iv5Var.o();
                        cz7 cz7Var3 = gv5Var.a;
                        cz7Var3.a(Math.max(cz7Var3.c, o.size()));
                        for (bz7 bz7Var : iv5Var.o()) {
                            gv5Var.c(bz7Var.a(), bz7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        gv5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(gv5Var.a);
                if (gv5Var.a.c == 0) {
                    return oi9.n;
                }
                gv5Var.b = true;
                return new oi9(gv5Var.a);
            case 14:
                return Long.valueOf(((k73) obj).b);
            case 15:
                return Long.valueOf(((k73) obj).c);
            case 16:
                return yu5.q(y3f.b(((c07) obj).s().b, new y41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                hs4 hs4Var = hs4.Z;
                gs4 gs4Var = new gs4();
                if (bundle8 != null) {
                    ClassLoader classLoader = n41.class.getClassLoader();
                    String str20 = nmc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(hs4.a0);
                String str21 = hs4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                gs4Var.a = string7;
                String string8 = bundle8.getString(hs4.b0);
                String str22 = hs4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                gs4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(hs4.F0);
                if (parcelableArrayList2 == null) {
                    wu5 wu5Var = yu5.b;
                    f3 = ii9.e;
                } else {
                    vu5 p = yu5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(k56.c);
                        String string10 = bundle9.getString(k56.d);
                        string10.getClass();
                        p.c(new k56(string9, string10));
                    }
                    f3 = p.f();
                }
                gs4Var.c = yu5.q(f3);
                String string11 = bundle8.getString(hs4.c0);
                String str23 = hs4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                gs4Var.d = string11;
                gs4Var.e = bundle8.getInt(hs4.d0, hs4Var.e);
                gs4Var.f = bundle8.getInt(hs4.e0, hs4Var.f);
                gs4Var.g = bundle8.getFloat(hs4.O0, hs4Var.g);
                gs4Var.h = bundle8.getInt(hs4.G0, hs4Var.h);
                gs4Var.i = bundle8.getInt(hs4.f0, hs4Var.i);
                gs4Var.j = bundle8.getInt(hs4.g0, hs4Var.j);
                String string12 = bundle8.getString(hs4.h0);
                String str24 = hs4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                gs4Var.k = string12;
                String string13 = bundle8.getString(hs4.K0);
                String str25 = hs4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                gs4Var.m = string13;
                String string14 = bundle8.getString(hs4.i0);
                String str26 = hs4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                gs4Var.r = tm7.n(string14);
                String string15 = bundle8.getString(hs4.j0);
                String str27 = hs4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                gs4Var.s = tm7.n(string15);
                gs4Var.t = bundle8.getInt(hs4.k0, hs4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(hs4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(hs4.q0, hs4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        gs4Var.v = arrayList2;
                        gs4Var.w = (gu3) bundle8.getParcelable(hs4.m0);
                        gs4Var.x = bundle8.getLong(hs4.n0, hs4Var.y);
                        gs4Var.z = bundle8.getInt(hs4.o0, hs4Var.A);
                        gs4Var.A = bundle8.getInt(hs4.p0, hs4Var.B);
                        gs4Var.B = bundle8.getInt(hs4.N0, hs4Var.C);
                        gs4Var.C = bundle8.getInt(hs4.I0, hs4Var.D);
                        gs4Var.D = bundle8.getInt(hs4.J0, hs4Var.E);
                        gs4Var.a(f8);
                        gs4Var.F = bundle8.getInt(hs4.r0, hs4Var.G);
                        gs4Var.G = bundle8.getBoolean(hs4.M0, hs4Var.H);
                        gs4Var.H = bundle8.getFloat(hs4.s0, hs4Var.I);
                        gs4Var.I = bundle8.getByteArray(hs4.t0);
                        gs4Var.J = bundle8.getInt(hs4.u0, hs4Var.K);
                        gs4Var.L = bundle8.getInt(hs4.H0, hs4Var.M);
                        Bundle bundle10 = bundle8.getBundle(hs4.v0);
                        if (bundle10 != null) {
                            gs4Var.K = new no2(bundle10.getInt(no2.i, -1), bundle10.getInt(no2.j, -1), bundle10.getInt(no2.k, -1), bundle10.getByteArray(no2.l), bundle10.getInt(no2.m, -1), bundle10.getInt(no2.n, -1));
                        }
                        gs4Var.M = bundle8.getInt(hs4.w0, hs4Var.N);
                        gs4Var.N = bundle8.getInt(hs4.L0, hs4Var.O);
                        gs4Var.O = bundle8.getInt(hs4.x0, hs4Var.P);
                        gs4Var.P = bundle8.getInt(hs4.y0, hs4Var.Q);
                        gs4Var.Q = bundle8.getInt(hs4.z0, hs4Var.R);
                        gs4Var.R = bundle8.getInt(hs4.A0, hs4Var.S);
                        gs4Var.S = bundle8.getInt(hs4.B0, hs4Var.T);
                        gs4Var.U = bundle8.getInt(hs4.D0, hs4Var.V);
                        gs4Var.V = bundle8.getInt(hs4.E0, hs4Var.W);
                        gs4Var.W = bundle8.getInt(hs4.C0, hs4Var.X);
                        return new hs4(gs4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((zbc) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(fcc.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(zbc.f);
                if (parcelableArrayList3 == null) {
                    wu5 wu5Var2 = yu5.b;
                    b = ii9.e;
                } else {
                    b = n41.b(new y41((byte) 17), parcelableArrayList3);
                }
                zbc zbcVar = new zbc(bundle12.getString(zbc.g, ""), (hs4[]) b.toArray(new hs4[0]));
                int[] intArray = bundle11.getIntArray(fcc.d);
                intArray.getClass();
                return new fcc(zbcVar, f1f.a(intArray));
            default:
                kcc kccVar = (kcc) obj;
                kccVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(kcc.f, kccVar.b.c());
                bundle13.putIntArray(kcc.g, kccVar.d);
                bundle13.putBooleanArray(kcc.h, kccVar.e);
                bundle13.putBoolean(kcc.i, kccVar.c);
                return bundle13;
        }
    }
}
