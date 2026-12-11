// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vr3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(tl0.class, al5.class, xd4.class, qn5.class, svb.class, uc6.class, wu5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final gv5 j;
    public final ArrayList k;
    public final sr3 l;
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
        hashMap.put(tl0.class, new ul0((byte) 0));
        hashMap.put(al5.class, new ul0((byte) 2));
        hashMap.put(xd4.class, new ul0((byte) 1));
        hashMap.put(qn5.class, new ul0((byte) 3));
        hashMap.put(svb.class, new ul0((byte) 8));
        hashMap.put(uc6.class, new ul0((byte) 6));
        hashMap.put(wu5.class, new ul0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public vr3(ArrayList arrayList, gv5 gv5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = gv5Var;
        this.k = arrayList2;
        sr3 sr3Var = new sr3((byte) 0);
        this.l = sr3Var;
        arrayList3.add(sr3Var);
        linkedHashSet.add(sr3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(l58 l58Var) {
        bc6 bc6Var = l58Var.b;
        bc6Var.a();
        ArrayList arrayList = bc6Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ac6 ac6Var = (ac6) obj;
            k58 k58Var = l58Var.a;
            ac6Var.g();
            uo6 uo6Var = (uo6) k58Var.e;
            ac6Var.e = uo6Var;
            if (uo6Var != null) {
                uo6Var.f = ac6Var;
            }
            ac6Var.f = k58Var;
            k58Var.e = ac6Var;
            uo6 uo6Var2 = (uo6) k58Var.b;
            ac6Var.b = uo6Var2;
            if (((uo6) ac6Var.e) == null) {
                uo6Var2.c = ac6Var;
            }
            String str = ac6Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, ac6Var);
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
            ah4.v(1, this.n);
        }
        if (y1Var instanceof l58) {
            b((l58) y1Var);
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
        return (y1) j10.g(1, this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:210:0x0228, code lost:
    
        if (r8 == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x070f, code lost:
    
        r22 = r6;
        r23 = r7;
        k(r24.e);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:230:0x02a3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x063a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        y1 y1Var;
        boolean z;
        int i;
        xl0 xl0Var;
        int i2;
        char charAt;
        int i3;
        yd4 yd4Var;
        xl0 xl0Var2;
        char c;
        bl5 bl5Var;
        int i4;
        StringBuilder t;
        int i5;
        int i6;
        int i7;
        int i8;
        vc6 vc6Var;
        char charAt2;
        vc6 vc6Var2;
        xl0 xl0Var3;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        int i12;
        int i13;
        String str2 = str;
        int length = str2.length();
        int i14 = 0;
        StringBuilder sb = null;
        for (int i15 = 0; i15 < length; i15++) {
            char charAt5 = str2.charAt(i15);
            if (charAt5 == 0) {
                if (sb == null) {
                    sb = new StringBuilder(length);
                    sb.append((CharSequence) str2, 0, i15);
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
        int i16 = 1;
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
            int i17 = h.a;
            if (i17 != -1) {
                k(i17);
            } else {
                int i18 = h.b;
                if (i18 != -1) {
                    j(i18);
                }
            }
            i16++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(i16, arrayList.size()));
        y1 y1Var3 = (y1) arrayList.get(i16 - 1);
        boolean isEmpty = arrayList2.isEmpty();
        boolean z2 = (y1Var3.e() instanceof k58) || y1Var3.f();
        while (true) {
            if (z2) {
                g();
                if (!this.h) {
                    int i19 = 4;
                    if (this.g >= 4 || !Character.isLetter(Character.codePointAt(this.a, this.e))) {
                        dd3 dd3Var = new dd3((Object) y1Var3, (byte) 2);
                        ArrayList arrayList3 = this.i;
                        int size = arrayList3.size();
                        int i20 = i14;
                        while (true) {
                            if (i20 < size) {
                                Object obj = arrayList3.get(i20);
                                i20++;
                                byte b = ((ul0) obj).a;
                                i = i14;
                                char c2 = '\t';
                                char c3 = ' ';
                                Object obj2 = dd3Var.b;
                                switch (b) {
                                    case 0:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i21 = this.e;
                                        String str3 = this.a;
                                        i2 = 4;
                                        if (this.g < 4 && i21 < str3.length() && str3.charAt(i21) == '>') {
                                            int i22 = this.c + this.g;
                                            int i23 = i22 + 1;
                                            String str4 = this.a;
                                            int i24 = i21 + 1;
                                            if (i24 < str4.length() && ((charAt = str4.charAt(i24)) == '\t' || charAt == ' ')) {
                                                i23 = i22 + 2;
                                            }
                                            y1[] y1VarArr = new y1[1];
                                            y1VarArr[i] = new vl0();
                                            xl0Var = new xl0(y1VarArr);
                                            xl0Var.c = i23;
                                            break;
                                        }
                                        xl0Var = null;
                                        break;
                                    case 1:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i25 = this.g;
                                        if (i25 < 4) {
                                            int i26 = this.e;
                                            String str5 = this.a;
                                            int length2 = str5.length();
                                            int i27 = i26;
                                            int i28 = i;
                                            int i29 = i28;
                                            while (true) {
                                                i3 = i26;
                                                if (i27 < length2) {
                                                    char charAt6 = str5.charAt(i27);
                                                    if (charAt6 == '`') {
                                                        i28++;
                                                    } else if (charAt6 == '~') {
                                                        i29++;
                                                    }
                                                    i27++;
                                                    i26 = i3;
                                                }
                                            }
                                            int i30 = 3;
                                            if (i28 >= 3) {
                                                if (i29 == 0) {
                                                    int i31 = i3 + i28;
                                                    int length3 = str5.length();
                                                    while (true) {
                                                        if (i31 < length3) {
                                                            c = '`';
                                                            if (str5.charAt(i31) != '`') {
                                                                i31++;
                                                            }
                                                        } else {
                                                            c = '`';
                                                            i31 = -1;
                                                        }
                                                    }
                                                    if (i31 == -1) {
                                                        yd4Var = new yd4(c, i28, i25);
                                                        if (yd4Var != null) {
                                                            y1[] y1VarArr2 = new y1[1];
                                                            y1VarArr2[i] = yd4Var;
                                                            xl0Var2 = new xl0(y1VarArr2);
                                                            xl0Var2.b = i3 + yd4Var.a.h;
                                                            xl0Var = xl0Var2;
                                                            i2 = 4;
                                                            break;
                                                        }
                                                    }
                                                    yd4Var = null;
                                                    if (yd4Var != null) {
                                                    }
                                                } else {
                                                    i30 = 3;
                                                }
                                            }
                                            if (i29 >= i30 && i28 == 0) {
                                                yd4Var = new yd4('~', i29, i25);
                                                if (yd4Var != null) {
                                                }
                                            }
                                            yd4Var = null;
                                            if (yd4Var != null) {
                                            }
                                        }
                                        xl0Var = null;
                                        i2 = 4;
                                    case 2:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            String str6 = this.a;
                                            int i32 = this.e;
                                            int b2 = n4f.b('#', str6, i32, str6.length()) - i32;
                                            if (b2 != 0 && b2 <= 6) {
                                                int i33 = i32 + b2;
                                                if (i33 >= str6.length()) {
                                                    bl5Var = new bl5(b2, "");
                                                } else {
                                                    char charAt7 = str6.charAt(i33);
                                                    char c4 = ' ';
                                                    char c5 = '\t';
                                                    if (charAt7 == ' ' || charAt7 == '\t') {
                                                        int length4 = str6.length() - 1;
                                                        while (true) {
                                                            if (length4 < i33) {
                                                                length4 = i33 - 1;
                                                            } else {
                                                                char charAt8 = str6.charAt(length4);
                                                                if (charAt8 == c5 || charAt8 == c4) {
                                                                    length4--;
                                                                    c4 = ' ';
                                                                    c5 = '\t';
                                                                }
                                                            }
                                                        }
                                                        int i34 = length4;
                                                        while (true) {
                                                            if (i34 < i33) {
                                                                i34 = i33 - 1;
                                                            } else if (str6.charAt(i34) == '#') {
                                                                i34--;
                                                            }
                                                        }
                                                        int i35 = i34;
                                                        while (true) {
                                                            if (i35 >= i33) {
                                                                char charAt9 = str6.charAt(i35);
                                                                i5 = length4;
                                                                if (charAt9 == '\t' || charAt9 == ' ') {
                                                                    i35--;
                                                                    length4 = i5;
                                                                }
                                                            } else {
                                                                i5 = length4;
                                                                i35 = i33 - 1;
                                                            }
                                                        }
                                                        bl5Var = i35 != i34 ? new bl5(b2, str6.subSequence(i33, i35 + 1).toString()) : new bl5(b2, str6.subSequence(i33, i5 + 1).toString());
                                                    }
                                                }
                                                if (bl5Var == null) {
                                                    y1[] y1VarArr3 = new y1[1];
                                                    y1VarArr3[i] = bl5Var;
                                                    xl0Var2 = new xl0(y1VarArr3);
                                                    xl0Var2.b = str6.length();
                                                    xl0Var = xl0Var2;
                                                    i2 = 4;
                                                    break;
                                                } else {
                                                    char charAt10 = str6.charAt(i32);
                                                    if (charAt10 != '-') {
                                                        if (charAt10 == '=') {
                                                            if (n4f.c(n4f.b('=', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                                i4 = 1;
                                                                if (i4 > 0 && (t = dd3Var.t()) != null) {
                                                                    bl5 bl5Var2 = new bl5(i4, t.toString());
                                                                    y1[] y1VarArr4 = new y1[1];
                                                                    y1VarArr4[i] = bl5Var2;
                                                                    xl0 xl0Var4 = new xl0(y1VarArr4);
                                                                    xl0Var4.b = str6.length();
                                                                    xl0Var4.a = true;
                                                                    xl0Var = xl0Var4;
                                                                    i2 = 4;
                                                                }
                                                            }
                                                        }
                                                        i4 = i;
                                                        if (i4 > 0) {
                                                            bl5 bl5Var22 = new bl5(i4, t.toString());
                                                            y1[] y1VarArr42 = new y1[1];
                                                            y1VarArr42[i] = bl5Var22;
                                                            xl0 xl0Var42 = new xl0(y1VarArr42);
                                                            xl0Var42.b = str6.length();
                                                            xl0Var42.a = true;
                                                            xl0Var = xl0Var42;
                                                            i2 = 4;
                                                        }
                                                    }
                                                    if (n4f.c(n4f.b('-', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                        i4 = 2;
                                                        if (i4 > 0) {
                                                        }
                                                    }
                                                    i4 = i;
                                                    if (i4 > 0) {
                                                    }
                                                }
                                            }
                                            bl5Var = null;
                                            if (bl5Var == null) {
                                            }
                                        }
                                        xl0Var = null;
                                        i2 = 4;
                                        break;
                                    case 3:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i36 = i19;
                                        int i37 = this.e;
                                        String str7 = this.a;
                                        if (this.g < i36 && str7.charAt(i37) == '<') {
                                            for (int i38 = 1; i38 <= 7; i38++) {
                                                if (i38 != 7 || !(((y1) obj2).e() instanceof k58)) {
                                                    Pattern[] patternArr = rn5.e[i38];
                                                    Pattern pattern = patternArr[i];
                                                    Pattern pattern2 = patternArr[1];
                                                    if (pattern.matcher(str7.subSequence(i37, str7.length())).find()) {
                                                        y1[] y1VarArr5 = new y1[1];
                                                        y1VarArr5[i] = new rn5(pattern2);
                                                        xl0Var = new xl0(y1VarArr5);
                                                        xl0Var.b = this.b;
                                                        i2 = 4;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        xl0Var = null;
                                        i2 = 4;
                                        break;
                                    case 4:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            i2 = 4;
                                        } else if (!this.h && !(h().e() instanceof k58)) {
                                            y1[] y1VarArr6 = new y1[1];
                                            y1VarArr6[i] = new bl5();
                                            xl0Var = new xl0(y1VarArr6);
                                            i2 = 4;
                                            xl0Var.c = this.c + 4;
                                            break;
                                        } else {
                                            i2 = 4;
                                        }
                                        xl0Var = null;
                                        break;
                                    case 5:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            int i39 = this.e;
                                            String str8 = this.a;
                                            int length5 = str8.length();
                                            int i40 = i39;
                                            while (true) {
                                                if (i40 >= length5) {
                                                    i6 = length5 - i39;
                                                } else if ('$' != str8.charAt(i40)) {
                                                    i6 = i40 - i39;
                                                } else {
                                                    i40++;
                                                }
                                            }
                                            if (i6 >= 2 && n4f.b(' ', str8, i39 + i6, length5) == length5) {
                                                j06 j06Var = new j06(i6);
                                                y1[] y1VarArr7 = new y1[1];
                                                y1VarArr7[i] = j06Var;
                                                xl0Var = new xl0(y1VarArr7);
                                                xl0Var.b = length5 + 1;
                                                i2 = 4;
                                                break;
                                            }
                                        }
                                        xl0Var = null;
                                        i2 = 4;
                                        break;
                                    case 6:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        y1 y1Var4 = (y1) obj2;
                                        int i41 = this.g;
                                        if (i41 < 4) {
                                            int i42 = this.e;
                                            int i43 = this.c + i41;
                                            int i44 = dd3Var.t() != null ? 1 : i;
                                            String str9 = this.a;
                                            char charAt11 = str9.charAt(i42);
                                            if (charAt11 == '*' || charAt11 == '+' || charAt11 == '-') {
                                                i7 = i44;
                                                i8 = i43;
                                                int i45 = i42 + 1;
                                                if (i45 >= str9.length() || (charAt2 = str9.charAt(i45)) == '\t' || charAt2 == ' ') {
                                                    p21 p21Var = new p21();
                                                    p21Var.g = charAt11;
                                                    vc6Var = new vc6(p21Var, i45);
                                                    if (vc6Var != null) {
                                                        uc6 uc6Var = vc6Var.a;
                                                        int i46 = vc6Var.b;
                                                        int i47 = (i46 - i42) + i8;
                                                        int length6 = str9.length();
                                                        int i48 = i47;
                                                        while (true) {
                                                            if (i46 < length6) {
                                                                char charAt12 = str9.charAt(i46);
                                                                int i49 = i46;
                                                                if (charAt12 == '\t') {
                                                                    i48 = (4 - (i48 % 4)) + i48;
                                                                } else if (charAt12 == ' ') {
                                                                    i48++;
                                                                } else {
                                                                    i9 = 1;
                                                                }
                                                                i46 = i49 + 1;
                                                            } else {
                                                                i9 = i;
                                                            }
                                                        }
                                                        if (i7 == 0 || ((!(uc6Var instanceof k18) || ((k18) uc6Var).g == 1) && i9 != 0)) {
                                                            if (i9 == 0 || i48 - i47 > 4) {
                                                                i48 = i47 + 1;
                                                            }
                                                            vc6Var2 = new vc6(uc6Var, i48);
                                                            if (vc6Var2 != null) {
                                                                uc6 uc6Var2 = vc6Var2.a;
                                                                int i50 = vc6Var2.b;
                                                                cd6 cd6Var = new cd6(i50 - this.c);
                                                                if (y1Var4 instanceof wc6) {
                                                                    uc6 uc6Var3 = ((wc6) y1Var4).a;
                                                                    if ((((uc6Var3 instanceof p21) && (uc6Var2 instanceof p21)) ? Character.valueOf(((p21) uc6Var3).g).equals(Character.valueOf(((p21) uc6Var2).g)) : ((uc6Var3 instanceof k18) && (uc6Var2 instanceof k18)) ? Character.valueOf(((k18) uc6Var3).h).equals(Character.valueOf(((k18) uc6Var2).h)) : i) != 0) {
                                                                        y1[] y1VarArr8 = new y1[1];
                                                                        y1VarArr8[i] = cd6Var;
                                                                        xl0Var2 = new xl0(y1VarArr8);
                                                                        xl0Var2.c = i50;
                                                                        xl0Var = xl0Var2;
                                                                    }
                                                                }
                                                                y1[] y1VarArr9 = new y1[2];
                                                                y1VarArr9[i] = new wc6(uc6Var2);
                                                                y1VarArr9[1] = cd6Var;
                                                                xl0Var3 = new xl0(y1VarArr9);
                                                                xl0Var3.c = i50;
                                                                xl0Var = xl0Var3;
                                                            }
                                                        }
                                                    }
                                                    vc6Var2 = null;
                                                    if (vc6Var2 != null) {
                                                    }
                                                }
                                                vc6Var = null;
                                                if (vc6Var != null) {
                                                }
                                                vc6Var2 = null;
                                                if (vc6Var2 != null) {
                                                }
                                            } else {
                                                int length7 = str9.length();
                                                int i51 = i42;
                                                int i52 = i;
                                                while (true) {
                                                    i7 = i44;
                                                    if (i51 < length7) {
                                                        charAt3 = str9.charAt(i51);
                                                        i8 = i43;
                                                        if (charAt3 != ')' && charAt3 != '.') {
                                                            switch (charAt3) {
                                                                case '0':
                                                                case '1':
                                                                case '2':
                                                                case ru7.n0 /* 51 */:
                                                                case ru7.o0 /* 52 */:
                                                                case ru7.p0 /* 53 */:
                                                                case ru7.q0 /* 54 */:
                                                                case ru7.r0 /* 55 */:
                                                                case '8':
                                                                case ru7.t0 /* 57 */:
                                                                    i52++;
                                                                    if (i52 > 9) {
                                                                        break;
                                                                    } else {
                                                                        i51++;
                                                                        i44 = i7;
                                                                        i43 = i8;
                                                                    }
                                                            }
                                                            if (vc6Var != null) {
                                                            }
                                                            vc6Var2 = null;
                                                            if (vc6Var2 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i43;
                                                    }
                                                }
                                                if (i52 >= 1 && ((i10 = i51 + 1) >= str9.length() || (charAt4 = str9.charAt(i10)) == '\t' || charAt4 == ' ')) {
                                                    String charSequence = str9.subSequence(i42, i51).toString();
                                                    k18 k18Var = new k18();
                                                    k18Var.g = Integer.parseInt(charSequence);
                                                    k18Var.h = charAt3;
                                                    vc6Var = new vc6(k18Var, i10);
                                                    if (vc6Var != null) {
                                                    }
                                                    vc6Var2 = null;
                                                    if (vc6Var2 != null) {
                                                    }
                                                }
                                                vc6Var = null;
                                                if (vc6Var != null) {
                                                }
                                                vc6Var2 = null;
                                                if (vc6Var2 != null) {
                                                }
                                            }
                                            i2 = 4;
                                            break;
                                        }
                                        xl0Var = null;
                                        i2 = 4;
                                        break;
                                    case 7:
                                        String str10 = this.a;
                                        StringBuilder t2 = dd3Var.t();
                                        if (t2 != null && t2.toString().contains("|") && !t2.toString().contains("\n")) {
                                            CharSequence subSequence = str10.subSequence(this.b, str10.length());
                                            ArrayList arrayList4 = new ArrayList();
                                            int i53 = i;
                                            int i54 = i53;
                                            int i55 = i54;
                                            while (true) {
                                                if (i54 >= subSequence.length()) {
                                                    y1Var = y1Var3;
                                                    z = isEmpty;
                                                    break;
                                                } else {
                                                    char charAt13 = subSequence.charAt(i54);
                                                    y1Var = y1Var3;
                                                    if (charAt13 == '\t' || charAt13 == ' ') {
                                                        z = isEmpty;
                                                        i54++;
                                                    } else {
                                                        z = isEmpty;
                                                        if (charAt13 == '-' || charAt13 == ':') {
                                                            if (i55 != 0 || arrayList4.isEmpty()) {
                                                                if (charAt13 == ':') {
                                                                    i54++;
                                                                    i11 = 1;
                                                                } else {
                                                                    i11 = i;
                                                                }
                                                                int i56 = i;
                                                                while (i54 < subSequence.length() && subSequence.charAt(i54) == '-') {
                                                                    i54++;
                                                                    i56 = 1;
                                                                }
                                                                if (i56 != 0) {
                                                                    if (i54 >= subSequence.length() || subSequence.charAt(i54) != ':') {
                                                                        i12 = i;
                                                                    } else {
                                                                        i54++;
                                                                        i12 = 1;
                                                                    }
                                                                    arrayList4.add(i11 != 0 ? i12 != 0 ? qqb.b : qqb.a : i12 != 0 ? qqb.c : null);
                                                                    i55 = i;
                                                                }
                                                            }
                                                        } else if (charAt13 == '|') {
                                                            i54++;
                                                            i55++;
                                                            if (i55 <= 1) {
                                                                i53 = 1;
                                                            }
                                                        }
                                                    }
                                                    y1Var3 = y1Var;
                                                    isEmpty = z;
                                                }
                                            }
                                            arrayList4 = null;
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                ArrayList i57 = kqb.i(t2);
                                                if (arrayList4.size() >= i57.size()) {
                                                    kqb kqbVar = new kqb(arrayList4, i57);
                                                    y1[] y1VarArr10 = new y1[1];
                                                    y1VarArr10[i] = kqbVar;
                                                    xl0Var3 = new xl0(y1VarArr10);
                                                    xl0Var3.b = this.b;
                                                    xl0Var3.a = true;
                                                    xl0Var = xl0Var3;
                                                    i2 = 4;
                                                    break;
                                                }
                                            }
                                        } else {
                                            y1Var = y1Var3;
                                            z = isEmpty;
                                        }
                                        xl0Var = null;
                                        i2 = 4;
                                        break;
                                    default:
                                        if (this.g < i19) {
                                            int i58 = this.e;
                                            String str11 = this.a;
                                            int length8 = str11.length();
                                            int i59 = i;
                                            int i60 = i59;
                                            int i61 = i60;
                                            while (true) {
                                                if (i58 >= length8) {
                                                    int i62 = i59;
                                                    int i63 = i60;
                                                    int i64 = i61;
                                                    if ((i62 >= 3 && i63 == 0 && i64 == 0) || ((i63 >= 3 && i62 == 0 && i64 == 0) || (i64 >= 3 && i62 == 0 && i63 == 0))) {
                                                        y1[] y1VarArr11 = new y1[1];
                                                        y1VarArr11[i] = new sr3((byte) 1);
                                                        xl0Var = new xl0(y1VarArr11);
                                                        xl0Var.b = str11.length();
                                                    }
                                                } else {
                                                    char charAt14 = str11.charAt(i58);
                                                    if (charAt14 == c2 || charAt14 == c3) {
                                                        i13 = i59;
                                                        i60 = i60;
                                                        i61 = i61;
                                                    } else if (charAt14 != '*') {
                                                        if (charAt14 == '-') {
                                                            i59++;
                                                        } else if (charAt14 == '_') {
                                                            i60++;
                                                        }
                                                        i13 = i59;
                                                    } else {
                                                        i13 = i59;
                                                        i61++;
                                                    }
                                                    i58++;
                                                    i59 = i13;
                                                    c2 = '\t';
                                                    c3 = ' ';
                                                }
                                            }
                                        }
                                        xl0Var = null;
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        i2 = 4;
                                        break;
                                }
                                if (xl0Var == null) {
                                    i19 = i2;
                                    i14 = i;
                                    y1Var3 = y1Var;
                                    isEmpty = z;
                                }
                            } else {
                                i = i14;
                                y1Var = y1Var3;
                                z = isEmpty;
                                xl0Var = null;
                            }
                        }
                        if (xl0Var == null) {
                            k(this.e);
                        } else {
                            if (z) {
                                isEmpty = z;
                            } else {
                                f(arrayList2);
                                isEmpty = true;
                            }
                            int i65 = xl0Var.b;
                            if (i65 != -1) {
                                k(i65);
                            } else {
                                int i66 = xl0Var.c;
                                if (i66 != -1) {
                                    j(i66);
                                }
                            }
                            if (xl0Var.a) {
                                y1 h2 = h();
                                ah4.v(1, arrayList);
                                this.o.remove(h2);
                                if (h2 instanceof l58) {
                                    b((l58) h2);
                                }
                                h2.e().g();
                            }
                            y1[] y1VarArr12 = (y1[]) xl0Var.d;
                            int length9 = y1VarArr12.length;
                            y1Var3 = y1Var;
                            for (int i67 = i; i67 < length9; i67++) {
                                y1Var3 = y1VarArr12[i67];
                                a(y1Var3);
                                z2 = y1Var3.f();
                            }
                            i14 = i;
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
            a(new l58());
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
