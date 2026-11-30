// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yr5 implements wr5 {
    public static final Pattern i = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern j = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern k = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern l = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern m = Pattern.compile("`+");
    public static final Pattern n = Pattern.compile("^`+");
    public static final Pattern o = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern p = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern q = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern r = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern s = Pattern.compile("\\s+");
    public static final Pattern t = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final HashMap c;
    public final wn4 d;
    public String e;
    public int f;
    public af3 g;
    public bz0 h;

    public yr5(wn4 wn4Var) {
        ArrayList arrayList = (ArrayList) wn4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new lx((byte) 0), new lx((byte) 1)), hashMap);
        c(arrayList, hashMap);
        this.c = hashMap;
        Set keySet = hashMap.keySet();
        BitSet bitSet = new BitSet();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        this.b = bitSet;
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        this.a = bitSet2;
        this.d = wn4Var;
    }

    public static void b(char c, bf3 bf3Var, HashMap hashMap) {
        if (((bf3) hashMap.put(Character.valueOf(c), bf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        hua huaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bf3 bf3Var = (bf3) it.next();
            char e = bf3Var.e();
            char b = bf3Var.b();
            if (e == b) {
                bf3 bf3Var2 = (bf3) hashMap.get(Character.valueOf(e));
                if (bf3Var2 == null || bf3Var2.e() != bf3Var2.b()) {
                    b(e, bf3Var, hashMap);
                } else {
                    if (bf3Var2 instanceof hua) {
                        huaVar = (hua) bf3Var2;
                    } else {
                        hua huaVar2 = new hua(e);
                        huaVar2.f(bf3Var2);
                        huaVar = huaVar2;
                    }
                    huaVar.f(bf3Var);
                    hashMap.put(Character.valueOf(e), huaVar);
                }
            } else {
                b(e, bf3Var, hashMap);
                b(b, bf3Var, hashMap);
            }
        }
    }

    public static void e(nob nobVar, nob nobVar2, int i2) {
        if (nobVar == null || nobVar2 == null || nobVar == nobVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(nobVar.g);
        hl6 hl6Var = (hl6) nobVar.f;
        hl6 hl6Var2 = (hl6) nobVar2.f;
        while (hl6Var != hl6Var2) {
            sb.append(((nob) hl6Var).g);
            hl6 hl6Var3 = (hl6) hl6Var.f;
            hl6Var.g();
            hl6Var = hl6Var3;
        }
        nobVar.g = sb.toString();
    }

    public static void f(hl6 hl6Var, hl6 hl6Var2) {
        nob nobVar = null;
        nob nobVar2 = null;
        int i2 = 0;
        while (hl6Var != null) {
            if (hl6Var instanceof nob) {
                nobVar2 = (nob) hl6Var;
                if (nobVar == null) {
                    nobVar = nobVar2;
                }
                i2 = nobVar2.g.length() + i2;
            } else {
                e(nobVar, nobVar2, i2);
                nobVar = null;
                nobVar2 = null;
                i2 = 0;
            }
            if (hl6Var == hl6Var2) {
                break;
            } else {
                hl6Var = (hl6) hl6Var.f;
            }
        }
        e(nobVar, nobVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [nob] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [nob] */
    /* JADX WARN: Type inference failed for: r2v55, types: [b34] */
    /* JADX WARN: Type inference failed for: r2v60, types: [nob] */
    /* JADX WARN: Type inference failed for: r2v61, types: [hl6, ho5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [ho5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [ho5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [hk2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [xz1] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // wr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, hl6 hl6Var) {
        int i2;
        b34 b34Var;
        hl6 hl6Var2;
        ?? nobVar;
        nob nobVar2;
        byte b;
        ho5 ho5Var;
        String d;
        hl6 hl6Var3;
        int i3;
        boolean z;
        String str2;
        String str3;
        ?? r4;
        ?? r8;
        ?? r9;
        this.e = str.trim();
        int i4 = 0;
        this.f = 0;
        nob nobVar3 = null;
        this.g = null;
        this.h = null;
        hl6 hl6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (hl6Var4 instanceof nob) {
                        nob nobVar4 = (nob) hl6Var4;
                        if (nobVar4.g.endsWith(" ")) {
                            String str4 = nobVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                nobVar4.g = ls2.m(end, 0, str4);
                            }
                            b34Var = end >= 2 ? new b34((byte) 1) : new b34((byte) 2);
                            hl6Var2 = b34Var;
                        }
                    }
                    i2 = 0;
                    b34Var = new b34((byte) 2);
                    hl6Var2 = b34Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            nobVar2 = new nob(gk5.a(d2));
                            hl6Var2 = nobVar2;
                        }
                        hl6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case lq7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    nob nobVar5 = new nob("[");
                                    bz0 bz0Var = this.h;
                                    bz0 bz0Var2 = new bz0(nobVar5, i5, bz0Var, this.g, false);
                                    if (bz0Var != null) {
                                        bz0Var.d = true;
                                    }
                                    this.h = bz0Var2;
                                    hl6Var2 = nobVar5;
                                    break;
                                case lq7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        nobVar = new b34((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                nob nobVar6 = new nob(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                hl6Var2 = nobVar6;
                                                break;
                                            }
                                        }
                                        nobVar = new nob("\\");
                                    }
                                    hl6Var2 = nobVar;
                                    break;
                                case lq7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    bz0 bz0Var3 = this.h;
                                    if (bz0Var3 == null) {
                                        hl6Var3 = new nob("]");
                                        break;
                                    } else {
                                        nob nobVar7 = (nob) bz0Var3.e;
                                        boolean z2 = bz0Var3.a;
                                        if (!bz0Var3.c) {
                                            this.h = (bz0) bz0Var3.f;
                                            hl6Var3 = new nob("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = fxe.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = g54.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = fxe.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = g54.a(substring2);
                                                        }
                                                        d(pattern);
                                                    } else {
                                                        str3 = null;
                                                    }
                                                    if (g() == ')') {
                                                        this.f++;
                                                        z = true;
                                                    } else {
                                                        this.f = i8;
                                                        z = false;
                                                    }
                                                    if (!z) {
                                                        int i11 = this.f;
                                                        if (i11 < this.e.length() && this.e.charAt(this.f) == '[') {
                                                            int i12 = this.f + 1;
                                                            int b2 = fxe.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !bz0Var3.d ? this.e.substring(bz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = g54.a;
                                                            o86 o86Var = (o86) ((Map) this.d.c).get(g54.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (o86Var != null) {
                                                                str2 = o86Var.h;
                                                                str3 = o86Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (bz0) this.h.f;
                                                        nobVar = new nob("]");
                                                    } else {
                                                        nobVar = z2 ? new ho5(str2, str3, (byte) 0) : new ho5(str2, str3, (byte) 1);
                                                        hl6 hl6Var5 = (hl6) nobVar7.f;
                                                        while (hl6Var5 != null) {
                                                            hl6 hl6Var6 = (hl6) hl6Var5.f;
                                                            nobVar.b(hl6Var5);
                                                            hl6Var5 = hl6Var6;
                                                        }
                                                        h((af3) bz0Var3.g);
                                                        hl6 hl6Var7 = (hl6) nobVar.c;
                                                        hl6 hl6Var8 = (hl6) nobVar.d;
                                                        if (hl6Var7 != hl6Var8) {
                                                            f(hl6Var7, hl6Var8);
                                                        }
                                                        nobVar7.g();
                                                        bz0 bz0Var4 = (bz0) this.h.f;
                                                        this.h = bz0Var4;
                                                        if (!z2) {
                                                            while (bz0Var4 != null) {
                                                                if (!bz0Var4.a) {
                                                                    bz0Var4.c = false;
                                                                }
                                                                bz0Var4 = (bz0) bz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    hl6Var2 = nobVar;
                                                    break;
                                                } else {
                                                    z = false;
                                                }
                                            } else {
                                                i3 = 1;
                                                z = false;
                                                str2 = null;
                                            }
                                            str3 = null;
                                            if (!z) {
                                            }
                                            if (z) {
                                            }
                                            hl6Var2 = nobVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        bf3 bf3Var = (bf3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < bf3Var.c()) {
                                            this.f = i15;
                                            r9 = nobVar3;
                                        } else {
                                            String substring4 = i15 == 0 ? "\n" : this.e.substring(i15 - 1, i15);
                                            char g3 = g();
                                            String valueOf = g3 != 0 ? String.valueOf(g3) : "\n";
                                            Pattern pattern3 = i;
                                            boolean matches = pattern3.matcher(substring4).matches();
                                            Pattern pattern4 = r;
                                            boolean matches2 = pattern4.matcher(substring4).matches();
                                            boolean matches3 = pattern3.matcher(valueOf).matches();
                                            boolean matches4 = pattern4.matcher(valueOf).matches();
                                            int i17 = (matches4 || !(!matches3 || matches2 || matches)) ? i4 : 1;
                                            int i18 = (matches2 || !(!matches || matches4 || matches3)) ? i4 : 1;
                                            if (g == '_') {
                                                int i19 = (i17 == 0 || !(i18 == 0 || matches)) ? i4 : 1;
                                                if (i18 == 0 || !(i17 == 0 || matches3)) {
                                                    r8 = i4;
                                                    r4 = i19;
                                                } else {
                                                    r8 = 1;
                                                    r4 = i19;
                                                }
                                            } else {
                                                int i20 = (i17 == 0 || g != bf3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != bf3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new xz1(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            nob nobVar8 = new nob(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            af3 af3Var = this.g;
                                            af3 af3Var2 = new af3(nobVar8, g, z3, z4, af3Var);
                                            this.g = af3Var2;
                                            af3Var2.g = i22;
                                            af3Var2.h = i22;
                                            if (af3Var != null) {
                                                af3Var.f = af3Var2;
                                            }
                                            hl6Var2 = nobVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        hl6Var2 = nobVar3;
                                        i2 = i4;
                                    } else {
                                        int i24 = this.f;
                                        int length = this.e.length();
                                        while (true) {
                                            int i25 = this.f;
                                            if (i25 != length) {
                                                if (!this.a.get(this.e.charAt(i25))) {
                                                    this.f++;
                                                }
                                            }
                                        }
                                        int i26 = this.f;
                                        if (i24 != i26) {
                                            hl6Var2 = new nob(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        hl6Var2 = nobVar3;
                                        i2 = i4;
                                    }
                                    break;
                            }
                        } else {
                            String d3 = d(n);
                            if (d3 != null) {
                                int i27 = this.f;
                                do {
                                    d = d(m);
                                    if (d == null) {
                                        this.f = i27;
                                        nobVar2 = new nob(d3);
                                        hl6Var2 = nobVar2;
                                    }
                                } while (!d.equals(d3));
                                hk2 hk2Var = new hk2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (yze.b(' ', replace, 0, length2) != length2) {
                                        replace = ls2.m(1, 1, replace);
                                    }
                                }
                                hk2Var.h = replace;
                                hl6Var3 = hk2Var;
                            }
                            hl6Var2 = null;
                        }
                        hl6Var2 = hl6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = ls2.m(1, 1, d4);
                            ho5Var = new ho5("mailto:".concat(m2), null, (byte) 1);
                            ho5Var.b(new nob(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = ls2.m(1, 1, d5);
                                ho5Var = new ho5(m3, null, (byte) 1);
                                ho5Var.b(new nob(m3));
                            } else {
                                hl6Var2 = null;
                                if (hl6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? hk2Var2 = new hk2(b);
                                        hk2Var2.h = d6;
                                        nobVar2 = hk2Var2;
                                        hl6Var2 = nobVar2;
                                    }
                                    hl6Var2 = null;
                                }
                            }
                        }
                        hl6Var2 = ho5Var;
                        if (hl6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        nob nobVar9 = new nob("![");
                        bz0 bz0Var5 = this.h;
                        bz0 bz0Var6 = new bz0(nobVar9, i28, bz0Var5, this.g, true);
                        if (bz0Var5 != null) {
                            bz0Var5.d = true;
                        }
                        this.h = bz0Var6;
                        hl6Var2 = nobVar9;
                        i2 = 0;
                    } else {
                        nobVar = new nob("!");
                        hl6Var2 = nobVar;
                        i2 = 0;
                    }
                }
                if (hl6Var2 != null) {
                    hl6Var4 = hl6Var2;
                    if (hl6Var4 != null) {
                        h(null);
                        hl6 hl6Var9 = (hl6) hl6Var.c;
                        hl6 hl6Var10 = (hl6) hl6Var.d;
                        if (hl6Var9 == hl6Var10) {
                            return;
                        }
                        f(hl6Var9, hl6Var10);
                        return;
                    }
                    hl6Var.b(hl6Var4);
                    i4 = i2;
                    nobVar3 = null;
                } else {
                    this.f++;
                    nobVar3 = new nob(String.valueOf(g));
                }
            }
            hl6Var4 = nobVar3;
            if (hl6Var4 != null) {
            }
        }
    }

    public final String d(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    public final char g() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    public final void h(af3 af3Var) {
        boolean z;
        hl6 hl6Var;
        HashMap hashMap = new HashMap();
        af3 af3Var2 = this.g;
        while (af3Var2 != null) {
            af3 af3Var3 = af3Var2.e;
            if (af3Var3 == af3Var) {
                break;
            } else {
                af3Var2 = af3Var3;
            }
        }
        while (af3Var2 != null) {
            nob nobVar = af3Var2.a;
            char c = af3Var2.b;
            bf3 bf3Var = (bf3) this.c.get(Character.valueOf(c));
            if (!af3Var2.d || bf3Var == null) {
                af3Var2 = af3Var2.f;
            } else {
                char e = bf3Var.e();
                af3 af3Var4 = af3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    af3Var4 = af3Var4.e;
                    if (af3Var4 == null || af3Var4 == af3Var || af3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (af3Var4.c && af3Var4.b == e) {
                        i2 = bf3Var.d(af3Var4, af3Var2);
                        z2 = true;
                        if (i2 > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (z2) {
                    nob nobVar2 = af3Var4.a;
                    af3Var4.g -= i2;
                    af3Var2.g -= i2;
                    nobVar2.g = ls2.m(i2, 0, nobVar2.g);
                    nobVar.g = ls2.m(i2, 0, nobVar.g);
                    af3 af3Var5 = af3Var2.e;
                    while (af3Var5 != null && af3Var5 != af3Var4) {
                        af3 af3Var6 = af3Var5.e;
                        i(af3Var5);
                        af3Var5 = af3Var6;
                    }
                    if (nobVar2 != nobVar && (hl6Var = (hl6) nobVar2.f) != nobVar) {
                        f(hl6Var, (hl6) nobVar.e);
                    }
                    bf3Var.a(nobVar2, nobVar, i2);
                    if (af3Var4.g == 0) {
                        af3Var4.a.g();
                        i(af3Var4);
                    }
                    if (af3Var2.g == 0) {
                        af3 af3Var7 = af3Var2.f;
                        nobVar.g();
                        i(af3Var2);
                        af3Var2 = af3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), af3Var2.e);
                        if (!af3Var2.c) {
                            i(af3Var2);
                        }
                    }
                    af3Var2 = af3Var2.f;
                }
            }
        }
        while (true) {
            af3 af3Var8 = this.g;
            if (af3Var8 == null || af3Var8 == af3Var) {
                return;
            } else {
                i(af3Var8);
            }
        }
    }

    public final void i(af3 af3Var) {
        af3 af3Var2 = af3Var.e;
        if (af3Var2 != null) {
            af3Var2.f = af3Var.f;
        }
        af3 af3Var3 = af3Var.f;
        if (af3Var3 == null) {
            this.g = af3Var2;
        } else {
            af3Var3.e = af3Var2;
        }
    }
}
