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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xt5 implements vt5 {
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
    public final cq4 d;
    public String e;
    public int f;
    public ng3 g;
    public zz0 h;

    public xt5(cq4 cq4Var) {
        ArrayList arrayList = (ArrayList) cq4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new yx((byte) 0), new yx((byte) 1)), hashMap);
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
        this.d = cq4Var;
    }

    public static void b(char c, og3 og3Var, HashMap hashMap) {
        if (((og3) hashMap.put(Character.valueOf(c), og3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        sxa sxaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            og3 og3Var = (og3) it.next();
            char e = og3Var.e();
            char b = og3Var.b();
            if (e == b) {
                og3 og3Var2 = (og3) hashMap.get(Character.valueOf(e));
                if (og3Var2 == null || og3Var2.e() != og3Var2.b()) {
                    b(e, og3Var, hashMap);
                } else {
                    if (og3Var2 instanceof sxa) {
                        sxaVar = (sxa) og3Var2;
                    } else {
                        sxa sxaVar2 = new sxa(e);
                        sxaVar2.f(og3Var2);
                        sxaVar = sxaVar2;
                    }
                    sxaVar.f(og3Var);
                    hashMap.put(Character.valueOf(e), sxaVar);
                }
            } else {
                b(e, og3Var, hashMap);
                b(b, og3Var, hashMap);
            }
        }
    }

    public static void e(bsb bsbVar, bsb bsbVar2, int i2) {
        if (bsbVar == null || bsbVar2 == null || bsbVar == bsbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(bsbVar.g);
        jn6 jn6Var = (jn6) bsbVar.f;
        jn6 jn6Var2 = (jn6) bsbVar2.f;
        while (jn6Var != jn6Var2) {
            sb.append(((bsb) jn6Var).g);
            jn6 jn6Var3 = (jn6) jn6Var.f;
            jn6Var.g();
            jn6Var = jn6Var3;
        }
        bsbVar.g = sb.toString();
    }

    public static void f(jn6 jn6Var, jn6 jn6Var2) {
        bsb bsbVar = null;
        bsb bsbVar2 = null;
        int i2 = 0;
        while (jn6Var != null) {
            if (jn6Var instanceof bsb) {
                bsbVar2 = (bsb) jn6Var;
                if (bsbVar == null) {
                    bsbVar = bsbVar2;
                }
                i2 = bsbVar2.g.length() + i2;
            } else {
                e(bsbVar, bsbVar2, i2);
                bsbVar = null;
                bsbVar2 = null;
                i2 = 0;
            }
            if (jn6Var == jn6Var2) {
                break;
            } else {
                jn6Var = (jn6) jn6Var.f;
            }
        }
        e(bsbVar, bsbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [bsb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [bsb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [t44] */
    /* JADX WARN: Type inference failed for: r2v60, types: [bsb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [gq5, jn6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [gq5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [gq5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [nl2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [v02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // vt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, jn6 jn6Var) {
        int i2;
        t44 t44Var;
        jn6 jn6Var2;
        ?? bsbVar;
        bsb bsbVar2;
        byte b;
        gq5 gq5Var;
        String d;
        jn6 jn6Var3;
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
        bsb bsbVar3 = null;
        this.g = null;
        this.h = null;
        jn6 jn6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (jn6Var4 instanceof bsb) {
                        bsb bsbVar4 = (bsb) jn6Var4;
                        if (bsbVar4.g.endsWith(" ")) {
                            String str4 = bsbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                bsbVar4.g = zt2.m(end, 0, str4);
                            }
                            t44Var = end >= 2 ? new t44((byte) 1) : new t44((byte) 2);
                            jn6Var2 = t44Var;
                        }
                    }
                    i2 = 0;
                    t44Var = new t44((byte) 2);
                    jn6Var2 = t44Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            bsbVar2 = new bsb(gm5.a(d2));
                            jn6Var2 = bsbVar2;
                        }
                        jn6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case rt7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    bsb bsbVar5 = new bsb("[");
                                    zz0 zz0Var = this.h;
                                    zz0 zz0Var2 = new zz0(bsbVar5, i5, zz0Var, this.g, false);
                                    if (zz0Var != null) {
                                        zz0Var.d = true;
                                    }
                                    this.h = zz0Var2;
                                    jn6Var2 = bsbVar5;
                                    break;
                                case rt7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        bsbVar = new t44((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                bsb bsbVar6 = new bsb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                jn6Var2 = bsbVar6;
                                                break;
                                            }
                                        }
                                        bsbVar = new bsb("\\");
                                    }
                                    jn6Var2 = bsbVar;
                                    break;
                                case rt7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    zz0 zz0Var3 = this.h;
                                    if (zz0Var3 == null) {
                                        jn6Var3 = new bsb("]");
                                        break;
                                    } else {
                                        bsb bsbVar7 = (bsb) zz0Var3.e;
                                        boolean z2 = zz0Var3.a;
                                        if (!zz0Var3.c) {
                                            this.h = (zz0) zz0Var3.f;
                                            jn6Var3 = new bsb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = x0f.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = w64.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = x0f.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = w64.a(substring2);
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
                                                            int b2 = x0f.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !zz0Var3.d ? this.e.substring(zz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = w64.a;
                                                            ra6 ra6Var = (ra6) ((Map) this.d.c).get(w64.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (ra6Var != null) {
                                                                str2 = ra6Var.h;
                                                                str3 = ra6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (zz0) this.h.f;
                                                        bsbVar = new bsb("]");
                                                    } else {
                                                        bsbVar = z2 ? new gq5(str2, str3, (byte) 0) : new gq5(str2, str3, (byte) 1);
                                                        jn6 jn6Var5 = (jn6) bsbVar7.f;
                                                        while (jn6Var5 != null) {
                                                            jn6 jn6Var6 = (jn6) jn6Var5.f;
                                                            bsbVar.b(jn6Var5);
                                                            jn6Var5 = jn6Var6;
                                                        }
                                                        h((ng3) zz0Var3.g);
                                                        jn6 jn6Var7 = (jn6) bsbVar.c;
                                                        jn6 jn6Var8 = (jn6) bsbVar.d;
                                                        if (jn6Var7 != jn6Var8) {
                                                            f(jn6Var7, jn6Var8);
                                                        }
                                                        bsbVar7.g();
                                                        zz0 zz0Var4 = (zz0) this.h.f;
                                                        this.h = zz0Var4;
                                                        if (!z2) {
                                                            while (zz0Var4 != null) {
                                                                if (!zz0Var4.a) {
                                                                    zz0Var4.c = false;
                                                                }
                                                                zz0Var4 = (zz0) zz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    jn6Var2 = bsbVar;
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
                                            jn6Var2 = bsbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        og3 og3Var = (og3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < og3Var.c()) {
                                            this.f = i15;
                                            r9 = bsbVar3;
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
                                                int i20 = (i17 == 0 || g != og3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != og3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new v02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            bsb bsbVar8 = new bsb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            ng3 ng3Var = this.g;
                                            ng3 ng3Var2 = new ng3(bsbVar8, g, z3, z4, ng3Var);
                                            this.g = ng3Var2;
                                            ng3Var2.g = i22;
                                            ng3Var2.h = i22;
                                            if (ng3Var != null) {
                                                ng3Var.f = ng3Var2;
                                            }
                                            jn6Var2 = bsbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        jn6Var2 = bsbVar3;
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
                                            jn6Var2 = new bsb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        jn6Var2 = bsbVar3;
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
                                        bsbVar2 = new bsb(d3);
                                        jn6Var2 = bsbVar2;
                                    }
                                } while (!d.equals(d3));
                                nl2 nl2Var = new nl2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (v3f.b(' ', replace, 0, length2) != length2) {
                                        replace = zt2.m(1, 1, replace);
                                    }
                                }
                                nl2Var.h = replace;
                                jn6Var3 = nl2Var;
                            }
                            jn6Var2 = null;
                        }
                        jn6Var2 = jn6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = zt2.m(1, 1, d4);
                            gq5Var = new gq5("mailto:".concat(m2), null, (byte) 1);
                            gq5Var.b(new bsb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = zt2.m(1, 1, d5);
                                gq5Var = new gq5(m3, null, (byte) 1);
                                gq5Var.b(new bsb(m3));
                            } else {
                                jn6Var2 = null;
                                if (jn6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? nl2Var2 = new nl2(b);
                                        nl2Var2.h = d6;
                                        bsbVar2 = nl2Var2;
                                        jn6Var2 = bsbVar2;
                                    }
                                    jn6Var2 = null;
                                }
                            }
                        }
                        jn6Var2 = gq5Var;
                        if (jn6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        bsb bsbVar9 = new bsb("![");
                        zz0 zz0Var5 = this.h;
                        zz0 zz0Var6 = new zz0(bsbVar9, i28, zz0Var5, this.g, true);
                        if (zz0Var5 != null) {
                            zz0Var5.d = true;
                        }
                        this.h = zz0Var6;
                        jn6Var2 = bsbVar9;
                        i2 = 0;
                    } else {
                        bsbVar = new bsb("!");
                        jn6Var2 = bsbVar;
                        i2 = 0;
                    }
                }
                if (jn6Var2 != null) {
                    jn6Var4 = jn6Var2;
                    if (jn6Var4 != null) {
                        h(null);
                        jn6 jn6Var9 = (jn6) jn6Var.c;
                        jn6 jn6Var10 = (jn6) jn6Var.d;
                        if (jn6Var9 == jn6Var10) {
                            return;
                        }
                        f(jn6Var9, jn6Var10);
                        return;
                    }
                    jn6Var.b(jn6Var4);
                    i4 = i2;
                    bsbVar3 = null;
                } else {
                    this.f++;
                    bsbVar3 = new bsb(String.valueOf(g));
                }
            }
            jn6Var4 = bsbVar3;
            if (jn6Var4 != null) {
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

    public final void h(ng3 ng3Var) {
        boolean z;
        jn6 jn6Var;
        HashMap hashMap = new HashMap();
        ng3 ng3Var2 = this.g;
        while (ng3Var2 != null) {
            ng3 ng3Var3 = ng3Var2.e;
            if (ng3Var3 == ng3Var) {
                break;
            } else {
                ng3Var2 = ng3Var3;
            }
        }
        while (ng3Var2 != null) {
            bsb bsbVar = ng3Var2.a;
            char c = ng3Var2.b;
            og3 og3Var = (og3) this.c.get(Character.valueOf(c));
            if (!ng3Var2.d || og3Var == null) {
                ng3Var2 = ng3Var2.f;
            } else {
                char e = og3Var.e();
                ng3 ng3Var4 = ng3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    ng3Var4 = ng3Var4.e;
                    if (ng3Var4 == null || ng3Var4 == ng3Var || ng3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (ng3Var4.c && ng3Var4.b == e) {
                        i2 = og3Var.d(ng3Var4, ng3Var2);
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
                    bsb bsbVar2 = ng3Var4.a;
                    ng3Var4.g -= i2;
                    ng3Var2.g -= i2;
                    bsbVar2.g = zt2.m(i2, 0, bsbVar2.g);
                    bsbVar.g = zt2.m(i2, 0, bsbVar.g);
                    ng3 ng3Var5 = ng3Var2.e;
                    while (ng3Var5 != null && ng3Var5 != ng3Var4) {
                        ng3 ng3Var6 = ng3Var5.e;
                        i(ng3Var5);
                        ng3Var5 = ng3Var6;
                    }
                    if (bsbVar2 != bsbVar && (jn6Var = (jn6) bsbVar2.f) != bsbVar) {
                        f(jn6Var, (jn6) bsbVar.e);
                    }
                    og3Var.a(bsbVar2, bsbVar, i2);
                    if (ng3Var4.g == 0) {
                        ng3Var4.a.g();
                        i(ng3Var4);
                    }
                    if (ng3Var2.g == 0) {
                        ng3 ng3Var7 = ng3Var2.f;
                        bsbVar.g();
                        i(ng3Var2);
                        ng3Var2 = ng3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), ng3Var2.e);
                        if (!ng3Var2.c) {
                            i(ng3Var2);
                        }
                    }
                    ng3Var2 = ng3Var2.f;
                }
            }
        }
        while (true) {
            ng3 ng3Var8 = this.g;
            if (ng3Var8 == null || ng3Var8 == ng3Var) {
                return;
            } else {
                i(ng3Var8);
            }
        }
    }

    public final void i(ng3 ng3Var) {
        ng3 ng3Var2 = ng3Var.e;
        if (ng3Var2 != null) {
            ng3Var2.f = ng3Var.f;
        }
        ng3 ng3Var3 = ng3Var.f;
        if (ng3Var3 == null) {
            this.g = ng3Var2;
        } else {
            ng3Var3.e = ng3Var2;
        }
    }
}
