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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vs5 implements ts5 {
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
    public final ap4 d;
    public String e;
    public int f;
    public uf3 g;
    public mz0 h;

    public vs5(ap4 ap4Var) {
        ArrayList arrayList = (ArrayList) ap4Var.b;
        HashMap hashMap = new HashMap();
        c(Arrays.asList(new kx((byte) 0), new kx((byte) 1)), hashMap);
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
        this.d = ap4Var;
    }

    public static void b(char c, vf3 vf3Var, HashMap hashMap) {
        if (((vf3) hashMap.put(Character.valueOf(c), vf3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void c(List list, HashMap hashMap) {
        lva lvaVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vf3 vf3Var = (vf3) it.next();
            char e = vf3Var.e();
            char b = vf3Var.b();
            if (e == b) {
                vf3 vf3Var2 = (vf3) hashMap.get(Character.valueOf(e));
                if (vf3Var2 == null || vf3Var2.e() != vf3Var2.b()) {
                    b(e, vf3Var, hashMap);
                } else {
                    if (vf3Var2 instanceof lva) {
                        lvaVar = (lva) vf3Var2;
                    } else {
                        lva lvaVar2 = new lva(e);
                        lvaVar2.f(vf3Var2);
                        lvaVar = lvaVar2;
                    }
                    lvaVar.f(vf3Var);
                    hashMap.put(Character.valueOf(e), lvaVar);
                }
            } else {
                b(e, vf3Var, hashMap);
                b(b, vf3Var, hashMap);
            }
        }
    }

    public static void e(tpb tpbVar, tpb tpbVar2, int i2) {
        if (tpbVar == null || tpbVar2 == null || tpbVar == tpbVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(tpbVar.g);
        fm6 fm6Var = (fm6) tpbVar.f;
        fm6 fm6Var2 = (fm6) tpbVar2.f;
        while (fm6Var != fm6Var2) {
            sb.append(((tpb) fm6Var).g);
            fm6 fm6Var3 = (fm6) fm6Var.f;
            fm6Var.g();
            fm6Var = fm6Var3;
        }
        tpbVar.g = sb.toString();
    }

    public static void f(fm6 fm6Var, fm6 fm6Var2) {
        tpb tpbVar = null;
        tpb tpbVar2 = null;
        int i2 = 0;
        while (fm6Var != null) {
            if (fm6Var instanceof tpb) {
                tpbVar2 = (tpb) fm6Var;
                if (tpbVar == null) {
                    tpbVar = tpbVar2;
                }
                i2 = tpbVar2.g.length() + i2;
            } else {
                e(tpbVar, tpbVar2, i2);
                tpbVar = null;
                tpbVar2 = null;
                i2 = 0;
            }
            if (fm6Var == fm6Var2) {
                break;
            } else {
                fm6Var = (fm6) fm6Var.f;
            }
        }
        e(tpbVar, tpbVar2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0505 A[LOOP:0: B:2:0x0013->B:7:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x050c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v19, types: [tpb] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v46, types: [tpb] */
    /* JADX WARN: Type inference failed for: r2v55, types: [y34] */
    /* JADX WARN: Type inference failed for: r2v60, types: [tpb] */
    /* JADX WARN: Type inference failed for: r2v61, types: [ep5, fm6] */
    /* JADX WARN: Type inference failed for: r2v87, types: [ep5] */
    /* JADX WARN: Type inference failed for: r2v88, types: [ep5] */
    /* JADX WARN: Type inference failed for: r3v18, types: [al2] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r9v29, types: [i02] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // ts5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, fm6 fm6Var) {
        int i2;
        y34 y34Var;
        fm6 fm6Var2;
        ?? tpbVar;
        tpb tpbVar2;
        byte b;
        ep5 ep5Var;
        String d;
        fm6 fm6Var3;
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
        tpb tpbVar3 = null;
        this.g = null;
        this.h = null;
        fm6 fm6Var4 = null;
        while (true) {
            char g = g();
            if (g == 0) {
                i2 = i4;
            } else {
                if (g == '\n') {
                    this.f++;
                    if (fm6Var4 instanceof tpb) {
                        tpb tpbVar4 = (tpb) fm6Var4;
                        if (tpbVar4.g.endsWith(" ")) {
                            String str4 = tpbVar4.g;
                            Matcher matcher = t.matcher(str4);
                            int end = matcher.find() ? matcher.end() - matcher.start() : 0;
                            i2 = 0;
                            if (end > 0) {
                                tpbVar4.g = et2.m(end, 0, str4);
                            }
                            y34Var = end >= 2 ? new y34((byte) 1) : new y34((byte) 2);
                            fm6Var2 = y34Var;
                        }
                    }
                    i2 = 0;
                    y34Var = new y34((byte) 2);
                    fm6Var2 = y34Var;
                } else if (g != '!') {
                    if (g == '&') {
                        String d2 = d(l);
                        if (d2 != null) {
                            tpbVar2 = new tpb(el5.a(d2));
                            fm6Var2 = tpbVar2;
                        }
                        fm6Var2 = null;
                    } else if (g != '<') {
                        if (g != '`') {
                            switch (g) {
                                case nr7.b1 /* 91 */:
                                    int i5 = this.f;
                                    this.f = i5 + 1;
                                    tpb tpbVar5 = new tpb("[");
                                    mz0 mz0Var = this.h;
                                    mz0 mz0Var2 = new mz0(tpbVar5, i5, mz0Var, this.g, false);
                                    if (mz0Var != null) {
                                        mz0Var.d = true;
                                    }
                                    this.h = mz0Var2;
                                    fm6Var2 = tpbVar5;
                                    break;
                                case nr7.c1 /* 92 */:
                                    this.f++;
                                    if (g() == '\n') {
                                        tpbVar = new y34((byte) 1);
                                        this.f++;
                                    } else {
                                        if (this.f < this.e.length()) {
                                            String str5 = this.e;
                                            int i6 = this.f;
                                            if (k.matcher(str5.substring(i6, i6 + 1)).matches()) {
                                                String str6 = this.e;
                                                int i7 = this.f;
                                                tpb tpbVar6 = new tpb(str6.substring(i7, i7 + 1));
                                                this.f++;
                                                fm6Var2 = tpbVar6;
                                                break;
                                            }
                                        }
                                        tpbVar = new tpb("\\");
                                    }
                                    fm6Var2 = tpbVar;
                                    break;
                                case nr7.d1 /* 93 */:
                                    int i8 = this.f + 1;
                                    this.f = i8;
                                    mz0 mz0Var3 = this.h;
                                    if (mz0Var3 == null) {
                                        fm6Var3 = new tpb("]");
                                        break;
                                    } else {
                                        tpb tpbVar7 = (tpb) mz0Var3.e;
                                        boolean z2 = mz0Var3.a;
                                        if (!mz0Var3.c) {
                                            this.h = (mz0) mz0Var3.f;
                                            fm6Var3 = new tpb("]");
                                            break;
                                        } else {
                                            if (g() == '(') {
                                                this.f++;
                                                Pattern pattern = q;
                                                d(pattern);
                                                i3 = 1;
                                                int a = iye.a(this.f, this.e);
                                                if (a == -1) {
                                                    str2 = null;
                                                } else {
                                                    char g2 = g();
                                                    String str7 = this.e;
                                                    int i9 = this.f;
                                                    String substring = g2 == '<' ? str7.substring(i9 + 1, a - 1) : str7.substring(i9, a);
                                                    this.f = a;
                                                    str2 = c64.a(substring);
                                                }
                                                if (str2 != null) {
                                                    d(pattern);
                                                    String str8 = this.e;
                                                    int i10 = this.f;
                                                    if (s.matcher(str8.substring(i10 - 1, i10)).matches()) {
                                                        int c = iye.c(this.f, this.e);
                                                        if (c == -1) {
                                                            str3 = null;
                                                        } else {
                                                            String substring2 = this.e.substring(this.f + 1, c - 1);
                                                            this.f = c;
                                                            str3 = c64.a(substring2);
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
                                                            int b2 = iye.b(i12, this.e);
                                                            int i13 = b2 - i12;
                                                            if (b2 != -1 && i13 <= 999 && b2 < this.e.length() && this.e.charAt(b2) == ']') {
                                                                this.f = b2 + 1;
                                                            }
                                                        }
                                                        int i14 = this.f - i11;
                                                        String substring3 = i14 > 2 ? this.e.substring(i11, i14 + i11) : !mz0Var3.d ? this.e.substring(mz0Var3.b, i8) : null;
                                                        if (substring3 != null) {
                                                            Pattern pattern2 = c64.a;
                                                            m96 m96Var = (m96) ((Map) this.d.c).get(c64.c.matcher(substring3.substring(i3, substring3.length() - 1).trim().toLowerCase(Locale.ROOT)).replaceAll(" "));
                                                            if (m96Var != null) {
                                                                str2 = m96Var.h;
                                                                str3 = m96Var.i;
                                                                z = true;
                                                            }
                                                        }
                                                    }
                                                    if (z) {
                                                        this.f = i8;
                                                        this.h = (mz0) this.h.f;
                                                        tpbVar = new tpb("]");
                                                    } else {
                                                        tpbVar = z2 ? new ep5(str2, str3, (byte) 0) : new ep5(str2, str3, (byte) 1);
                                                        fm6 fm6Var5 = (fm6) tpbVar7.f;
                                                        while (fm6Var5 != null) {
                                                            fm6 fm6Var6 = (fm6) fm6Var5.f;
                                                            tpbVar.b(fm6Var5);
                                                            fm6Var5 = fm6Var6;
                                                        }
                                                        h((uf3) mz0Var3.g);
                                                        fm6 fm6Var7 = (fm6) tpbVar.c;
                                                        fm6 fm6Var8 = (fm6) tpbVar.d;
                                                        if (fm6Var7 != fm6Var8) {
                                                            f(fm6Var7, fm6Var8);
                                                        }
                                                        tpbVar7.g();
                                                        mz0 mz0Var4 = (mz0) this.h.f;
                                                        this.h = mz0Var4;
                                                        if (!z2) {
                                                            while (mz0Var4 != null) {
                                                                if (!mz0Var4.a) {
                                                                    mz0Var4.c = false;
                                                                }
                                                                mz0Var4 = (mz0) mz0Var4.f;
                                                            }
                                                        }
                                                    }
                                                    fm6Var2 = tpbVar;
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
                                            fm6Var2 = tpbVar;
                                        }
                                    }
                                    break;
                                default:
                                    if (this.b.get(g)) {
                                        vf3 vf3Var = (vf3) this.c.get(Character.valueOf(g));
                                        int i15 = this.f;
                                        int i16 = i4;
                                        while (g() == g) {
                                            i16++;
                                            this.f++;
                                        }
                                        if (i16 < vf3Var.c()) {
                                            this.f = i15;
                                            r9 = tpbVar3;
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
                                                int i20 = (i17 == 0 || g != vf3Var.e()) ? i4 : 1;
                                                int i21 = (i18 == 0 || g != vf3Var.b()) ? i4 : 1;
                                                r4 = i20;
                                                r8 = i21;
                                            }
                                            this.f = i15;
                                            r9 = new i02(i16, r4, r8);
                                        }
                                        if (r9 != 0) {
                                            int i22 = r9.a;
                                            int i23 = i15 + i22;
                                            this.f = i23;
                                            tpb tpbVar8 = new tpb(this.e.substring(i15, i23));
                                            boolean z3 = r9.c;
                                            boolean z4 = r9.b;
                                            uf3 uf3Var = this.g;
                                            uf3 uf3Var2 = new uf3(tpbVar8, g, z3, z4, uf3Var);
                                            this.g = uf3Var2;
                                            uf3Var2.g = i22;
                                            uf3Var2.h = i22;
                                            if (uf3Var != null) {
                                                uf3Var.f = uf3Var2;
                                            }
                                            fm6Var2 = tpbVar8;
                                            i2 = i4;
                                            break;
                                        }
                                        fm6Var2 = tpbVar3;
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
                                            fm6Var2 = new tpb(this.e.substring(i24, i26));
                                            i2 = i4;
                                        }
                                        fm6Var2 = tpbVar3;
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
                                        tpbVar2 = new tpb(d3);
                                        fm6Var2 = tpbVar2;
                                    }
                                } while (!d.equals(d3));
                                al2 al2Var = new al2((byte) 0);
                                String replace = this.e.substring(i27, this.f - d3.length()).replace('\n', ' ');
                                if (replace.length() >= 3 && replace.charAt(0) == ' ' && replace.charAt(replace.length() - 1) == ' ') {
                                    int length2 = replace.length();
                                    if (b1f.b(' ', replace, 0, length2) != length2) {
                                        replace = et2.m(1, 1, replace);
                                    }
                                }
                                al2Var.h = replace;
                                fm6Var3 = al2Var;
                            }
                            fm6Var2 = null;
                        }
                        fm6Var2 = fm6Var3;
                    } else {
                        String d4 = d(o);
                        if (d4 != null) {
                            b = 1;
                            String m2 = et2.m(1, 1, d4);
                            ep5Var = new ep5("mailto:".concat(m2), null, (byte) 1);
                            ep5Var.b(new tpb(m2));
                        } else {
                            b = 1;
                            String d5 = d(p);
                            if (d5 != null) {
                                String m3 = et2.m(1, 1, d5);
                                ep5Var = new ep5(m3, null, (byte) 1);
                                ep5Var.b(new tpb(m3));
                            } else {
                                fm6Var2 = null;
                                if (fm6Var2 == null) {
                                    String d6 = d(j);
                                    if (d6 != null) {
                                        ?? al2Var2 = new al2(b);
                                        al2Var2.h = d6;
                                        tpbVar2 = al2Var2;
                                        fm6Var2 = tpbVar2;
                                    }
                                    fm6Var2 = null;
                                }
                            }
                        }
                        fm6Var2 = ep5Var;
                        if (fm6Var2 == null) {
                        }
                    }
                    i2 = 0;
                } else {
                    int i28 = this.f + 1;
                    this.f = i28;
                    if (g() == '[') {
                        this.f++;
                        tpb tpbVar9 = new tpb("![");
                        mz0 mz0Var5 = this.h;
                        mz0 mz0Var6 = new mz0(tpbVar9, i28, mz0Var5, this.g, true);
                        if (mz0Var5 != null) {
                            mz0Var5.d = true;
                        }
                        this.h = mz0Var6;
                        fm6Var2 = tpbVar9;
                        i2 = 0;
                    } else {
                        tpbVar = new tpb("!");
                        fm6Var2 = tpbVar;
                        i2 = 0;
                    }
                }
                if (fm6Var2 != null) {
                    fm6Var4 = fm6Var2;
                    if (fm6Var4 != null) {
                        h(null);
                        fm6 fm6Var9 = (fm6) fm6Var.c;
                        fm6 fm6Var10 = (fm6) fm6Var.d;
                        if (fm6Var9 == fm6Var10) {
                            return;
                        }
                        f(fm6Var9, fm6Var10);
                        return;
                    }
                    fm6Var.b(fm6Var4);
                    i4 = i2;
                    tpbVar3 = null;
                } else {
                    this.f++;
                    tpbVar3 = new tpb(String.valueOf(g));
                }
            }
            fm6Var4 = tpbVar3;
            if (fm6Var4 != null) {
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

    public final void h(uf3 uf3Var) {
        boolean z;
        fm6 fm6Var;
        HashMap hashMap = new HashMap();
        uf3 uf3Var2 = this.g;
        while (uf3Var2 != null) {
            uf3 uf3Var3 = uf3Var2.e;
            if (uf3Var3 == uf3Var) {
                break;
            } else {
                uf3Var2 = uf3Var3;
            }
        }
        while (uf3Var2 != null) {
            tpb tpbVar = uf3Var2.a;
            char c = uf3Var2.b;
            vf3 vf3Var = (vf3) this.c.get(Character.valueOf(c));
            if (!uf3Var2.d || vf3Var == null) {
                uf3Var2 = uf3Var2.f;
            } else {
                char e = vf3Var.e();
                uf3 uf3Var4 = uf3Var2;
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    uf3Var4 = uf3Var4.e;
                    if (uf3Var4 == null || uf3Var4 == uf3Var || uf3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (uf3Var4.c && uf3Var4.b == e) {
                        i2 = vf3Var.d(uf3Var4, uf3Var2);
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
                    tpb tpbVar2 = uf3Var4.a;
                    uf3Var4.g -= i2;
                    uf3Var2.g -= i2;
                    tpbVar2.g = et2.m(i2, 0, tpbVar2.g);
                    tpbVar.g = et2.m(i2, 0, tpbVar.g);
                    uf3 uf3Var5 = uf3Var2.e;
                    while (uf3Var5 != null && uf3Var5 != uf3Var4) {
                        uf3 uf3Var6 = uf3Var5.e;
                        i(uf3Var5);
                        uf3Var5 = uf3Var6;
                    }
                    if (tpbVar2 != tpbVar && (fm6Var = (fm6) tpbVar2.f) != tpbVar) {
                        f(fm6Var, (fm6) tpbVar.e);
                    }
                    vf3Var.a(tpbVar2, tpbVar, i2);
                    if (uf3Var4.g == 0) {
                        uf3Var4.a.g();
                        i(uf3Var4);
                    }
                    if (uf3Var2.g == 0) {
                        uf3 uf3Var7 = uf3Var2.f;
                        tpbVar.g();
                        i(uf3Var2);
                        uf3Var2 = uf3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), uf3Var2.e);
                        if (!uf3Var2.c) {
                            i(uf3Var2);
                        }
                    }
                    uf3Var2 = uf3Var2.f;
                }
            }
        }
        while (true) {
            uf3 uf3Var8 = this.g;
            if (uf3Var8 == null || uf3Var8 == uf3Var) {
                return;
            } else {
                i(uf3Var8);
            }
        }
    }

    public final void i(uf3 uf3Var) {
        uf3 uf3Var2 = uf3Var.e;
        if (uf3Var2 != null) {
            uf3Var2.f = uf3Var.f;
        }
        uf3 uf3Var3 = uf3Var.f;
        if (uf3Var3 == null) {
            this.g = uf3Var2;
        } else {
            uf3Var3.e = uf3Var2;
        }
    }
}
