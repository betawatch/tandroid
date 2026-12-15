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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class y41 implements aw4 {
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
    @Override // aw4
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
        fi9 f3;
        fi9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((za4) obj).a().getClass().getSimpleName();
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
                                String string = bundle3.getString(p0a.c);
                                string.getClass();
                                charSequence2.setSpan(new p0a(string, bundle3.getInt(p0a.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new dvb(bundle3.getInt(dvb.d), bundle3.getInt(dvb.e), bundle3.getInt(dvb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new ho5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(eyc.b);
                                string2.getClass();
                                charSequence2.setSpan(new eyc(string2), i7, i8, i9);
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
                return wu5.u(Integer.valueOf(((gk2) obj).a));
            case 5:
                tbc tbcVar = (tbc) obj;
                tbcVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = tbc.e;
                fi9 fi9Var = tbcVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(fi9Var.d);
                uu5 listIterator = fi9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((sbc) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new zc3((pqb) obj);
            case 7:
                i56 i56Var = (i56) obj;
                return i56Var.a + ": " + i56Var.b;
            case 8:
                co5 co5Var = (co5) obj;
                co5Var.b();
                return wu5.q(o3f.b(co5Var.Z.b, new y41(b2)));
            case 9:
                nmb nmbVar = (nmb) obj;
                nmbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = nmbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(nmb.d, i16);
                }
                int i17 = nmbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(nmb.e, i17);
                }
                int i18 = nmbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(nmb.f, i18);
                }
                return bundle5;
            case 10:
                gz6 gz6Var = (gz6) obj;
                gz6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(gz6.h, gz6Var.a);
                String str15 = gz6Var.b;
                if (str15 != null) {
                    bundle6.putString(gz6.i, str15);
                }
                String str16 = gz6Var.c;
                if (str16 != null) {
                    bundle6.putString(gz6.j, str16);
                }
                int i19 = gz6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(gz6.k, i19);
                }
                int i20 = gz6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(gz6.l, i20);
                }
                String str17 = gz6Var.f;
                if (str17 != null) {
                    bundle6.putString(gz6.m, str17);
                }
                String str18 = gz6Var.g;
                if (str18 != null) {
                    bundle6.putString(gz6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(gz6.h);
                uri.getClass();
                String string3 = bundle7.getString(gz6.i);
                String string4 = bundle7.getString(gz6.j);
                int i21 = bundle7.getInt(gz6.k, 0);
                int i22 = bundle7.getInt(gz6.l, 0);
                String string5 = bundle7.getString(gz6.m);
                String string6 = bundle7.getString(gz6.n);
                fz6 fz6Var = new fz6();
                fz6Var.a = uri;
                fz6Var.b = qm7.n(string3);
                fz6Var.c = string4;
                fz6Var.d = i21;
                fz6Var.e = i22;
                fz6Var.f = string5;
                fz6Var.g = string6;
                return new gz6(fz6Var);
            case 12:
                String str19 = (String) obj;
                kl1 kl1Var = q67.g;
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
                int i23 = gv5.d;
                if (collection instanceof gv5) {
                    return (gv5) collection;
                }
                boolean z = collection instanceof gv5;
                if (z) {
                    li9 li9Var = (li9) ((gv5) collection);
                    fv5 fv5Var = li9Var.h;
                    if (fv5Var == null) {
                        fv5Var = new fv5(li9Var, b3);
                        li9Var.h = fv5Var;
                    }
                    i4 = fv5Var.size();
                } else {
                    i4 = 11;
                }
                ev5 ev5Var = new ev5();
                ev5Var.b = false;
                zy7 zy7Var = new zy7();
                zy7Var.d(i4);
                ev5Var.a = zy7Var;
                if (z) {
                    gv5 gv5Var = (gv5) collection;
                    zy7 zy7Var2 = gv5Var instanceof li9 ? ((li9) gv5Var).e : null;
                    if (zy7Var2 != null) {
                        zy7Var.a(Math.max(zy7Var.c, zy7Var2.c));
                        if (zy7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                a7f.j(i5, zy7Var2.c);
                                Object obj3 = zy7Var2.a[i5];
                                a7f.j(i5, zy7Var2.c);
                                ev5Var.c(zy7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= zy7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        iv5 o = gv5Var.o();
                        zy7 zy7Var3 = ev5Var.a;
                        zy7Var3.a(Math.max(zy7Var3.c, o.size()));
                        for (yy7 yy7Var : gv5Var.o()) {
                            ev5Var.c(yy7Var.a(), yy7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ev5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ev5Var.a);
                if (ev5Var.a.c == 0) {
                    return li9.n;
                }
                ev5Var.b = true;
                return new li9(ev5Var.a);
            case 14:
                return Long.valueOf(((k73) obj).b);
            case 15:
                return Long.valueOf(((k73) obj).c);
            case 16:
                return wu5.q(o3f.b(((zz6) obj).s().b, new y41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                fs4 fs4Var = fs4.Z;
                es4 es4Var = new es4();
                if (bundle8 != null) {
                    ClassLoader classLoader = n41.class.getClassLoader();
                    String str20 = gmc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(fs4.a0);
                String str21 = fs4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                es4Var.a = string7;
                String string8 = bundle8.getString(fs4.b0);
                String str22 = fs4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                es4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(fs4.F0);
                if (parcelableArrayList2 == null) {
                    uu5 uu5Var = wu5.b;
                    f3 = fi9.e;
                } else {
                    tu5 p = wu5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(i56.c);
                        String string10 = bundle9.getString(i56.d);
                        string10.getClass();
                        p.c(new i56(string9, string10));
                    }
                    f3 = p.f();
                }
                es4Var.c = wu5.q(f3);
                String string11 = bundle8.getString(fs4.c0);
                String str23 = fs4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                es4Var.d = string11;
                es4Var.e = bundle8.getInt(fs4.d0, fs4Var.e);
                es4Var.f = bundle8.getInt(fs4.e0, fs4Var.f);
                es4Var.g = bundle8.getFloat(fs4.O0, fs4Var.g);
                es4Var.h = bundle8.getInt(fs4.G0, fs4Var.h);
                es4Var.i = bundle8.getInt(fs4.f0, fs4Var.i);
                es4Var.j = bundle8.getInt(fs4.g0, fs4Var.j);
                String string12 = bundle8.getString(fs4.h0);
                String str24 = fs4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                es4Var.k = string12;
                String string13 = bundle8.getString(fs4.K0);
                String str25 = fs4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                es4Var.m = string13;
                String string14 = bundle8.getString(fs4.i0);
                String str26 = fs4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                es4Var.r = qm7.n(string14);
                String string15 = bundle8.getString(fs4.j0);
                String str27 = fs4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                es4Var.s = qm7.n(string15);
                es4Var.t = bundle8.getInt(fs4.k0, fs4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(fs4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(fs4.q0, fs4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        es4Var.v = arrayList2;
                        es4Var.w = (eu3) bundle8.getParcelable(fs4.m0);
                        es4Var.x = bundle8.getLong(fs4.n0, fs4Var.y);
                        es4Var.z = bundle8.getInt(fs4.o0, fs4Var.A);
                        es4Var.A = bundle8.getInt(fs4.p0, fs4Var.B);
                        es4Var.B = bundle8.getInt(fs4.N0, fs4Var.C);
                        es4Var.C = bundle8.getInt(fs4.I0, fs4Var.D);
                        es4Var.D = bundle8.getInt(fs4.J0, fs4Var.E);
                        es4Var.a(f8);
                        es4Var.F = bundle8.getInt(fs4.r0, fs4Var.G);
                        es4Var.G = bundle8.getBoolean(fs4.M0, fs4Var.H);
                        es4Var.H = bundle8.getFloat(fs4.s0, fs4Var.I);
                        es4Var.I = bundle8.getByteArray(fs4.t0);
                        es4Var.J = bundle8.getInt(fs4.u0, fs4Var.K);
                        es4Var.L = bundle8.getInt(fs4.H0, fs4Var.M);
                        Bundle bundle10 = bundle8.getBundle(fs4.v0);
                        if (bundle10 != null) {
                            es4Var.K = new no2(bundle10.getInt(no2.i, -1), bundle10.getInt(no2.j, -1), bundle10.getInt(no2.k, -1), bundle10.getByteArray(no2.l), bundle10.getInt(no2.m, -1), bundle10.getInt(no2.n, -1));
                        }
                        es4Var.M = bundle8.getInt(fs4.w0, fs4Var.N);
                        es4Var.N = bundle8.getInt(fs4.L0, fs4Var.O);
                        es4Var.O = bundle8.getInt(fs4.x0, fs4Var.P);
                        es4Var.P = bundle8.getInt(fs4.y0, fs4Var.Q);
                        es4Var.Q = bundle8.getInt(fs4.z0, fs4Var.R);
                        es4Var.R = bundle8.getInt(fs4.A0, fs4Var.S);
                        es4Var.S = bundle8.getInt(fs4.B0, fs4Var.T);
                        es4Var.U = bundle8.getInt(fs4.D0, fs4Var.V);
                        es4Var.V = bundle8.getInt(fs4.E0, fs4Var.W);
                        es4Var.W = bundle8.getInt(fs4.C0, fs4Var.X);
                        return new fs4(es4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((sbc) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(ybc.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(sbc.f);
                if (parcelableArrayList3 == null) {
                    uu5 uu5Var2 = wu5.b;
                    b = fi9.e;
                } else {
                    b = n41.b(new y41((byte) 17), parcelableArrayList3);
                }
                sbc sbcVar = new sbc(bundle12.getString(sbc.g, ""), (fs4[]) b.toArray(new fs4[0]));
                int[] intArray = bundle11.getIntArray(ybc.d);
                intArray.getClass();
                return new ybc(sbcVar, v0f.a(intArray));
            default:
                dcc dccVar = (dcc) obj;
                dccVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(dcc.f, dccVar.b.c());
                bundle13.putIntArray(dcc.g, dccVar.d);
                bundle13.putBooleanArray(dcc.h, dccVar.e);
                bundle13.putBoolean(dcc.i, dccVar.c);
                return bundle13;
        }
    }
}
