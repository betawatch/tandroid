// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xr3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(sl0.class, bl5.class, yd4.class, rn5.class, wvb.class, vc6.class, xu5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final hv5 j;
    public final ArrayList k;
    public final tr3 l;
    public final ArrayList n;
    public final LinkedHashSet o;
    public int b = 0;
    public int c = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final LinkedHashMap m = new LinkedHashMap();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(sl0.class, new tl0((byte) 0));
        hashMap.put(bl5.class, new tl0((byte) 2));
        hashMap.put(yd4.class, new tl0((byte) 1));
        hashMap.put(rn5.class, new tl0((byte) 3));
        hashMap.put(wvb.class, new tl0((byte) 8));
        hashMap.put(vc6.class, new tl0((byte) 6));
        hashMap.put(xu5.class, new tl0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public xr3(ArrayList arrayList, hv5 hv5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = hv5Var;
        this.k = arrayList2;
        tr3 tr3Var = new tr3((byte) 0);
        this.l = tr3Var;
        arrayList3.add(tr3Var);
        linkedHashSet.add(tr3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(w58 w58Var) {
        cc6 cc6Var = w58Var.b;
        cc6Var.a();
        ArrayList arrayList = cc6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bc6 bc6Var = (bc6) obj;
            v58 v58Var = w58Var.a;
            bc6Var.g();
            vo6 vo6Var = (vo6) v58Var.e;
            bc6Var.e = vo6Var;
            if (vo6Var != null) {
                vo6Var.f = bc6Var;
            }
            bc6Var.f = v58Var;
            v58Var.e = bc6Var;
            vo6 vo6Var2 = (vo6) v58Var.b;
            bc6Var.b = vo6Var2;
            if (((vo6) bc6Var.e) == null) {
                vo6Var2.c = bc6Var;
            }
            String str = bc6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, bc6Var);
            }
        }
    }

    public final void c() {
        CharSequence subSequence;
        if (this.d) {
            int i = this.b + 1;
            String str = this.a;
            CharSequence subSequence2 = str.subSequence(i, str.length());
            int i2 = 4 - (this.c % 4);
            StringBuilder sb = new StringBuilder(subSequence2.length() + i2);
            for (int i3 = 0; i3 < i2; i3++) {
                sb.append(' ');
            }
            sb.append(subSequence2);
            subSequence = sb.toString();
        } else {
            String str2 = this.a;
            subSequence = str2.subSequence(this.b, str2.length());
        }
        h().a(subSequence);
    }

    public final void d() {
        char charAt = this.a.charAt(this.b);
        int i = this.b + 1;
        if (charAt != '\t') {
            this.b = i;
            this.c++;
        } else {
            this.b = i;
            int i2 = this.c;
            this.c = (4 - (i2 % 4)) + i2;
        }
    }

    public final void e(y1 y1Var) {
        if (h() == y1Var) {
            bh4.v(1, this.n);
        }
        if (y1Var instanceof w58) {
            b((w58) y1Var);
        }
        y1Var.d();
    }

    public final void f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e((y1) arrayList.get(size));
        }
    }

    public final void g() {
        int i = this.b;
        int i2 = this.c;
        this.h = true;
        int length = this.a.length();
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = this.a.charAt(i);
            if (charAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (charAt != ' ') {
                this.h = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.e = i;
        this.f = i2;
        this.g = i2 - this.c;
    }

    public final y1 h() {
        return (y1) k10.g(1, this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0225, code lost:
    
        if (r8 == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x070a, code lost:
    
        r23 = r6;
        r24 = r7;
        k(r25.e);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:229:0x02a1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0635  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        y1 y1Var;
        boolean z;
        byte b;
        wl0 wl0Var;
        int i;
        char charAt;
        int i2;
        zd4 zd4Var;
        wl0 wl0Var2;
        char c;
        cl5 cl5Var;
        byte b2;
        StringBuilder z2;
        int i3;
        int i4;
        byte b3;
        int i5;
        wc6 wc6Var;
        char charAt2;
        wc6 wc6Var2;
        byte b4;
        char charAt3;
        int i6;
        char charAt4;
        byte b5;
        byte b6;
        int i7;
        String str2 = str;
        int length = str2.length();
        byte b7 = 0;
        StringBuilder sb = null;
        for (int i8 = 0; i8 < length; i8++) {
            char charAt5 = str2.charAt(i8);
            if (charAt5 == 0) {
                if (sb == null) {
                    sb = new StringBuilder(length);
                    sb.append((CharSequence) str2, 0, i8);
                }
                sb.append((char) 65533);
            } else if (sb != null) {
                sb.append(charAt5);
            }
        }
        if (sb != null) {
            str2 = sb.toString();
        }
        this.a = str2;
        this.b = 0;
        this.c = 0;
        this.d = false;
        ArrayList arrayList = this.n;
        int i9 = 1;
        for (y1 y1Var2 : arrayList.subList(1, arrayList.size())) {
            g();
            qm2 h = y1Var2.h(this);
            if (h == null) {
                break;
            }
            if (h.c) {
                e(y1Var2);
                return;
            }
            int i10 = h.a;
            if (i10 != -1) {
                k(i10);
            } else {
                int i11 = h.b;
                if (i11 != -1) {
                    j(i11);
                }
            }
            i9++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(i9, arrayList.size()));
        y1 y1Var3 = (y1) arrayList.get(i9 - 1);
        boolean isEmpty = arrayList2.isEmpty();
        boolean z3 = (y1Var3.e() instanceof v58) || y1Var3.f();
        while (true) {
            if (z3) {
                g();
                if (!this.h) {
                    int i12 = 4;
                    if (this.g >= 4 || !Character.isLetter(Character.codePointAt(this.a, this.e))) {
                        wr3 wr3Var = new wr3(y1Var3, b7);
                        ArrayList arrayList3 = this.i;
                        int size = arrayList3.size();
                        int i13 = b7;
                        while (true) {
                            if (i13 < size) {
                                Object obj = arrayList3.get(i13);
                                i13++;
                                byte b8 = ((tl0) obj).a;
                                b = b7;
                                char c2 = '\t';
                                char c3 = ' ';
                                Object obj2 = wr3Var.b;
                                switch (b8) {
                                    case 0:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i14 = this.e;
                                        String str3 = this.a;
                                        i = 4;
                                        if (this.g < 4 && i14 < str3.length() && str3.charAt(i14) == '>') {
                                            int i15 = this.c + this.g;
                                            int i16 = i15 + 1;
                                            String str4 = this.a;
                                            int i17 = i14 + 1;
                                            if (i17 < str4.length() && ((charAt = str4.charAt(i17)) == '\t' || charAt == ' ')) {
                                                i16 = i15 + 2;
                                            }
                                            y1[] y1VarArr = new y1[1];
                                            y1VarArr[b] = new ul0();
                                            wl0Var = new wl0(y1VarArr);
                                            wl0Var.c = i16;
                                            break;
                                        }
                                        wl0Var = null;
                                        break;
                                    case 1:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i18 = this.g;
                                        if (i18 < 4) {
                                            int i19 = this.e;
                                            String str5 = this.a;
                                            int length2 = str5.length();
                                            int i20 = i19;
                                            int i21 = b;
                                            int i22 = i21;
                                            while (true) {
                                                i2 = i19;
                                                if (i20 < length2) {
                                                    char charAt6 = str5.charAt(i20);
                                                    if (charAt6 == '`') {
                                                        i21++;
                                                    } else if (charAt6 == '~') {
                                                        i22++;
                                                    }
                                                    i20++;
                                                    i19 = i2;
                                                }
                                            }
                                            int i23 = 3;
                                            if (i21 >= 3) {
                                                if (i22 == 0) {
                                                    int i24 = i2 + i21;
                                                    int length3 = str5.length();
                                                    while (true) {
                                                        if (i24 < length3) {
                                                            c = '`';
                                                            if (str5.charAt(i24) != '`') {
                                                                i24++;
                                                            }
                                                        } else {
                                                            c = '`';
                                                            i24 = -1;
                                                        }
                                                    }
                                                    if (i24 == -1) {
                                                        zd4Var = new zd4(c, i21, i18);
                                                        if (zd4Var != null) {
                                                            y1[] y1VarArr2 = new y1[1];
                                                            y1VarArr2[b] = zd4Var;
                                                            wl0Var2 = new wl0(y1VarArr2);
                                                            wl0Var2.b = i2 + zd4Var.a.h;
                                                            wl0Var = wl0Var2;
                                                            i = 4;
                                                            break;
                                                        }
                                                    }
                                                    zd4Var = null;
                                                    if (zd4Var != null) {
                                                    }
                                                } else {
                                                    i23 = 3;
                                                }
                                            }
                                            if (i22 >= i23 && i21 == 0) {
                                                zd4Var = new zd4('~', i22, i18);
                                                if (zd4Var != null) {
                                                }
                                            }
                                            zd4Var = null;
                                            if (zd4Var != null) {
                                            }
                                        }
                                        wl0Var = null;
                                        i = 4;
                                    case 2:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            String str6 = this.a;
                                            int i25 = this.e;
                                            int b9 = w4f.b('#', str6, i25, str6.length()) - i25;
                                            if (b9 != 0 && b9 <= 6) {
                                                int i26 = i25 + b9;
                                                if (i26 >= str6.length()) {
                                                    cl5Var = new cl5(b9, "");
                                                } else {
                                                    char charAt7 = str6.charAt(i26);
                                                    char c4 = ' ';
                                                    char c5 = '\t';
                                                    if (charAt7 == ' ' || charAt7 == '\t') {
                                                        int length4 = str6.length() - 1;
                                                        while (true) {
                                                            if (length4 < i26) {
                                                                length4 = i26 - 1;
                                                            } else {
                                                                char charAt8 = str6.charAt(length4);
                                                                if (charAt8 == c5 || charAt8 == c4) {
                                                                    length4--;
                                                                    c5 = '\t';
                                                                    c4 = ' ';
                                                                }
                                                            }
                                                        }
                                                        int i27 = length4;
                                                        while (true) {
                                                            if (i27 < i26) {
                                                                i27 = i26 - 1;
                                                            } else if (str6.charAt(i27) == '#') {
                                                                i27--;
                                                            }
                                                        }
                                                        int i28 = i27;
                                                        while (true) {
                                                            if (i28 >= i26) {
                                                                char charAt9 = str6.charAt(i28);
                                                                int i29 = i28;
                                                                if (charAt9 == '\t' || charAt9 == ' ') {
                                                                    i28 = i29 - 1;
                                                                } else {
                                                                    i3 = i29;
                                                                }
                                                            } else {
                                                                i3 = i26 - 1;
                                                            }
                                                        }
                                                        cl5Var = i3 != i27 ? new cl5(b9, str6.subSequence(i26, i3 + 1).toString()) : new cl5(b9, str6.subSequence(i26, length4 + 1).toString());
                                                    }
                                                }
                                                if (cl5Var == null) {
                                                    y1[] y1VarArr3 = new y1[1];
                                                    y1VarArr3[b] = cl5Var;
                                                    wl0Var2 = new wl0(y1VarArr3);
                                                    wl0Var2.b = str6.length();
                                                } else {
                                                    char charAt10 = str6.charAt(i25);
                                                    if (charAt10 != '-') {
                                                        if (charAt10 == '=') {
                                                            if (w4f.c(w4f.b('=', str6, i25 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                                b2 = 1;
                                                                if (b2 > 0 && (z2 = wr3Var.z()) != null) {
                                                                    y1[] y1VarArr4 = new y1[1];
                                                                    y1VarArr4[b] = new cl5(b2, z2.toString());
                                                                    wl0Var2 = new wl0(y1VarArr4);
                                                                    wl0Var2.b = str6.length();
                                                                    wl0Var2.a = true;
                                                                }
                                                            }
                                                        }
                                                        b2 = b;
                                                        if (b2 > 0) {
                                                            y1[] y1VarArr42 = new y1[1];
                                                            y1VarArr42[b] = new cl5(b2, z2.toString());
                                                            wl0Var2 = new wl0(y1VarArr42);
                                                            wl0Var2.b = str6.length();
                                                            wl0Var2.a = true;
                                                        }
                                                    }
                                                    if (w4f.c(w4f.b('-', str6, i25 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                        b2 = 2;
                                                        if (b2 > 0) {
                                                        }
                                                    }
                                                    b2 = b;
                                                    if (b2 > 0) {
                                                    }
                                                }
                                                wl0Var = wl0Var2;
                                                i = 4;
                                                break;
                                            }
                                            cl5Var = null;
                                            if (cl5Var == null) {
                                            }
                                            wl0Var = wl0Var2;
                                            i = 4;
                                        }
                                        wl0Var = null;
                                        i = 4;
                                        break;
                                    case 3:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i30 = i12;
                                        int i31 = this.e;
                                        String str7 = this.a;
                                        if (this.g < i30 && str7.charAt(i31) == '<') {
                                            for (int i32 = 1; i32 <= 7; i32++) {
                                                if (i32 != 7 || !(((y1) obj2).e() instanceof v58)) {
                                                    Pattern[] patternArr = sn5.e[i32];
                                                    Pattern pattern = patternArr[b];
                                                    Pattern pattern2 = patternArr[1];
                                                    if (pattern.matcher(str7.subSequence(i31, str7.length())).find()) {
                                                        y1[] y1VarArr5 = new y1[1];
                                                        y1VarArr5[b] = new sn5(pattern2);
                                                        wl0Var = new wl0(y1VarArr5);
                                                        wl0Var.b = this.b;
                                                        i = 4;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        wl0Var = null;
                                        i = 4;
                                        break;
                                    case 4:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            i = 4;
                                        } else if (!this.h && !(h().e() instanceof v58)) {
                                            y1[] y1VarArr6 = new y1[1];
                                            y1VarArr6[b] = new cl5();
                                            wl0Var = new wl0(y1VarArr6);
                                            i = 4;
                                            wl0Var.c = this.c + 4;
                                            break;
                                        } else {
                                            i = 4;
                                        }
                                        wl0Var = null;
                                        break;
                                    case 5:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            int i33 = this.e;
                                            String str8 = this.a;
                                            int length5 = str8.length();
                                            int i34 = i33;
                                            while (true) {
                                                if (i34 >= length5) {
                                                    i4 = length5 - i33;
                                                } else if ('$' != str8.charAt(i34)) {
                                                    i4 = i34 - i33;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                            if (i4 >= 2 && w4f.b(' ', str8, i33 + i4, length5) == length5) {
                                                l06 l06Var = new l06(i4);
                                                y1[] y1VarArr7 = new y1[1];
                                                y1VarArr7[b] = l06Var;
                                                wl0Var = new wl0(y1VarArr7);
                                                wl0Var.b = length5 + 1;
                                                i = 4;
                                                break;
                                            }
                                        }
                                        wl0Var = null;
                                        i = 4;
                                        break;
                                    case 6:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        y1 y1Var4 = (y1) obj2;
                                        int i35 = this.g;
                                        if (i35 < 4) {
                                            int i36 = this.e;
                                            int i37 = this.c + i35;
                                            byte b10 = wr3Var.z() != null ? (byte) 1 : b;
                                            String str9 = this.a;
                                            char charAt11 = str9.charAt(i36);
                                            if (charAt11 == '*' || charAt11 == '+' || charAt11 == '-') {
                                                b3 = b10;
                                                i5 = i37;
                                                int i38 = i36 + 1;
                                                if (i38 >= str9.length() || (charAt2 = str9.charAt(i38)) == '\t' || charAt2 == ' ') {
                                                    p21 p21Var = new p21();
                                                    p21Var.g = charAt11;
                                                    wc6Var = new wc6(p21Var, i38);
                                                    if (wc6Var != null) {
                                                        vc6 vc6Var = wc6Var.a;
                                                        int i39 = wc6Var.b;
                                                        int i40 = (i39 - i36) + i5;
                                                        int length6 = str9.length();
                                                        int i41 = i40;
                                                        while (true) {
                                                            if (i39 < length6) {
                                                                char charAt12 = str9.charAt(i39);
                                                                int i42 = i39;
                                                                if (charAt12 == '\t') {
                                                                    i41 = (4 - (i41 % 4)) + i41;
                                                                } else if (charAt12 == ' ') {
                                                                    i41++;
                                                                } else {
                                                                    b4 = 1;
                                                                }
                                                                i39 = i42 + 1;
                                                            } else {
                                                                b4 = b;
                                                            }
                                                        }
                                                        if (b3 == 0 || ((!(vc6Var instanceof v18) || ((v18) vc6Var).g == 1) && b4 != 0)) {
                                                            if (b4 == 0 || i41 - i40 > 4) {
                                                                i41 = i40 + 1;
                                                            }
                                                            wc6Var2 = new wc6(vc6Var, i41);
                                                            if (wc6Var2 != null) {
                                                                vc6 vc6Var2 = wc6Var2.a;
                                                                int i43 = wc6Var2.b;
                                                                dd6 dd6Var = new dd6(i43 - this.c);
                                                                if (y1Var4 instanceof xc6) {
                                                                    vc6 vc6Var3 = ((xc6) y1Var4).a;
                                                                    if ((((vc6Var3 instanceof p21) && (vc6Var2 instanceof p21)) ? Character.valueOf(((p21) vc6Var3).g).equals(Character.valueOf(((p21) vc6Var2).g)) : ((vc6Var3 instanceof v18) && (vc6Var2 instanceof v18)) ? Character.valueOf(((v18) vc6Var3).h).equals(Character.valueOf(((v18) vc6Var2).h)) : b) != 0) {
                                                                        y1[] y1VarArr8 = new y1[1];
                                                                        y1VarArr8[b] = dd6Var;
                                                                        wl0Var2 = new wl0(y1VarArr8);
                                                                        wl0Var2.c = i43;
                                                                        wl0Var = wl0Var2;
                                                                    }
                                                                }
                                                                xc6 xc6Var = new xc6(vc6Var2);
                                                                y1[] y1VarArr9 = new y1[2];
                                                                y1VarArr9[b] = xc6Var;
                                                                y1VarArr9[1] = dd6Var;
                                                                wl0Var2 = new wl0(y1VarArr9);
                                                                wl0Var2.c = i43;
                                                                wl0Var = wl0Var2;
                                                            }
                                                        }
                                                    }
                                                    wc6Var2 = null;
                                                    if (wc6Var2 != null) {
                                                    }
                                                }
                                                wc6Var = null;
                                                if (wc6Var != null) {
                                                }
                                                wc6Var2 = null;
                                                if (wc6Var2 != null) {
                                                }
                                            } else {
                                                int length7 = str9.length();
                                                int i44 = i36;
                                                int i45 = b;
                                                while (true) {
                                                    b3 = b10;
                                                    if (i44 < length7) {
                                                        charAt3 = str9.charAt(i44);
                                                        i5 = i37;
                                                        if (charAt3 != ')' && charAt3 != '.') {
                                                            switch (charAt3) {
                                                                case '0':
                                                                case '1':
                                                                case '2':
                                                                case dv7.n0 /* 51 */:
                                                                case dv7.o0 /* 52 */:
                                                                case dv7.p0 /* 53 */:
                                                                case dv7.q0 /* 54 */:
                                                                case dv7.r0 /* 55 */:
                                                                case '8':
                                                                case dv7.t0 /* 57 */:
                                                                    i45++;
                                                                    if (i45 > 9) {
                                                                        break;
                                                                    } else {
                                                                        i44++;
                                                                        b10 = b3;
                                                                        i37 = i5;
                                                                    }
                                                            }
                                                            if (wc6Var != null) {
                                                            }
                                                            wc6Var2 = null;
                                                            if (wc6Var2 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        i5 = i37;
                                                    }
                                                }
                                                if (i45 >= 1 && ((i6 = i44 + 1) >= str9.length() || (charAt4 = str9.charAt(i6)) == '\t' || charAt4 == ' ')) {
                                                    String charSequence = str9.subSequence(i36, i44).toString();
                                                    v18 v18Var = new v18();
                                                    v18Var.g = Integer.parseInt(charSequence);
                                                    v18Var.h = charAt3;
                                                    wc6Var = new wc6(v18Var, i6);
                                                    if (wc6Var != null) {
                                                    }
                                                    wc6Var2 = null;
                                                    if (wc6Var2 != null) {
                                                    }
                                                }
                                                wc6Var = null;
                                                if (wc6Var != null) {
                                                }
                                                wc6Var2 = null;
                                                if (wc6Var2 != null) {
                                                }
                                            }
                                            i = 4;
                                            break;
                                        }
                                        wl0Var = null;
                                        i = 4;
                                        break;
                                    case 7:
                                        String str10 = this.a;
                                        StringBuilder z4 = wr3Var.z();
                                        if (z4 != null && z4.toString().contains("|") && !z4.toString().contains("\n")) {
                                            CharSequence subSequence = str10.subSequence(this.b, str10.length());
                                            ArrayList arrayList4 = new ArrayList();
                                            byte b11 = b;
                                            int i46 = b11;
                                            int i47 = i46;
                                            while (true) {
                                                if (i46 >= subSequence.length()) {
                                                    y1Var = y1Var3;
                                                    z = isEmpty;
                                                    break;
                                                } else {
                                                    char charAt13 = subSequence.charAt(i46);
                                                    y1Var = y1Var3;
                                                    if (charAt13 == '\t' || charAt13 == ' ') {
                                                        z = isEmpty;
                                                        i46++;
                                                    } else {
                                                        z = isEmpty;
                                                        if (charAt13 == '-' || charAt13 == ':') {
                                                            if (i47 != 0 || arrayList4.isEmpty()) {
                                                                if (charAt13 == ':') {
                                                                    i46++;
                                                                    b5 = 1;
                                                                } else {
                                                                    b5 = b;
                                                                }
                                                                byte b12 = b;
                                                                while (i46 < subSequence.length() && subSequence.charAt(i46) == '-') {
                                                                    i46++;
                                                                    b12 = 1;
                                                                }
                                                                if (b12 != 0) {
                                                                    if (i46 >= subSequence.length() || subSequence.charAt(i46) != ':') {
                                                                        b6 = b;
                                                                    } else {
                                                                        i46++;
                                                                        b6 = 1;
                                                                    }
                                                                    arrayList4.add(b5 != 0 ? b6 != 0 ? uqb.b : uqb.a : b6 != 0 ? uqb.c : null);
                                                                    i47 = b;
                                                                }
                                                            }
                                                        } else if (charAt13 == '|') {
                                                            i46++;
                                                            i47++;
                                                            if (i47 <= 1) {
                                                                b11 = 1;
                                                            }
                                                        }
                                                    }
                                                    y1Var3 = y1Var;
                                                    isEmpty = z;
                                                }
                                            }
                                            arrayList4 = null;
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                ArrayList i48 = oqb.i(z4);
                                                if (arrayList4.size() >= i48.size()) {
                                                    oqb oqbVar = new oqb(arrayList4, i48);
                                                    y1[] y1VarArr10 = new y1[1];
                                                    y1VarArr10[b] = oqbVar;
                                                    wl0 wl0Var3 = new wl0(y1VarArr10);
                                                    wl0Var3.b = this.b;
                                                    wl0Var3.a = true;
                                                    wl0Var = wl0Var3;
                                                    i = 4;
                                                    break;
                                                }
                                            }
                                        } else {
                                            y1Var = y1Var3;
                                            z = isEmpty;
                                        }
                                        wl0Var = null;
                                        i = 4;
                                        break;
                                    default:
                                        if (this.g < i12) {
                                            int i49 = this.e;
                                            String str11 = this.a;
                                            int length8 = str11.length();
                                            int i50 = b;
                                            int i51 = i50;
                                            int i52 = i51;
                                            while (true) {
                                                if (i49 >= length8) {
                                                    int i53 = i50;
                                                    int i54 = i51;
                                                    int i55 = i52;
                                                    if ((i53 >= 3 && i54 == 0 && i55 == 0) || ((i54 >= 3 && i53 == 0 && i55 == 0) || (i55 >= 3 && i53 == 0 && i54 == 0))) {
                                                        y1[] y1VarArr11 = new y1[1];
                                                        y1VarArr11[b] = new tr3((byte) 1);
                                                        wl0Var = new wl0(y1VarArr11);
                                                        wl0Var.b = str11.length();
                                                    }
                                                } else {
                                                    char charAt14 = str11.charAt(i49);
                                                    if (charAt14 == c2 || charAt14 == c3) {
                                                        i7 = i50;
                                                        i51 = i51;
                                                        i52 = i52;
                                                    } else if (charAt14 != '*') {
                                                        if (charAt14 == '-') {
                                                            i50++;
                                                        } else if (charAt14 == '_') {
                                                            i51++;
                                                        }
                                                        i7 = i50;
                                                    } else {
                                                        i7 = i50;
                                                        i52++;
                                                    }
                                                    i49++;
                                                    i50 = i7;
                                                    c3 = ' ';
                                                    c2 = '\t';
                                                }
                                            }
                                        }
                                        wl0Var = null;
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        i = 4;
                                        break;
                                }
                                if (wl0Var == null) {
                                    i12 = i;
                                    b7 = b;
                                    y1Var3 = y1Var;
                                    isEmpty = z;
                                }
                            } else {
                                b = b7;
                                y1Var = y1Var3;
                                z = isEmpty;
                                wl0Var = null;
                            }
                        }
                        if (wl0Var == null) {
                            k(this.e);
                        } else {
                            if (z) {
                                isEmpty = z;
                            } else {
                                f(arrayList2);
                                isEmpty = true;
                            }
                            int i56 = wl0Var.b;
                            if (i56 != -1) {
                                k(i56);
                            } else {
                                int i57 = wl0Var.c;
                                if (i57 != -1) {
                                    j(i57);
                                }
                            }
                            if (wl0Var.a) {
                                y1 h2 = h();
                                bh4.v(1, arrayList);
                                this.o.remove(h2);
                                if (h2 instanceof w58) {
                                    b((w58) h2);
                                }
                                h2.e().g();
                            }
                            y1[] y1VarArr12 = (y1[]) wl0Var.d;
                            int length9 = y1VarArr12.length;
                            y1Var3 = y1Var;
                            for (int i58 = b; i58 < length9; i58++) {
                                y1Var3 = y1VarArr12[i58];
                                a(y1Var3);
                                z3 = y1Var3.f();
                            }
                            b7 = b;
                        }
                    }
                }
            } else {
                y1Var = y1Var3;
                z = isEmpty;
            }
        }
        if (!z && !this.h && h().c()) {
            c();
            return;
        }
        if (!z) {
            f(arrayList2);
        }
        if (!y1Var.f()) {
            c();
        } else {
            if (this.h) {
                return;
            }
            a(new w58());
            c();
        }
    }

    public final void j(int i) {
        int i2;
        int i3 = this.f;
        if (i >= i3) {
            this.b = this.e;
            this.c = i3;
        }
        int length = this.a.length();
        while (true) {
            i2 = this.c;
            if (i2 >= i || this.b == length) {
                break;
            } else {
                d();
            }
        }
        if (i2 <= i) {
            this.d = false;
            return;
        }
        this.b--;
        this.c = i;
        this.d = true;
    }

    public final void k(int i) {
        int i2 = this.e;
        if (i >= i2) {
            this.b = i2;
            this.c = this.f;
        }
        int length = this.a.length();
        while (true) {
            int i3 = this.b;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                d();
            }
        }
        this.d = false;
    }
}
