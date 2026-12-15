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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class y41 implements dw4 {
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
    @Override // dw4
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
        ji9 f3;
        ji9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((cb4) obj).a().getClass().getSimpleName();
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
                                String string = bundle3.getString(t0a.c);
                                string.getClass();
                                charSequence2.setSpan(new t0a(string, bundle3.getInt(t0a.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new mvb(bundle3.getInt(mvb.d), bundle3.getInt(mvb.e), bundle3.getInt(mvb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new ko5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(pyc.b);
                                string2.getClass();
                                charSequence2.setSpan(new pyc(string2), i7, i8, i9);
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
                return zu5.u(Integer.valueOf(((gk2) obj).a));
            case 5:
                ccc cccVar = (ccc) obj;
                cccVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = ccc.e;
                ji9 ji9Var = cccVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ji9Var.d);
                xu5 listIterator = ji9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((bcc) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new zc3((arb) obj);
            case 7:
                l56 l56Var = (l56) obj;
                return l56Var.a + ": " + l56Var.b;
            case 8:
                fo5 fo5Var = (fo5) obj;
                fo5Var.b();
                return zu5.q(a4f.b(fo5Var.Z.b, new y41(b2)));
            case 9:
                xmb xmbVar = (xmb) obj;
                xmbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = xmbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(xmb.d, i16);
                }
                int i17 = xmbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(xmb.e, i17);
                }
                int i18 = xmbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(xmb.f, i18);
                }
                return bundle5;
            case 10:
                kz6 kz6Var = (kz6) obj;
                kz6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(kz6.h, kz6Var.a);
                String str15 = kz6Var.b;
                if (str15 != null) {
                    bundle6.putString(kz6.i, str15);
                }
                String str16 = kz6Var.c;
                if (str16 != null) {
                    bundle6.putString(kz6.j, str16);
                }
                int i19 = kz6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(kz6.k, i19);
                }
                int i20 = kz6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(kz6.l, i20);
                }
                String str17 = kz6Var.f;
                if (str17 != null) {
                    bundle6.putString(kz6.m, str17);
                }
                String str18 = kz6Var.g;
                if (str18 != null) {
                    bundle6.putString(kz6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(kz6.h);
                uri.getClass();
                String string3 = bundle7.getString(kz6.i);
                String string4 = bundle7.getString(kz6.j);
                int i21 = bundle7.getInt(kz6.k, 0);
                int i22 = bundle7.getInt(kz6.l, 0);
                String string5 = bundle7.getString(kz6.m);
                String string6 = bundle7.getString(kz6.n);
                jz6 jz6Var = new jz6();
                jz6Var.a = uri;
                jz6Var.b = um7.n(string3);
                jz6Var.c = string4;
                jz6Var.d = i21;
                jz6Var.e = i22;
                jz6Var.f = string5;
                jz6Var.g = string6;
                return new kz6(jz6Var);
            case 12:
                String str19 = (String) obj;
                kl1 kl1Var = u67.g;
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
                int i23 = jv5.d;
                if (collection instanceof jv5) {
                    return (jv5) collection;
                }
                boolean z = collection instanceof jv5;
                if (z) {
                    pi9 pi9Var = (pi9) ((jv5) collection);
                    iv5 iv5Var = pi9Var.h;
                    if (iv5Var == null) {
                        iv5Var = new iv5(pi9Var, b3);
                        pi9Var.h = iv5Var;
                    }
                    i4 = iv5Var.size();
                } else {
                    i4 = 11;
                }
                hv5 hv5Var = new hv5();
                hv5Var.b = false;
                dz7 dz7Var = new dz7();
                dz7Var.d(i4);
                hv5Var.a = dz7Var;
                if (z) {
                    jv5 jv5Var = (jv5) collection;
                    dz7 dz7Var2 = jv5Var instanceof pi9 ? ((pi9) jv5Var).e : null;
                    if (dz7Var2 != null) {
                        dz7Var.a(Math.max(dz7Var.c, dz7Var2.c));
                        if (dz7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                m7f.j(i5, dz7Var2.c);
                                Object obj3 = dz7Var2.a[i5];
                                m7f.j(i5, dz7Var2.c);
                                hv5Var.c(dz7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= dz7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        lv5 o = jv5Var.o();
                        dz7 dz7Var3 = hv5Var.a;
                        dz7Var3.a(Math.max(dz7Var3.c, o.size()));
                        for (cz7 cz7Var : jv5Var.o()) {
                            hv5Var.c(cz7Var.a(), cz7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        hv5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(hv5Var.a);
                if (hv5Var.a.c == 0) {
                    return pi9.n;
                }
                hv5Var.b = true;
                return new pi9(hv5Var.a);
            case 14:
                return Long.valueOf(((k73) obj).b);
            case 15:
                return Long.valueOf(((k73) obj).c);
            case 16:
                return zu5.q(a4f.b(((d07) obj).s().b, new y41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                is4 is4Var = is4.Z;
                hs4 hs4Var = new hs4();
                if (bundle8 != null) {
                    ClassLoader classLoader = n41.class.getClassLoader();
                    String str20 = pmc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(is4.a0);
                String str21 = is4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                hs4Var.a = string7;
                String string8 = bundle8.getString(is4.b0);
                String str22 = is4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                hs4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(is4.F0);
                if (parcelableArrayList2 == null) {
                    xu5 xu5Var = zu5.b;
                    f3 = ji9.e;
                } else {
                    wu5 p = zu5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(l56.c);
                        String string10 = bundle9.getString(l56.d);
                        string10.getClass();
                        p.c(new l56(string9, string10));
                    }
                    f3 = p.f();
                }
                hs4Var.c = zu5.q(f3);
                String string11 = bundle8.getString(is4.c0);
                String str23 = is4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                hs4Var.d = string11;
                hs4Var.e = bundle8.getInt(is4.d0, is4Var.e);
                hs4Var.f = bundle8.getInt(is4.e0, is4Var.f);
                hs4Var.g = bundle8.getFloat(is4.O0, is4Var.g);
                hs4Var.h = bundle8.getInt(is4.G0, is4Var.h);
                hs4Var.i = bundle8.getInt(is4.f0, is4Var.i);
                hs4Var.j = bundle8.getInt(is4.g0, is4Var.j);
                String string12 = bundle8.getString(is4.h0);
                String str24 = is4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                hs4Var.k = string12;
                String string13 = bundle8.getString(is4.K0);
                String str25 = is4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                hs4Var.m = string13;
                String string14 = bundle8.getString(is4.i0);
                String str26 = is4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                hs4Var.r = um7.n(string14);
                String string15 = bundle8.getString(is4.j0);
                String str27 = is4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                hs4Var.s = um7.n(string15);
                hs4Var.t = bundle8.getInt(is4.k0, is4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(is4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(is4.q0, is4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        hs4Var.v = arrayList2;
                        hs4Var.w = (hu3) bundle8.getParcelable(is4.m0);
                        hs4Var.x = bundle8.getLong(is4.n0, is4Var.y);
                        hs4Var.z = bundle8.getInt(is4.o0, is4Var.A);
                        hs4Var.A = bundle8.getInt(is4.p0, is4Var.B);
                        hs4Var.B = bundle8.getInt(is4.N0, is4Var.C);
                        hs4Var.C = bundle8.getInt(is4.I0, is4Var.D);
                        hs4Var.D = bundle8.getInt(is4.J0, is4Var.E);
                        hs4Var.a(f8);
                        hs4Var.F = bundle8.getInt(is4.r0, is4Var.G);
                        hs4Var.G = bundle8.getBoolean(is4.M0, is4Var.H);
                        hs4Var.H = bundle8.getFloat(is4.s0, is4Var.I);
                        hs4Var.I = bundle8.getByteArray(is4.t0);
                        hs4Var.J = bundle8.getInt(is4.u0, is4Var.K);
                        hs4Var.L = bundle8.getInt(is4.H0, is4Var.M);
                        Bundle bundle10 = bundle8.getBundle(is4.v0);
                        if (bundle10 != null) {
                            hs4Var.K = new no2(bundle10.getInt(no2.i, -1), bundle10.getInt(no2.j, -1), bundle10.getInt(no2.k, -1), bundle10.getByteArray(no2.l), bundle10.getInt(no2.m, -1), bundle10.getInt(no2.n, -1));
                        }
                        hs4Var.M = bundle8.getInt(is4.w0, is4Var.N);
                        hs4Var.N = bundle8.getInt(is4.L0, is4Var.O);
                        hs4Var.O = bundle8.getInt(is4.x0, is4Var.P);
                        hs4Var.P = bundle8.getInt(is4.y0, is4Var.Q);
                        hs4Var.Q = bundle8.getInt(is4.z0, is4Var.R);
                        hs4Var.R = bundle8.getInt(is4.A0, is4Var.S);
                        hs4Var.S = bundle8.getInt(is4.B0, is4Var.T);
                        hs4Var.U = bundle8.getInt(is4.D0, is4Var.V);
                        hs4Var.V = bundle8.getInt(is4.E0, is4Var.W);
                        hs4Var.W = bundle8.getInt(is4.C0, is4Var.X);
                        return new is4(hs4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((bcc) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(hcc.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(bcc.f);
                if (parcelableArrayList3 == null) {
                    xu5 xu5Var2 = zu5.b;
                    b = ji9.e;
                } else {
                    b = n41.b(new y41((byte) 17), parcelableArrayList3);
                }
                bcc bccVar = new bcc(bundle12.getString(bcc.g, ""), (is4[]) b.toArray(new is4[0]));
                int[] intArray = bundle11.getIntArray(hcc.d);
                intArray.getClass();
                return new hcc(bccVar, h1f.a(intArray));
            default:
                mcc mccVar = (mcc) obj;
                mccVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(mcc.f, mccVar.b.c());
                bundle13.putIntArray(mcc.g, mccVar.d);
                bundle13.putBooleanArray(mcc.h, mccVar.e);
                bundle13.putBoolean(mcc.i, mccVar.c);
                return bundle13;
        }
    }
}
