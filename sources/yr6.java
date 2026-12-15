// default package

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yr6 implements cw5 {
    public static final Pattern j = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern k = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern l = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern m = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern n = Pattern.compile("\\s+");
    public final xt4 a;
    public final BitSet b;
    public final HashMap c;
    public final HashMap d;
    public rp6 e;
    public String f;
    public int g;
    public jh3 h;
    public j01 i;

    public yr6(xt4 xt4Var, ArrayList arrayList, ArrayList arrayList2) {
        f0b f0bVar;
        this.a = xt4Var;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fw5 fw5Var = (fw5) obj;
            char c = fw5Var.c();
            List list = (List) hashMap.get(Character.valueOf(c));
            if (list == null) {
                list = new ArrayList(1);
                hashMap.put(Character.valueOf(c), list);
            }
            list.add(fw5Var);
        }
        this.c = hashMap;
        HashMap hashMap2 = new HashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            kh3 kh3Var = (kh3) obj2;
            char e = kh3Var.e();
            char b = kh3Var.b();
            if (e == b) {
                kh3 kh3Var2 = (kh3) hashMap2.get(Character.valueOf(e));
                if (kh3Var2 == null || kh3Var2.e() != kh3Var2.b()) {
                    b(e, kh3Var, hashMap2);
                } else {
                    if (kh3Var2 instanceof f0b) {
                        f0bVar = (f0b) kh3Var2;
                    } else {
                        f0b f0bVar2 = new f0b(e);
                        f0bVar2.f(kh3Var2);
                        f0bVar = f0bVar2;
                    }
                    f0bVar.f(kh3Var);
                    hashMap2.put(Character.valueOf(e), f0bVar);
                }
            } else {
                b(e, kh3Var, hashMap2);
                b(b, kh3Var, hashMap2);
            }
        }
        this.d = hashMap2;
        Set keySet = this.c.keySet();
        Set keySet2 = hashMap2.keySet();
        BitSet bitSet = new BitSet();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        Iterator it2 = keySet2.iterator();
        while (it2.hasNext()) {
            bitSet.set(((Character) it2.next()).charValue());
        }
        this.b = bitSet;
    }

    public static void b(char c, kh3 kh3Var, HashMap hashMap) {
        if (((kh3) hashMap.put(Character.valueOf(c), kh3Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    @Override // cw5
    public final void a(String str, rp6 rp6Var) {
        rp6 uubVar;
        boolean z;
        boolean z2;
        b12 b12Var;
        this.f = str.trim();
        this.g = 0;
        this.h = null;
        this.i = null;
        this.e = rp6Var;
        while (true) {
            char d = d();
            if (d == 0) {
                uubVar = null;
            } else {
                List list = (List) this.c.get(Character.valueOf(d));
                if (list != null) {
                    int i = this.g;
                    Iterator it = list.iterator();
                    uubVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        fw5 fw5Var = (fw5) it.next();
                        fw5Var.a = this;
                        fw5Var.b = this.e;
                        fw5Var.c = this.f;
                        fw5Var.d = this.g;
                        rp6 b = fw5Var.b();
                        this.g = fw5Var.d;
                        if (b != null) {
                            uubVar = b;
                            break;
                        } else {
                            this.g = i;
                            uubVar = b;
                        }
                    }
                } else {
                    kh3 kh3Var = (kh3) this.d.get(Character.valueOf(d));
                    int i2 = this.g;
                    if (kh3Var != null) {
                        int i3 = 0;
                        while (d() == d) {
                            i3++;
                            this.g++;
                        }
                        if (i3 < kh3Var.c()) {
                            this.g = i2;
                            b12Var = null;
                        } else {
                            String substring = i2 == 0 ? "\n" : this.f.substring(i2 - 1, i2);
                            char d2 = d();
                            String valueOf = d2 != 0 ? String.valueOf(d2) : "\n";
                            Pattern pattern = j;
                            boolean matches = pattern.matcher(substring).matches();
                            Pattern pattern2 = l;
                            boolean matches2 = pattern2.matcher(substring).matches();
                            boolean matches3 = pattern.matcher(valueOf).matches();
                            boolean matches4 = pattern2.matcher(valueOf).matches();
                            boolean z3 = !matches4 && (!matches3 || matches2 || matches);
                            boolean z4 = !matches2 && (!matches || matches4 || matches3);
                            if (d == '_') {
                                z2 = z3 && (!z4 || matches);
                                z = z4 && (!z3 || matches3);
                            } else {
                                boolean z5 = z3 && d == kh3Var.e();
                                z = z4 && d == kh3Var.b();
                                z2 = z5;
                            }
                            this.g = i2;
                            b12Var = new b12(i3, z2, z);
                        }
                        if (b12Var != null) {
                            int i4 = b12Var.a;
                            int i5 = i2 + i4;
                            this.g = i5;
                            uub uubVar2 = new uub(this.f.substring(i2, i5));
                            boolean z6 = b12Var.c;
                            boolean z7 = b12Var.b;
                            jh3 jh3Var = this.h;
                            jh3 jh3Var2 = new jh3(uubVar2, d, z6, z7, jh3Var);
                            this.h = jh3Var2;
                            jh3Var2.g = i4;
                            jh3Var2.h = i4;
                            if (jh3Var != null) {
                                jh3Var.f = jh3Var2;
                            }
                            uubVar = uubVar2;
                        }
                        uubVar = null;
                    } else {
                        int length = this.f.length();
                        while (true) {
                            int i6 = this.g;
                            if (i6 == length) {
                                break;
                            }
                            if (this.b.get(this.f.charAt(i6))) {
                                break;
                            } else {
                                this.g++;
                            }
                        }
                        int i7 = this.g;
                        if (i2 != i7) {
                            uubVar = new uub(this.f.substring(i2, i7));
                        }
                        uubVar = null;
                    }
                }
                if (uubVar == null) {
                    this.g++;
                    uubVar = new uub(String.valueOf(d));
                }
            }
            if (uubVar == null) {
                break;
            } else {
                rp6Var.b(uubVar);
            }
        }
        e(null);
        rp6 rp6Var2 = (rp6) rp6Var.c;
        rp6 rp6Var3 = (rp6) rp6Var.d;
        if (rp6Var2 == rp6Var3) {
            return;
        }
        y0f.b(rp6Var2, rp6Var3);
    }

    public final String c(Pattern pattern) {
        if (this.g >= this.f.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f);
        matcher.region(this.g, this.f.length());
        if (!matcher.find()) {
            return null;
        }
        this.g = matcher.end();
        return matcher.group();
    }

    public final char d() {
        if (this.g < this.f.length()) {
            return this.f.charAt(this.g);
        }
        return (char) 0;
    }

    public final void e(jh3 jh3Var) {
        boolean z;
        rp6 rp6Var;
        HashMap hashMap = new HashMap();
        jh3 jh3Var2 = this.h;
        while (jh3Var2 != null) {
            jh3 jh3Var3 = jh3Var2.e;
            if (jh3Var3 == jh3Var) {
                break;
            } else {
                jh3Var2 = jh3Var3;
            }
        }
        while (jh3Var2 != null) {
            uub uubVar = jh3Var2.a;
            char c = jh3Var2.b;
            kh3 kh3Var = (kh3) this.d.get(Character.valueOf(c));
            if (!jh3Var2.d || kh3Var == null) {
                jh3Var2 = jh3Var2.f;
            } else {
                char e = kh3Var.e();
                jh3 jh3Var4 = jh3Var2;
                int i = 0;
                boolean z2 = false;
                while (true) {
                    jh3Var4 = jh3Var4.e;
                    if (jh3Var4 == null || jh3Var4 == jh3Var || jh3Var4 == hashMap.get(Character.valueOf(c))) {
                        break;
                    }
                    if (jh3Var4.c && jh3Var4.b == e) {
                        i = kh3Var.d(jh3Var4, jh3Var2);
                        z2 = true;
                        if (i > 0) {
                            z = true;
                            break;
                        }
                    }
                }
                z = z2;
                z2 = false;
                if (z2) {
                    uub uubVar2 = jh3Var4.a;
                    jh3Var4.g -= i;
                    jh3Var2.g -= i;
                    uubVar2.g = zu2.l(i, 0, uubVar2.g);
                    uubVar.g = zu2.l(i, 0, uubVar.g);
                    jh3 jh3Var5 = jh3Var2.e;
                    while (jh3Var5 != null && jh3Var5 != jh3Var4) {
                        jh3 jh3Var6 = jh3Var5.e;
                        f(jh3Var5);
                        jh3Var5 = jh3Var6;
                    }
                    if (uubVar2 != uubVar && (rp6Var = (rp6) uubVar2.f) != uubVar) {
                        y0f.b(rp6Var, (rp6) uubVar.e);
                    }
                    kh3Var.a(uubVar2, uubVar, i);
                    if (jh3Var4.g == 0) {
                        jh3Var4.a.g();
                        f(jh3Var4);
                    }
                    if (jh3Var2.g == 0) {
                        jh3 jh3Var7 = jh3Var2.f;
                        uubVar.g();
                        f(jh3Var2);
                        jh3Var2 = jh3Var7;
                    }
                } else {
                    if (!z) {
                        hashMap.put(Character.valueOf(c), jh3Var2.e);
                        if (!jh3Var2.c) {
                            f(jh3Var2);
                        }
                    }
                    jh3Var2 = jh3Var2.f;
                }
            }
        }
        while (true) {
            jh3 jh3Var8 = this.h;
            if (jh3Var8 == null || jh3Var8 == jh3Var) {
                return;
            } else {
                f(jh3Var8);
            }
        }
    }

    public final void f(jh3 jh3Var) {
        jh3 jh3Var2 = jh3Var.e;
        if (jh3Var2 != null) {
            jh3Var2.f = jh3Var.f;
        }
        jh3 jh3Var3 = jh3Var.f;
        if (jh3Var3 == null) {
            this.h = jh3Var2;
        } else {
            jh3Var3.e = jh3Var2;
        }
    }
}
