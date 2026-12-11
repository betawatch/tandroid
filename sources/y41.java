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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class y41 implements nv4 {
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
    @Override // nv4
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
        dh9 f3;
        dh9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((la4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(t63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(t63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(v73.a);
                            int i8 = bundle2.getInt(v73.b);
                            int i9 = bundle2.getInt(v73.c);
                            int i10 = bundle2.getInt(v73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(v73.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(kz9.c);
                                string.getClass();
                                charSequence2.setSpan(new kz9(string, bundle3.getInt(kz9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new ptb(bundle3.getInt(ptb.d), bundle3.getInt(ptb.e), bundle3.getInt(ptb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new mn5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(lwc.b);
                                string2.getClass();
                                charSequence2.setSpan(new lwc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(t63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(t63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(t63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(t63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = t63.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = t63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = t63.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = t63.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = t63.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = t63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = t63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = t63.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = t63.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = t63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(t63.I, false) ? 0 : b3;
                                        str3 = t63.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = t63.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = t63.L;
                                        return new t63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = t63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = t63.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = t63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(t63.I, false)) {
                                }
                                str3 = t63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = t63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = t63.L;
                                return new t63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = t63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = t63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = t63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = t63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = t63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = t63.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = t63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(t63.I, false)) {
                        }
                        str3 = t63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = t63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = t63.L;
                        return new t63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = t63.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = t63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = t63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = t63.C;
                if (bundle.containsKey(str822)) {
                }
                str = t63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = t63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = t63.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = t63.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(t63.I, false)) {
                }
                str3 = t63.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = t63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = t63.L;
                return new t63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((t63) obj).r);
            case 3:
                long j = ((w63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return bu5.u(Integer.valueOf(((uj2) obj).a));
            case 5:
                aac aacVar = (aac) obj;
                aacVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = aac.e;
                dh9 dh9Var = aacVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(dh9Var.d);
                zt5 listIterator = dh9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((z9c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new lc3((epb) obj);
            case 7:
                m46 m46Var = (m46) obj;
                return m46Var.a + ": " + m46Var.b;
            case 8:
                hn5 hn5Var = (hn5) obj;
                hn5Var.f();
                return bu5.q(q1f.b(hn5Var.Z.b, new y41(b2)));
            case 9:
                blb blbVar = (blb) obj;
                blbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = blbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(blb.d, i16);
                }
                int i17 = blbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(blb.e, i17);
                }
                int i18 = blbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(blb.f, i18);
                }
                return bundle5;
            case 10:
                ly6 ly6Var = (ly6) obj;
                ly6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(ly6.h, ly6Var.a);
                String str15 = ly6Var.b;
                if (str15 != null) {
                    bundle6.putString(ly6.i, str15);
                }
                String str16 = ly6Var.c;
                if (str16 != null) {
                    bundle6.putString(ly6.j, str16);
                }
                int i19 = ly6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(ly6.k, i19);
                }
                int i20 = ly6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(ly6.l, i20);
                }
                String str17 = ly6Var.f;
                if (str17 != null) {
                    bundle6.putString(ly6.m, str17);
                }
                String str18 = ly6Var.g;
                if (str18 != null) {
                    bundle6.putString(ly6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(ly6.h);
                uri.getClass();
                String string3 = bundle7.getString(ly6.i);
                String string4 = bundle7.getString(ly6.j);
                int i21 = bundle7.getInt(ly6.k, 0);
                int i22 = bundle7.getInt(ly6.l, 0);
                String string5 = bundle7.getString(ly6.m);
                String string6 = bundle7.getString(ly6.n);
                ky6 ky6Var = new ky6();
                ky6Var.a = uri;
                ky6Var.b = tl7.n(string3);
                ky6Var.c = string4;
                ky6Var.d = i21;
                ky6Var.e = i22;
                ky6Var.f = string5;
                ky6Var.g = string6;
                return new ly6(ky6Var);
            case 12:
                String str19 = (String) obj;
                hl1 hl1Var = v57.g;
                hl1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (hl1Var.b(str19.charAt(length))) {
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
                int i23 = lu5.d;
                if (collection instanceof lu5) {
                    return (lu5) collection;
                }
                boolean z = collection instanceof lu5;
                if (z) {
                    jh9 jh9Var = (jh9) ((lu5) collection);
                    ku5 ku5Var = jh9Var.h;
                    if (ku5Var == null) {
                        ku5Var = new ku5(jh9Var, b3);
                        jh9Var.h = ku5Var;
                    }
                    i4 = ku5Var.size();
                } else {
                    i4 = 11;
                }
                ju5 ju5Var = new ju5();
                ju5Var.b = false;
                cy7 cy7Var = new cy7();
                cy7Var.d(i4);
                ju5Var.a = cy7Var;
                if (z) {
                    lu5 lu5Var = (lu5) collection;
                    cy7 cy7Var2 = lu5Var instanceof jh9 ? ((jh9) lu5Var).e : null;
                    if (cy7Var2 != null) {
                        cy7Var.a(Math.max(cy7Var.c, cy7Var2.c));
                        if (cy7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                g5f.j(i5, cy7Var2.c);
                                Object obj3 = cy7Var2.a[i5];
                                g5f.j(i5, cy7Var2.c);
                                ju5Var.c(cy7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= cy7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        nu5 o = lu5Var.o();
                        cy7 cy7Var3 = ju5Var.a;
                        cy7Var3.a(Math.max(cy7Var3.c, o.size()));
                        for (by7 by7Var : lu5Var.o()) {
                            ju5Var.c(by7Var.a(), by7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ju5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ju5Var.a);
                if (ju5Var.a.c == 0) {
                    return jh9.n;
                }
                ju5Var.b = true;
                return new jh9(ju5Var.a);
            case 14:
                return Long.valueOf(((w63) obj).b);
            case 15:
                return Long.valueOf(((w63) obj).c);
            case 16:
                return bu5.q(q1f.b(((ez6) obj).q().b, new y41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                sr4 sr4Var = sr4.Z;
                rr4 rr4Var = new rr4();
                if (bundle8 != null) {
                    ClassLoader classLoader = n41.class.getClassLoader();
                    String str20 = nkc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(sr4.a0);
                String str21 = sr4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                rr4Var.a = string7;
                String string8 = bundle8.getString(sr4.b0);
                String str22 = sr4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                rr4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(sr4.F0);
                if (parcelableArrayList2 == null) {
                    zt5 zt5Var = bu5.b;
                    f3 = dh9.e;
                } else {
                    yt5 p = bu5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(m46.c);
                        String string10 = bundle9.getString(m46.d);
                        string10.getClass();
                        p.c(new m46(string9, string10));
                    }
                    f3 = p.f();
                }
                rr4Var.c = bu5.q(f3);
                String string11 = bundle8.getString(sr4.c0);
                String str23 = sr4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                rr4Var.d = string11;
                rr4Var.e = bundle8.getInt(sr4.d0, sr4Var.e);
                rr4Var.f = bundle8.getInt(sr4.e0, sr4Var.f);
                rr4Var.g = bundle8.getFloat(sr4.O0, sr4Var.g);
                rr4Var.h = bundle8.getInt(sr4.G0, sr4Var.h);
                rr4Var.i = bundle8.getInt(sr4.f0, sr4Var.i);
                rr4Var.j = bundle8.getInt(sr4.g0, sr4Var.j);
                String string12 = bundle8.getString(sr4.h0);
                String str24 = sr4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                rr4Var.k = string12;
                String string13 = bundle8.getString(sr4.K0);
                String str25 = sr4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                rr4Var.m = string13;
                String string14 = bundle8.getString(sr4.i0);
                String str26 = sr4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                rr4Var.r = tl7.n(string14);
                String string15 = bundle8.getString(sr4.j0);
                String str27 = sr4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                rr4Var.s = tl7.n(string15);
                rr4Var.t = bundle8.getInt(sr4.k0, sr4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(sr4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(sr4.q0, sr4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        rr4Var.v = arrayList2;
                        rr4Var.w = (qt3) bundle8.getParcelable(sr4.m0);
                        rr4Var.x = bundle8.getLong(sr4.n0, sr4Var.y);
                        rr4Var.z = bundle8.getInt(sr4.o0, sr4Var.A);
                        rr4Var.A = bundle8.getInt(sr4.p0, sr4Var.B);
                        rr4Var.B = bundle8.getInt(sr4.N0, sr4Var.C);
                        rr4Var.C = bundle8.getInt(sr4.I0, sr4Var.D);
                        rr4Var.D = bundle8.getInt(sr4.J0, sr4Var.E);
                        rr4Var.a(f8);
                        rr4Var.F = bundle8.getInt(sr4.r0, sr4Var.G);
                        rr4Var.G = bundle8.getBoolean(sr4.M0, sr4Var.H);
                        rr4Var.H = bundle8.getFloat(sr4.s0, sr4Var.I);
                        rr4Var.I = bundle8.getByteArray(sr4.t0);
                        rr4Var.J = bundle8.getInt(sr4.u0, sr4Var.K);
                        rr4Var.L = bundle8.getInt(sr4.H0, sr4Var.M);
                        Bundle bundle10 = bundle8.getBundle(sr4.v0);
                        if (bundle10 != null) {
                            rr4Var.K = new bo2(bundle10.getInt(bo2.i, -1), bundle10.getInt(bo2.j, -1), bundle10.getInt(bo2.k, -1), bundle10.getByteArray(bo2.l), bundle10.getInt(bo2.m, -1), bundle10.getInt(bo2.n, -1));
                        }
                        rr4Var.M = bundle8.getInt(sr4.w0, sr4Var.N);
                        rr4Var.N = bundle8.getInt(sr4.L0, sr4Var.O);
                        rr4Var.O = bundle8.getInt(sr4.x0, sr4Var.P);
                        rr4Var.P = bundle8.getInt(sr4.y0, sr4Var.Q);
                        rr4Var.Q = bundle8.getInt(sr4.z0, sr4Var.R);
                        rr4Var.R = bundle8.getInt(sr4.A0, sr4Var.S);
                        rr4Var.S = bundle8.getInt(sr4.B0, sr4Var.T);
                        rr4Var.U = bundle8.getInt(sr4.D0, sr4Var.V);
                        rr4Var.V = bundle8.getInt(sr4.E0, sr4Var.W);
                        rr4Var.W = bundle8.getInt(sr4.C0, sr4Var.X);
                        return new sr4(rr4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((z9c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(fac.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(z9c.f);
                if (parcelableArrayList3 == null) {
                    zt5 zt5Var2 = bu5.b;
                    b = dh9.e;
                } else {
                    b = n41.b(new y41((byte) 17), parcelableArrayList3);
                }
                z9c z9cVar = new z9c(bundle12.getString(z9c.g, ""), (sr4[]) b.toArray(new sr4[0]));
                int[] intArray = bundle11.getIntArray(fac.d);
                intArray.getClass();
                return new fac(z9cVar, aze.a(intArray));
            default:
                kac kacVar = (kac) obj;
                kacVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(kac.f, kacVar.b.c());
                bundle13.putIntArray(kac.g, kacVar.d);
                bundle13.putBooleanArray(kac.h, kacVar.e);
                bundle13.putBoolean(kac.i, kacVar.c);
                return bundle13;
        }
    }
}
