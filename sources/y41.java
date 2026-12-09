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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class y41 implements pv4 {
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
    @Override // pv4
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
        mh9 f3;
        mh9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((ma4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(v63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(v63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(x73.a);
                            int i8 = bundle2.getInt(x73.b);
                            int i9 = bundle2.getInt(x73.c);
                            int i10 = bundle2.getInt(x73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(x73.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(tz9.c);
                                string.getClass();
                                charSequence2.setSpan(new tz9(string, bundle3.getInt(tz9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new utb(bundle3.getInt(utb.d), bundle3.getInt(utb.e), bundle3.getInt(utb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new nn5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(uwc.b);
                                string2.getClass();
                                charSequence2.setSpan(new uwc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(v63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(v63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(v63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(v63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = v63.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = v63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = v63.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = v63.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = v63.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = v63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = v63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = v63.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = v63.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = v63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(v63.I, false) ? 0 : b3;
                                        str3 = v63.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = v63.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = v63.L;
                                        return new v63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = v63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = v63.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = v63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(v63.I, false)) {
                                }
                                str3 = v63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = v63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = v63.L;
                                return new v63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = v63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = v63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = v63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = v63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = v63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = v63.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = v63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(v63.I, false)) {
                        }
                        str3 = v63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = v63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = v63.L;
                        return new v63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = v63.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = v63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = v63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = v63.C;
                if (bundle.containsKey(str822)) {
                }
                str = v63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = v63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = v63.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = v63.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(v63.I, false)) {
                }
                str3 = v63.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = v63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = v63.L;
                return new v63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((v63) obj).r);
            case 3:
                long j = ((y63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return cu5.u(Integer.valueOf(((uj2) obj).a));
            case 5:
                gac gacVar = (gac) obj;
                gacVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = gac.e;
                mh9 mh9Var = gacVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(mh9Var.d);
                au5 listIterator = mh9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((fac) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new nc3((ipb) obj);
            case 7:
                p46 p46Var = (p46) obj;
                return p46Var.a + ": " + p46Var.b;
            case 8:
                in5 in5Var = (in5) obj;
                in5Var.f();
                return cu5.q(z1f.b(in5Var.Z.b, new y41(b2)));
            case 9:
                glb glbVar = (glb) obj;
                glbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = glbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(glb.d, i16);
                }
                int i17 = glbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(glb.e, i17);
                }
                int i18 = glbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(glb.f, i18);
                }
                return bundle5;
            case 10:
                xy6 xy6Var = (xy6) obj;
                xy6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(xy6.h, xy6Var.a);
                String str15 = xy6Var.b;
                if (str15 != null) {
                    bundle6.putString(xy6.i, str15);
                }
                String str16 = xy6Var.c;
                if (str16 != null) {
                    bundle6.putString(xy6.j, str16);
                }
                int i19 = xy6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(xy6.k, i19);
                }
                int i20 = xy6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(xy6.l, i20);
                }
                String str17 = xy6Var.f;
                if (str17 != null) {
                    bundle6.putString(xy6.m, str17);
                }
                String str18 = xy6Var.g;
                if (str18 != null) {
                    bundle6.putString(xy6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(xy6.h);
                uri.getClass();
                String string3 = bundle7.getString(xy6.i);
                String string4 = bundle7.getString(xy6.j);
                int i21 = bundle7.getInt(xy6.k, 0);
                int i22 = bundle7.getInt(xy6.l, 0);
                String string5 = bundle7.getString(xy6.m);
                String string6 = bundle7.getString(xy6.n);
                wy6 wy6Var = new wy6();
                wy6Var.a = uri;
                wy6Var.b = gm7.n(string3);
                wy6Var.c = string4;
                wy6Var.d = i21;
                wy6Var.e = i22;
                wy6Var.f = string5;
                wy6Var.g = string6;
                return new xy6(wy6Var);
            case 12:
                String str19 = (String) obj;
                kl1 kl1Var = h67.g;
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
                int i23 = mu5.d;
                if (collection instanceof mu5) {
                    return (mu5) collection;
                }
                boolean z = collection instanceof mu5;
                if (z) {
                    sh9 sh9Var = (sh9) ((mu5) collection);
                    lu5 lu5Var = sh9Var.h;
                    if (lu5Var == null) {
                        lu5Var = new lu5(sh9Var, b3);
                        sh9Var.h = lu5Var;
                    }
                    i4 = lu5Var.size();
                } else {
                    i4 = 11;
                }
                ku5 ku5Var = new ku5();
                ku5Var.b = false;
                py7 py7Var = new py7();
                py7Var.d(i4);
                ku5Var.a = py7Var;
                if (z) {
                    mu5 mu5Var = (mu5) collection;
                    py7 py7Var2 = mu5Var instanceof sh9 ? ((sh9) mu5Var).e : null;
                    if (py7Var2 != null) {
                        py7Var.a(Math.max(py7Var.c, py7Var2.c));
                        if (py7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                p5f.j(i5, py7Var2.c);
                                Object obj3 = py7Var2.a[i5];
                                p5f.j(i5, py7Var2.c);
                                ku5Var.c(py7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= py7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        ou5 o = mu5Var.o();
                        py7 py7Var3 = ku5Var.a;
                        py7Var3.a(Math.max(py7Var3.c, o.size()));
                        for (oy7 oy7Var : mu5Var.o()) {
                            ku5Var.c(oy7Var.a(), oy7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ku5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ku5Var.a);
                if (ku5Var.a.c == 0) {
                    return sh9.n;
                }
                ku5Var.b = true;
                return new sh9(ku5Var.a);
            case 14:
                return Long.valueOf(((y63) obj).b);
            case 15:
                return Long.valueOf(((y63) obj).c);
            case 16:
                return cu5.q(z1f.b(((qz6) obj).r().b, new y41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                ur4 ur4Var = ur4.Z;
                tr4 tr4Var = new tr4();
                if (bundle8 != null) {
                    ClassLoader classLoader = n41.class.getClassLoader();
                    String str20 = wkc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(ur4.a0);
                String str21 = ur4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                tr4Var.a = string7;
                String string8 = bundle8.getString(ur4.b0);
                String str22 = ur4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                tr4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(ur4.F0);
                if (parcelableArrayList2 == null) {
                    au5 au5Var = cu5.b;
                    f3 = mh9.e;
                } else {
                    zt5 p = cu5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(p46.c);
                        String string10 = bundle9.getString(p46.d);
                        string10.getClass();
                        p.c(new p46(string9, string10));
                    }
                    f3 = p.f();
                }
                tr4Var.c = cu5.q(f3);
                String string11 = bundle8.getString(ur4.c0);
                String str23 = ur4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                tr4Var.d = string11;
                tr4Var.e = bundle8.getInt(ur4.d0, ur4Var.e);
                tr4Var.f = bundle8.getInt(ur4.e0, ur4Var.f);
                tr4Var.g = bundle8.getFloat(ur4.O0, ur4Var.g);
                tr4Var.h = bundle8.getInt(ur4.G0, ur4Var.h);
                tr4Var.i = bundle8.getInt(ur4.f0, ur4Var.i);
                tr4Var.j = bundle8.getInt(ur4.g0, ur4Var.j);
                String string12 = bundle8.getString(ur4.h0);
                String str24 = ur4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                tr4Var.k = string12;
                String string13 = bundle8.getString(ur4.K0);
                String str25 = ur4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                tr4Var.m = string13;
                String string14 = bundle8.getString(ur4.i0);
                String str26 = ur4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                tr4Var.r = gm7.n(string14);
                String string15 = bundle8.getString(ur4.j0);
                String str27 = ur4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                tr4Var.s = gm7.n(string15);
                tr4Var.t = bundle8.getInt(ur4.k0, ur4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(ur4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(ur4.q0, ur4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        tr4Var.v = arrayList2;
                        tr4Var.w = (st3) bundle8.getParcelable(ur4.m0);
                        tr4Var.x = bundle8.getLong(ur4.n0, ur4Var.y);
                        tr4Var.z = bundle8.getInt(ur4.o0, ur4Var.A);
                        tr4Var.A = bundle8.getInt(ur4.p0, ur4Var.B);
                        tr4Var.B = bundle8.getInt(ur4.N0, ur4Var.C);
                        tr4Var.C = bundle8.getInt(ur4.I0, ur4Var.D);
                        tr4Var.D = bundle8.getInt(ur4.J0, ur4Var.E);
                        tr4Var.a(f8);
                        tr4Var.F = bundle8.getInt(ur4.r0, ur4Var.G);
                        tr4Var.G = bundle8.getBoolean(ur4.M0, ur4Var.H);
                        tr4Var.H = bundle8.getFloat(ur4.s0, ur4Var.I);
                        tr4Var.I = bundle8.getByteArray(ur4.t0);
                        tr4Var.J = bundle8.getInt(ur4.u0, ur4Var.K);
                        tr4Var.L = bundle8.getInt(ur4.H0, ur4Var.M);
                        Bundle bundle10 = bundle8.getBundle(ur4.v0);
                        if (bundle10 != null) {
                            tr4Var.K = new bo2(bundle10.getInt(bo2.i, -1), bundle10.getInt(bo2.j, -1), bundle10.getInt(bo2.k, -1), bundle10.getByteArray(bo2.l), bundle10.getInt(bo2.m, -1), bundle10.getInt(bo2.n, -1));
                        }
                        tr4Var.M = bundle8.getInt(ur4.w0, ur4Var.N);
                        tr4Var.N = bundle8.getInt(ur4.L0, ur4Var.O);
                        tr4Var.O = bundle8.getInt(ur4.x0, ur4Var.P);
                        tr4Var.P = bundle8.getInt(ur4.y0, ur4Var.Q);
                        tr4Var.Q = bundle8.getInt(ur4.z0, ur4Var.R);
                        tr4Var.R = bundle8.getInt(ur4.A0, ur4Var.S);
                        tr4Var.S = bundle8.getInt(ur4.B0, ur4Var.T);
                        tr4Var.U = bundle8.getInt(ur4.D0, ur4Var.V);
                        tr4Var.V = bundle8.getInt(ur4.E0, ur4Var.W);
                        tr4Var.W = bundle8.getInt(ur4.C0, ur4Var.X);
                        return new ur4(tr4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((fac) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(lac.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(fac.f);
                if (parcelableArrayList3 == null) {
                    au5 au5Var2 = cu5.b;
                    b = mh9.e;
                } else {
                    b = n41.b(new y41((byte) 17), parcelableArrayList3);
                }
                fac facVar = new fac(bundle12.getString(fac.g, ""), (ur4[]) b.toArray(new ur4[0]));
                int[] intArray = bundle11.getIntArray(lac.d);
                intArray.getClass();
                return new lac(facVar, jze.a(intArray));
            default:
                qac qacVar = (qac) obj;
                qacVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(qac.f, qacVar.b.c());
                bundle13.putIntArray(qac.g, qacVar.d);
                bundle13.putBooleanArray(qac.h, qacVar.e);
                bundle13.putBoolean(qac.i, qacVar.c);
                return bundle13;
        }
    }
}
