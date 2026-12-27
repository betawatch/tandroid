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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z16 implements x16 {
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
    public final si4 d;
    public String e;
    public int f;
    public uk3 g;
    public s11 h;

    public z16(si4 si4Var) {
        ArrayList arrayList = (ArrayList) si4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new mz((byte) 0), new mz((byte) 1)), hashMap);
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
        this.d = si4Var;
    }

    public static void b(char c, vk3 vk3Var, HashMap hashMap) {
        if (((vk3) hashMap.put(Character.valueOf(c), vk3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        s8b s8bVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vk3 vk3Var = (vk3) it.next();
            char e = vk3Var.e();
            char b = vk3Var.b();
            if (e == b) {
                vk3 vk3Var2 = (vk3) hashMap.get(Character.valueOf(e));
                if (vk3Var2 == null || vk3Var2.e() != vk3Var2.b()) {
                    b(e, vk3Var, hashMap);
                } else {
                    if (vk3Var2 instanceof s8b) {
                        s8bVar = (s8b) vk3Var2;
                    } else {
                        s8b s8bVar2 = new s8b(e);
                        s8bVar2.f(vk3Var2);
                        s8bVar = s8bVar2;
                    }
                    s8bVar.f(vk3Var);
                    hashMap.put(Character.valueOf(e), s8bVar);
                }
            } else {
                b(e, vk3Var, hashMap);
                b(b, vk3Var, hashMap);
            }
        }
    }

    public static void e(wmd wmdVar, wmd wmdVar2, int i2) {
        if (wmdVar == null || wmdVar2 == null || wmdVar == wmdVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(wmdVar.g);
        cw6 cw6Var = (cw6) wmdVar.f;
        cw6 cw6Var2 = (cw6) wmdVar2.f;
        while (cw6Var != cw6Var2) {
            sb.append(((wmd) cw6Var).g);
            cw6 cw6Var3 = (cw6) cw6Var.f;
            cw6Var.g();
            cw6Var = cw6Var3;
        }
        wmdVar.g = sb.toString();
    }

    public static void f(cw6 cw6Var, cw6 cw6Var2) {
        wmd wmdVar = null;
        wmd wmdVar2 = null;
        int i2 = 0;
        while (cw6Var != null) {
            if (cw6Var instanceof wmd) {
                wmdVar2 = (wmd) cw6Var;
                if (wmdVar == null) {
                    wmdVar = wmdVar2;
                }
                i2 = wmdVar2.g.length() + i2;
            } else {
                e(wmdVar, wmdVar2, i2);
                wmdVar = null;
                wmdVar2 = null;
                i2 = 0;
            }
            if (cw6Var == cw6Var2) {
                break;
            } else {
                cw6Var = (cw6) cw6Var.f;
            }
        }
        e(wmdVar, wmdVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [wmd] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [wmd] */
    /* JADX WARN: Type inference failed for: r2v55, types: [j94] */
    /* JADX WARN: Type inference failed for: r2v60, types: [wmd] */
    /* JADX WARN: Type inference failed for: r2v61, types: [cw6, ey5] */
    /* JADX WARN: Type inference failed for: r2v87, types: [ey5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [ey5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [fo2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [s22] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // x16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, cw6 cw6Var) {
        int i2;
        j94 j94Var;
        cw6 cw6Var2;
        ?? wmdVar;
        wmd wmdVar2;
        byte b;
        ey5 ey5Var;
        String d;
        cw6 cw6Var3;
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
        wmd wmdVar3 = null;
        this.g = null;
        this.h = null;
        cw6 cw6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (cw6Var4 instanceof wmd) {
                        wmd wmdVar4 = (wmd) cw6Var4;
                        if (wmdVar4.g.endsWith(" ")) {
                            String str4 = wmdVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                wmdVar4.g = rw2.n(end, 0, str4);
                            }
                            j94Var = end >= 2 ? new j94((byte) 1) : new j94((byte) 2);
                            cw6Var2 = j94Var;
                        }
                    }
                    i2 = 0;
                    j94Var = new j94((byte) 2);
                    cw6Var2 = j94Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            wmdVar2 = new wmd(du5.a(d2));
                            cw6Var2 = wmdVar2;
                        }
                        cw6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case q28.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    wmd wmdVar5 = new wmd("[");
                                    s11 s11Var = this.h;
                                    s11 s11Var2 = new s11(wmdVar5, i5, s11Var, this.g, false);
                                    if (s11Var != null) {
                                        s11Var.d = true;
                                    }
                                    this.h = s11Var2;
                                    cw6Var2 = wmdVar5;
                                    break;
                                case q28.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        wmdVar = new j94((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                wmd wmdVar6 = new wmd(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                cw6Var2 = wmdVar6;
                                                break;
                                            }
                                        }
                                        wmdVar = new wmd("\\");
                                    }
                                    cw6Var2 = wmdVar;
                                    break;
                                case q28.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    s11 s11Var3 = this.h;
                                    if (s11Var3 == null) {
                                        cw6Var3 = new wmd("]");
                                        break;
                                    } else {
                                        wmd wmdVar7 = (wmd) s11Var3.e;
                                        boolean z2 = s11Var3.a;
                                        if (!s11Var3.c) {
                                            this.h = (s11) s11Var3.f;
                                            cw6Var3 = new wmd("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = uyg.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = pb4.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = uyg.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = pb4.a(substring2);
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
                                                            int b2 = uyg.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !s11Var3.d ? this.e.substring(s11Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = pb4.a;
                                                            gj6 gj6Var = (gj6) ((Map) this.d.c).get(pb4.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (gj6Var != null) {
                                                                str2 = gj6Var.h;
                                                                str3 = gj6Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (s11) this.h.f;
                                                        wmdVar = new wmd("]");
                                                    } else {
                                                        wmdVar = z2 ? new ey5(str2, str3, (byte) 0) : new ey5(str2, str3, (byte) 1);
                                                        cw6 cw6Var5 = (cw6) wmdVar7.f;
                                                        while (cw6Var5 != null) {
                                                            cw6 cw6Var6 = (cw6) cw6Var5.f;
                                                            wmdVar.b(cw6Var5);
                                                            cw6Var5 = cw6Var6;
                                                        }
                                                        h((uk3) s11Var3.g);
                                                        cw6 cw6Var7 = (cw6) wmdVar.c;
                                                        cw6 cw6Var8 = (cw6) wmdVar.d;
                                                        if (cw6Var7 != cw6Var8) {
                                                            f(cw6Var7, cw6Var8);
                                                        }
                                                        wmdVar7.g();
                                                        s11 s11Var4 = (s11) this.h.f;
                                                        this.h = s11Var4;
                                                        if (!z2) {
                                                            while (s11Var4 != null) {
                                                                if (!s11Var4.a) {
                                                                    s11Var4.c = false;
                                                                }
                                                                s11Var4 = (s11) s11Var4.f;
                                                            }
                                                        }
                                                    }
                                                    cw6Var2 = wmdVar;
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
                                            cw6Var2 = wmdVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        vk3 vk3Var = (vk3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < vk3Var.c()) {
                                            this.f = i15;
                                            r9 = wmdVar3;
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
                                                int i20 = (i17 == 0 || g != vk3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != vk3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new s22(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            wmd wmdVar8 = new wmd(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            uk3 uk3Var = this.g;
                                            uk3 uk3Var2 = new uk3(wmdVar8, g, z3, z4, uk3Var);
                                            this.g = uk3Var2;
                                            uk3Var2.g = i22;
                                            uk3Var2.h = i22;
                                            if (uk3Var != null) {
                                                uk3Var.f = uk3Var2;
                                            }
                                            cw6Var2 = wmdVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        cw6Var2 = wmdVar3;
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
                                            cw6Var2 = new wmd(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        cw6Var2 = wmdVar3;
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
                                        wmdVar2 = new wmd(d3);
                                        cw6Var2 = wmdVar2;
                                    }
                                } while (!d.equals(d3));
                                fo2 fo2Var = new fo2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (x1h.b(' ', replace, 0, length2) != length2) {
                                        replace = rw2.n(1, 1, replace);
                                    }
                                }
                                fo2Var.h = replace;
                                cw6Var3 = fo2Var;
                            }
                            cw6Var2 = null;
                        }
                        cw6Var2 = cw6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String n2 = rw2.n(1, 1, d4);
                            ey5Var = new ey5("mailto:".concat(n2), null, (byte) 1);
                            ey5Var.b(new wmd(n2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String n3 = rw2.n(1, 1, d5);
                                ey5Var = new ey5(n3, null, (byte) 1);
                                ey5Var.b(new wmd(n3));
                            } else {
                                cw6Var2 = null;
                                if (cw6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? fo2Var2 = new fo2(b);
                                        fo2Var2.h = d6;
                                        wmdVar2 = fo2Var2;
                                        cw6Var2 = wmdVar2;
                                    }
                                    cw6Var2 = null;
                                }
                            }
                        }
                        cw6Var2 = ey5Var;
                        if (cw6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        wmd wmdVar9 = new wmd("![");
                        s11 s11Var5 = this.h;
                        s11 s11Var6 = new s11(wmdVar9, i28, s11Var5, this.g, true);
                        if (s11Var5 != null) {
                            s11Var5.d = true;
                        }
                        this.h = s11Var6;
                        cw6Var2 = wmdVar9;
                        i2 = 0;
                    } else {
                        wmdVar = new wmd("!");
                        cw6Var2 = wmdVar;
                        i2 = 0;
                    }
                }
                if (cw6Var2 != null) {
                    cw6Var4 = cw6Var2;
                    if (cw6Var4 != null) {
                        h(null);
                        cw6 cw6Var9 = (cw6) cw6Var.c;
                        cw6 cw6Var10 = (cw6) cw6Var.d;
                        if (cw6Var9 == cw6Var10) {
                            return;
                        }
                        f(cw6Var9, cw6Var10);
                        return;
                    }
                    cw6Var.b(cw6Var4);
                    i4 = i2;
                    wmdVar3 = null;
                } else {
                    this.f++;
                    wmdVar3 = new wmd(String.valueOf(g));
                }
            }
            cw6Var4 = wmdVar3;
            if (cw6Var4 != null) {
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

    public final void h(uk3 uk3Var) {
        boolean z;
        cw6 cw6Var;
        HashMap hashMap = new HashMap();
        uk3 uk3Var2 = this.g;
        while (uk3Var2 != null) {
            uk3 uk3Var3 = uk3Var2.e;
            if (uk3Var3 == uk3Var) {
                break;
            } else {
                uk3Var2 = uk3Var3;
            }
        }
        while (uk3Var2 != null) {
            wmd wmdVar = uk3Var2.a;
            char c = uk3Var2.b;
            vk3 vk3Var = (vk3) this.c.get(Character.valueOf(c));
            if (!uk3Var2.d || vk3Var == null) {
                uk3Var2 = uk3Var2.f;
            } else {
                char e = vk3Var.e();
                uk3 uk3Var4 = uk3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    uk3Var4 = uk3Var4.e;
                    if (uk3Var4 == null || uk3Var4 == uk3Var || uk3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (uk3Var4.c && uk3Var4.b == e) {
                        i2 = vk3Var.d(uk3Var4, uk3Var2);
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
                    wmd wmdVar2 = uk3Var4.a;
                    uk3Var4.g -= i2;
                    uk3Var2.g -= i2;
                    wmdVar2.g = rw2.n(i2, 0, wmdVar2.g);
                    wmdVar.g = rw2.n(i2, 0, wmdVar.g);
                    uk3 uk3Var5 = uk3Var2.e;
                    while (uk3Var5 != null && uk3Var5 != uk3Var4) {
                        uk3 uk3Var6 = uk3Var5.e;
                        i(uk3Var5);
                        uk3Var5 = uk3Var6;
                    }
                    if (wmdVar2 != wmdVar && (cw6Var = (cw6) wmdVar2.f) != wmdVar) {
                        f(cw6Var, (cw6) wmdVar.e);
                    }
                    vk3Var.a(wmdVar2, wmdVar, i2);
                    if (uk3Var4.g == 0) {
                        uk3Var4.a.g();
                        i(uk3Var4);
                    }
                    if (uk3Var2.g == 0) {
                        uk3 uk3Var7 = uk3Var2.f;
                        wmdVar.g();
                        i(uk3Var2);
                        uk3Var2 = uk3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), uk3Var2.e);
                        if (!uk3Var2.c) {
                            i(uk3Var2);
                        }
                    }
                    uk3Var2 = uk3Var2.f;
                }
            }
        }
        while (true) {
            uk3 uk3Var8 = this.g;
            if (uk3Var8 == null || uk3Var8 == uk3Var) {
                return;
            } else {
                i(uk3Var8);
            }
        }
    }

    public final void i(uk3 uk3Var) {
        uk3 uk3Var2 = uk3Var.e;
        if (uk3Var2 != null) {
            uk3Var2.f = uk3Var.f;
        }
        uk3 uk3Var3 = uk3Var.f;
        if (uk3Var3 == null) {
            this.g = uk3Var2;
        } else {
            uk3Var3.e = uk3Var2;
        }
    }
}
