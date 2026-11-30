// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zp3 {
    public static final LinkedHashSet p = new LinkedHashSet(Arrays.asList(jk0.class, qh5.class, qb4.class, hk5.class, grb.class, i96.class, nr5.class));
    public static final Map q;
    public String a;
    public boolean d;
    public boolean h;
    public final ArrayList i;
    public final xr5 j;
    public final ArrayList k;
    public final wp3 l;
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
        hashMap.put(jk0.class, new kk0((byte) 0));
        hashMap.put(qh5.class, new kk0((byte) 2));
        hashMap.put(qb4.class, new kk0((byte) 1));
        hashMap.put(hk5.class, new kk0((byte) 3));
        hashMap.put(grb.class, new kk0((byte) 8));
        hashMap.put(i96.class, new kk0((byte) 6));
        hashMap.put(nr5.class, new kk0((byte) 4));
        q = DesugarCollections.unmodifiableMap(hashMap);
    }

    public zp3(ArrayList arrayList, xr5 xr5Var, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.o = linkedHashSet;
        this.i = arrayList;
        this.j = xr5Var;
        this.k = arrayList2;
        wp3 wp3Var = new wp3((byte) 0);
        this.l = wp3Var;
        arrayList3.add(wp3Var);
        linkedHashSet.add(wp3Var);
    }

    public final void a(y1 y1Var) {
        while (!h().b(y1Var.e())) {
            e(h());
        }
        h().e().b(y1Var.e());
        this.n.add(y1Var);
        this.o.add(y1Var);
    }

    public final void b(f18 f18Var) {
        p86 p86Var = f18Var.b;
        p86Var.a();
        ArrayList arrayList = p86Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o86 o86Var = (o86) obj;
            e18 e18Var = f18Var.a;
            o86Var.g();
            hl6 hl6Var = (hl6) e18Var.e;
            o86Var.e = hl6Var;
            if (hl6Var != null) {
                hl6Var.f = o86Var;
            }
            o86Var.f = e18Var;
            e18Var.e = o86Var;
            hl6 hl6Var2 = (hl6) e18Var.b;
            o86Var.b = hl6Var2;
            if (((hl6) o86Var.e) == null) {
                hl6Var2.c = o86Var;
            }
            String str = o86Var.g;
            LinkedHashMap linkedHashMap = this.m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, o86Var);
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
            se4.w(1, this.n);
        }
        if (y1Var instanceof f18) {
            b((f18) y1Var);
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
        return (y1) b00.g(1, this.n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x0227, code lost:
    
        if (r8 == 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x070c, code lost:
    
        r23 = r6;
        r24 = r7;
        k(r25.e);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:229:0x02a3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0637  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(String str) {
        y1 y1Var;
        boolean z;
        int i;
        nk0 nk0Var;
        int i2;
        char charAt;
        int i3;
        rb4 rb4Var;
        nk0 nk0Var2;
        char c;
        rh5 rh5Var;
        int i4;
        StringBuilder z2;
        int i5;
        int i6;
        int i7;
        int i8;
        j96 j96Var;
        char charAt2;
        j96 j96Var2;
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
            al2 h = y1Var2.h(this);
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
        boolean z3 = (y1Var3.e() instanceof e18) || y1Var3.f();
        while (true) {
            if (z3) {
                g();
                if (!this.h) {
                    int i19 = 4;
                    if (this.g >= 4 || !Character.isLetter(Character.codePointAt(this.a, this.e))) {
                        al6 al6Var = new al6(y1Var3, (byte) 26);
                        ArrayList arrayList3 = this.i;
                        int size = arrayList3.size();
                        int i20 = i14;
                        while (true) {
                            if (i20 < size) {
                                Object obj = arrayList3.get(i20);
                                i20++;
                                byte b = ((kk0) obj).a;
                                i = i14;
                                char c2 = '\t';
                                char c3 = ' ';
                                Object obj2 = al6Var.b;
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
                                            y1VarArr[i] = new lk0();
                                            nk0Var = new nk0(y1VarArr);
                                            nk0Var.c = i23;
                                            break;
                                        }
                                        nk0Var = null;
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
                                                        rb4Var = new rb4(c, i28, i25);
                                                        if (rb4Var != null) {
                                                            y1[] y1VarArr2 = new y1[1];
                                                            y1VarArr2[i] = rb4Var;
                                                            nk0Var2 = new nk0(y1VarArr2);
                                                            nk0Var2.b = i3 + rb4Var.a.h;
                                                            nk0Var = nk0Var2;
                                                            i2 = 4;
                                                            break;
                                                        }
                                                    }
                                                    rb4Var = null;
                                                    if (rb4Var != null) {
                                                    }
                                                } else {
                                                    i30 = 3;
                                                }
                                            }
                                            if (i29 >= i30 && i28 == 0) {
                                                rb4Var = new rb4('~', i29, i25);
                                                if (rb4Var != null) {
                                                }
                                            }
                                            rb4Var = null;
                                            if (rb4Var != null) {
                                            }
                                        }
                                        nk0Var = null;
                                        i2 = 4;
                                    case 2:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            String str6 = this.a;
                                            int i32 = this.e;
                                            int b2 = yze.b('#', str6, i32, str6.length()) - i32;
                                            if (b2 != 0 && b2 <= 6) {
                                                int i33 = i32 + b2;
                                                if (i33 >= str6.length()) {
                                                    rh5Var = new rh5(b2, "");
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
                                                                    c5 = '\t';
                                                                    c4 = ' ';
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
                                                                int i36 = i35;
                                                                if (charAt9 == '\t' || charAt9 == ' ') {
                                                                    i35 = i36 - 1;
                                                                } else {
                                                                    i5 = i36;
                                                                }
                                                            } else {
                                                                i5 = i33 - 1;
                                                            }
                                                        }
                                                        rh5Var = i5 != i34 ? new rh5(b2, str6.subSequence(i33, i5 + 1).toString()) : new rh5(b2, str6.subSequence(i33, length4 + 1).toString());
                                                    }
                                                }
                                                if (rh5Var == null) {
                                                    y1[] y1VarArr3 = new y1[1];
                                                    y1VarArr3[i] = rh5Var;
                                                    nk0Var2 = new nk0(y1VarArr3);
                                                    nk0Var2.b = str6.length();
                                                } else {
                                                    char charAt10 = str6.charAt(i32);
                                                    if (charAt10 != '-') {
                                                        if (charAt10 == '=') {
                                                            if (yze.c(yze.b('=', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                                i4 = 1;
                                                                if (i4 > 0 && (z2 = al6Var.z()) != null) {
                                                                    y1[] y1VarArr4 = new y1[1];
                                                                    y1VarArr4[i] = new rh5(i4, z2.toString());
                                                                    nk0Var2 = new nk0(y1VarArr4);
                                                                    nk0Var2.b = str6.length();
                                                                    nk0Var2.a = true;
                                                                }
                                                            }
                                                        }
                                                        i4 = i;
                                                        if (i4 > 0) {
                                                            y1[] y1VarArr42 = new y1[1];
                                                            y1VarArr42[i] = new rh5(i4, z2.toString());
                                                            nk0Var2 = new nk0(y1VarArr42);
                                                            nk0Var2.b = str6.length();
                                                            nk0Var2.a = true;
                                                        }
                                                    }
                                                    if (yze.c(yze.b('-', str6, i32 + 1, str6.length()), str6.length(), str6) >= str6.length()) {
                                                        i4 = 2;
                                                        if (i4 > 0) {
                                                        }
                                                    }
                                                    i4 = i;
                                                    if (i4 > 0) {
                                                    }
                                                }
                                                nk0Var = nk0Var2;
                                                i2 = 4;
                                                break;
                                            }
                                            rh5Var = null;
                                            if (rh5Var == null) {
                                            }
                                            nk0Var = nk0Var2;
                                            i2 = 4;
                                        }
                                        nk0Var = null;
                                        i2 = 4;
                                        break;
                                    case 3:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        int i37 = i19;
                                        int i38 = this.e;
                                        String str7 = this.a;
                                        if (this.g < i37 && str7.charAt(i38) == '<') {
                                            for (int i39 = 1; i39 <= 7; i39++) {
                                                if (i39 != 7 || !(((y1) obj2).e() instanceof e18)) {
                                                    Pattern[] patternArr = ik5.e[i39];
                                                    Pattern pattern = patternArr[i];
                                                    Pattern pattern2 = patternArr[1];
                                                    if (pattern.matcher(str7.subSequence(i38, str7.length())).find()) {
                                                        y1[] y1VarArr5 = new y1[1];
                                                        y1VarArr5[i] = new ik5(pattern2);
                                                        nk0Var = new nk0(y1VarArr5);
                                                        nk0Var.b = this.b;
                                                        i2 = 4;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        nk0Var = null;
                                        i2 = 4;
                                        break;
                                    case 4:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            i2 = 4;
                                        } else if (!this.h && !(h().e() instanceof e18)) {
                                            y1[] y1VarArr6 = new y1[1];
                                            y1VarArr6[i] = new rh5();
                                            nk0Var = new nk0(y1VarArr6);
                                            i2 = 4;
                                            nk0Var.c = this.c + 4;
                                            break;
                                        } else {
                                            i2 = 4;
                                        }
                                        nk0Var = null;
                                        break;
                                    case 5:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        if (this.g < 4) {
                                            int i40 = this.e;
                                            String str8 = this.a;
                                            int length5 = str8.length();
                                            int i41 = i40;
                                            while (true) {
                                                if (i41 >= length5) {
                                                    i6 = length5 - i40;
                                                } else if ('$' != str8.charAt(i41)) {
                                                    i6 = i41 - i40;
                                                } else {
                                                    i41++;
                                                }
                                            }
                                            if (i6 >= 2 && yze.b(' ', str8, i40 + i6, length5) == length5) {
                                                yw5 yw5Var = new yw5(i6);
                                                y1[] y1VarArr7 = new y1[1];
                                                y1VarArr7[i] = yw5Var;
                                                nk0Var = new nk0(y1VarArr7);
                                                nk0Var.b = length5 + 1;
                                                i2 = 4;
                                                break;
                                            }
                                        }
                                        nk0Var = null;
                                        i2 = 4;
                                        break;
                                    case 6:
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        y1 y1Var4 = (y1) obj2;
                                        int i42 = this.g;
                                        if (i42 < 4) {
                                            int i43 = this.e;
                                            int i44 = this.c + i42;
                                            int i45 = al6Var.z() != null ? 1 : i;
                                            String str9 = this.a;
                                            char charAt11 = str9.charAt(i43);
                                            if (charAt11 == '*' || charAt11 == '+' || charAt11 == '-') {
                                                i7 = i45;
                                                i8 = i44;
                                                int i46 = i43 + 1;
                                                if (i46 >= str9.length() || (charAt2 = str9.charAt(i46)) == '\t' || charAt2 == ' ') {
                                                    h11 h11Var = new h11();
                                                    h11Var.g = charAt11;
                                                    j96Var = new j96(h11Var, i46);
                                                    if (j96Var != null) {
                                                        i96 i96Var = j96Var.a;
                                                        int i47 = j96Var.b;
                                                        int i48 = (i47 - i43) + i8;
                                                        int length6 = str9.length();
                                                        int i49 = i48;
                                                        while (true) {
                                                            if (i47 < length6) {
                                                                char charAt12 = str9.charAt(i47);
                                                                int i50 = i47;
                                                                if (charAt12 == '\t') {
                                                                    i49 = (4 - (i49 % 4)) + i49;
                                                                } else if (charAt12 == ' ') {
                                                                    i49++;
                                                                } else {
                                                                    i9 = 1;
                                                                }
                                                                i47 = i50 + 1;
                                                            } else {
                                                                i9 = i;
                                                            }
                                                        }
                                                        if (i7 == 0 || ((!(i96Var instanceof gx7) || ((gx7) i96Var).g == 1) && i9 != 0)) {
                                                            if (i9 == 0 || i49 - i48 > 4) {
                                                                i49 = i48 + 1;
                                                            }
                                                            j96Var2 = new j96(i96Var, i49);
                                                            if (j96Var2 != null) {
                                                                i96 i96Var2 = j96Var2.a;
                                                                int i51 = j96Var2.b;
                                                                q96 q96Var = new q96(i51 - this.c);
                                                                if (y1Var4 instanceof k96) {
                                                                    i96 i96Var3 = ((k96) y1Var4).a;
                                                                    if ((((i96Var3 instanceof h11) && (i96Var2 instanceof h11)) ? Character.valueOf(((h11) i96Var3).g).equals(Character.valueOf(((h11) i96Var2).g)) : ((i96Var3 instanceof gx7) && (i96Var2 instanceof gx7)) ? Character.valueOf(((gx7) i96Var3).h).equals(Character.valueOf(((gx7) i96Var2).h)) : i) != 0) {
                                                                        y1[] y1VarArr8 = new y1[1];
                                                                        y1VarArr8[i] = q96Var;
                                                                        nk0Var2 = new nk0(y1VarArr8);
                                                                        nk0Var2.c = i51;
                                                                        nk0Var = nk0Var2;
                                                                    }
                                                                }
                                                                k96 k96Var = new k96(i96Var2);
                                                                y1[] y1VarArr9 = new y1[2];
                                                                y1VarArr9[i] = k96Var;
                                                                y1VarArr9[1] = q96Var;
                                                                nk0Var2 = new nk0(y1VarArr9);
                                                                nk0Var2.c = i51;
                                                                nk0Var = nk0Var2;
                                                            }
                                                        }
                                                    }
                                                    j96Var2 = null;
                                                    if (j96Var2 != null) {
                                                    }
                                                }
                                                j96Var = null;
                                                if (j96Var != null) {
                                                }
                                                j96Var2 = null;
                                                if (j96Var2 != null) {
                                                }
                                            } else {
                                                int length7 = str9.length();
                                                int i52 = i43;
                                                int i53 = i;
                                                while (true) {
                                                    i7 = i45;
                                                    if (i52 < length7) {
                                                        charAt3 = str9.charAt(i52);
                                                        i8 = i44;
                                                        if (charAt3 != ')' && charAt3 != '.') {
                                                            switch (charAt3) {
                                                                case '0':
                                                                case '1':
                                                                case '2':
                                                                case lq7.n0 /* 51 */:
                                                                case lq7.o0 /* 52 */:
                                                                case lq7.p0 /* 53 */:
                                                                case lq7.q0 /* 54 */:
                                                                case lq7.r0 /* 55 */:
                                                                case '8':
                                                                case lq7.t0 /* 57 */:
                                                                    i53++;
                                                                    if (i53 > 9) {
                                                                        break;
                                                                    } else {
                                                                        i52++;
                                                                        i45 = i7;
                                                                        i44 = i8;
                                                                    }
                                                            }
                                                            if (j96Var != null) {
                                                            }
                                                            j96Var2 = null;
                                                            if (j96Var2 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        i8 = i44;
                                                    }
                                                }
                                                if (i53 >= 1 && ((i10 = i52 + 1) >= str9.length() || (charAt4 = str9.charAt(i10)) == '\t' || charAt4 == ' ')) {
                                                    String charSequence = str9.subSequence(i43, i52).toString();
                                                    gx7 gx7Var = new gx7();
                                                    gx7Var.g = Integer.parseInt(charSequence);
                                                    gx7Var.h = charAt3;
                                                    j96Var = new j96(gx7Var, i10);
                                                    if (j96Var != null) {
                                                    }
                                                    j96Var2 = null;
                                                    if (j96Var2 != null) {
                                                    }
                                                }
                                                j96Var = null;
                                                if (j96Var != null) {
                                                }
                                                j96Var2 = null;
                                                if (j96Var2 != null) {
                                                }
                                            }
                                            i2 = 4;
                                            break;
                                        }
                                        nk0Var = null;
                                        i2 = 4;
                                        break;
                                    case 7:
                                        String str10 = this.a;
                                        StringBuilder z4 = al6Var.z();
                                        if (z4 != null && z4.toString().contains("|") && !z4.toString().contains("\n")) {
                                            CharSequence subSequence = str10.subSequence(this.b, str10.length());
                                            ArrayList arrayList4 = new ArrayList();
                                            int i54 = i;
                                            int i55 = i54;
                                            int i56 = i55;
                                            while (true) {
                                                if (i55 >= subSequence.length()) {
                                                    y1Var = y1Var3;
                                                    z = isEmpty;
                                                    break;
                                                } else {
                                                    char charAt13 = subSequence.charAt(i55);
                                                    y1Var = y1Var3;
                                                    if (charAt13 == '\t' || charAt13 == ' ') {
                                                        z = isEmpty;
                                                        i55++;
                                                    } else {
                                                        z = isEmpty;
                                                        if (charAt13 == '-' || charAt13 == ':') {
                                                            if (i56 != 0 || arrayList4.isEmpty()) {
                                                                if (charAt13 == ':') {
                                                                    i55++;
                                                                    i11 = 1;
                                                                } else {
                                                                    i11 = i;
                                                                }
                                                                int i57 = i;
                                                                while (i55 < subSequence.length() && subSequence.charAt(i55) == '-') {
                                                                    i55++;
                                                                    i57 = 1;
                                                                }
                                                                if (i57 != 0) {
                                                                    if (i55 >= subSequence.length() || subSequence.charAt(i55) != ':') {
                                                                        i12 = i;
                                                                    } else {
                                                                        i55++;
                                                                        i12 = 1;
                                                                    }
                                                                    arrayList4.add(i11 != 0 ? i12 != 0 ? dmb.b : dmb.a : i12 != 0 ? dmb.c : null);
                                                                    i56 = i;
                                                                }
                                                            }
                                                        } else if (charAt13 == '|') {
                                                            i55++;
                                                            i56++;
                                                            if (i56 <= 1) {
                                                                i54 = 1;
                                                            }
                                                        }
                                                    }
                                                    y1Var3 = y1Var;
                                                    isEmpty = z;
                                                }
                                            }
                                            arrayList4 = null;
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                ArrayList i58 = ylb.i(z4);
                                                if (arrayList4.size() >= i58.size()) {
                                                    ylb ylbVar = new ylb(arrayList4, i58);
                                                    y1[] y1VarArr10 = new y1[1];
                                                    y1VarArr10[i] = ylbVar;
                                                    nk0 nk0Var3 = new nk0(y1VarArr10);
                                                    nk0Var3.b = this.b;
                                                    nk0Var3.a = true;
                                                    nk0Var = nk0Var3;
                                                    i2 = 4;
                                                    break;
                                                }
                                            }
                                        } else {
                                            y1Var = y1Var3;
                                            z = isEmpty;
                                        }
                                        nk0Var = null;
                                        i2 = 4;
                                        break;
                                    default:
                                        if (this.g < i19) {
                                            int i59 = this.e;
                                            String str11 = this.a;
                                            int length8 = str11.length();
                                            int i60 = i;
                                            int i61 = i60;
                                            int i62 = i61;
                                            while (true) {
                                                if (i59 >= length8) {
                                                    int i63 = i60;
                                                    int i64 = i61;
                                                    int i65 = i62;
                                                    if ((i63 >= 3 && i64 == 0 && i65 == 0) || ((i64 >= 3 && i63 == 0 && i65 == 0) || (i65 >= 3 && i63 == 0 && i64 == 0))) {
                                                        y1[] y1VarArr11 = new y1[1];
                                                        y1VarArr11[i] = new wp3((byte) 1);
                                                        nk0Var = new nk0(y1VarArr11);
                                                        nk0Var.b = str11.length();
                                                    }
                                                } else {
                                                    char charAt14 = str11.charAt(i59);
                                                    if (charAt14 == c2 || charAt14 == c3) {
                                                        i13 = i60;
                                                        i61 = i61;
                                                        i62 = i62;
                                                    } else if (charAt14 != '*') {
                                                        if (charAt14 == '-') {
                                                            i60++;
                                                        } else if (charAt14 == '_') {
                                                            i61++;
                                                        }
                                                        i13 = i60;
                                                    } else {
                                                        i13 = i60;
                                                        i62++;
                                                    }
                                                    i59++;
                                                    i60 = i13;
                                                    c3 = ' ';
                                                    c2 = '\t';
                                                }
                                            }
                                        }
                                        nk0Var = null;
                                        y1Var = y1Var3;
                                        z = isEmpty;
                                        i2 = 4;
                                        break;
                                }
                                if (nk0Var == null) {
                                    i19 = i2;
                                    i14 = i;
                                    y1Var3 = y1Var;
                                    isEmpty = z;
                                }
                            } else {
                                i = i14;
                                y1Var = y1Var3;
                                z = isEmpty;
                                nk0Var = null;
                            }
                        }
                        if (nk0Var == null) {
                            k(this.e);
                        } else {
                            if (z) {
                                isEmpty = z;
                            } else {
                                f(arrayList2);
                                isEmpty = true;
                            }
                            int i66 = nk0Var.b;
                            if (i66 != -1) {
                                k(i66);
                            } else {
                                int i67 = nk0Var.c;
                                if (i67 != -1) {
                                    j(i67);
                                }
                            }
                            if (nk0Var.a) {
                                y1 h2 = h();
                                se4.w(1, arrayList);
                                this.o.remove(h2);
                                if (h2 instanceof f18) {
                                    b((f18) h2);
                                }
                                h2.e().g();
                            }
                            y1[] y1VarArr12 = (y1[]) nk0Var.d;
                            int length9 = y1VarArr12.length;
                            y1Var3 = y1Var;
                            for (int i68 = i; i68 < length9; i68++) {
                                y1Var3 = y1VarArr12[i68];
                                a(y1Var3);
                                z3 = y1Var3.f();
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
            a(new f18());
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
