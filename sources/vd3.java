// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vd3 {
    public static final l50 h = new l50((byte) 2);
    public static final Random i = new Random();
    public tv6 d;
    public String f;
    public final bvb a = new bvb();
    public final zub b = new zub();
    public final HashMap c = new HashMap();
    public cvb e = cvb.a;
    public long g = -1;

    public final void a(ud3 ud3Var) {
        long j = ud3Var.c;
        if (j != -1 && ud3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(uk ukVar) {
        tv6 tv6Var;
        String str = this.f;
        if (str != null) {
            ud3 ud3Var = (ud3) this.c.get(str);
            ud3Var.getClass();
            a(ud3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ud3 ud3Var2 = (ud3) it.next();
            it.remove();
            if (ud3Var2.e && (tv6Var = this.d) != null) {
                tv6Var.p(ukVar, ud3Var2.a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 == (-1)) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ud3 c(int i2, s17 s17Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        ud3 ud3Var = null;
        long j4 = Long.MAX_VALUE;
        for (ud3 ud3Var2 : hashMap.values()) {
            long j5 = ud3Var2.c;
            s17 s17Var2 = ud3Var2.d;
            if (j5 == -1 && i2 == ud3Var2.b && s17Var != null) {
                long j6 = s17Var.d;
                vd3 vd3Var = ud3Var2.g;
                j = -1;
                ud3 ud3Var3 = (ud3) vd3Var.c.get(vd3Var.f);
                if (ud3Var3 != null) {
                    j3 = ud3Var3.c;
                }
                j3 = vd3Var.g + 1;
                if (j6 >= j3) {
                    ud3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (s17Var != null) {
                long j7 = s17Var.d;
                if (j7 != j) {
                    if (s17Var2 == null) {
                        if (!s17Var.c() && j7 == ud3Var2.c) {
                            j2 = ud3Var2.c;
                            if (j2 == j || j2 < j4) {
                                ud3Var = ud3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = ifc.a;
                                if (ud3Var.d != null && s17Var2 != null) {
                                    ud3Var = ud3Var2;
                                }
                            }
                        }
                    } else if (j7 == s17Var2.d && s17Var.b == s17Var2.b && s17Var.c == s17Var2.c) {
                        j2 = ud3Var2.c;
                        if (j2 == j) {
                        }
                        ud3Var = ud3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ud3Var2.b) {
                j2 = ud3Var2.c;
                if (j2 == j) {
                }
                ud3Var = ud3Var2;
                j4 = j2;
            }
        }
        if (ud3Var != null) {
            return ud3Var;
        }
        String str2 = (String) h.get();
        ud3 ud3Var4 = new ud3(this, str2, i2, s17Var);
        hashMap.put(str2, ud3Var4);
        return ud3Var4;
    }

    public final synchronized String d(cvb cvbVar, s17 s17Var) {
        return c(cvbVar.g(s17Var.a, this.b).c, s17Var).a;
    }

    public final void e(uk ukVar) {
        s17 s17Var;
        cvb cvbVar = ukVar.b;
        int i2 = ukVar.c;
        s17 s17Var2 = ukVar.d;
        boolean p = cvbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ud3 ud3Var = (ud3) hashMap.get(str);
                ud3Var.getClass();
                a(ud3Var);
                return;
            }
            return;
        }
        ud3 ud3Var2 = (ud3) hashMap.get(str);
        this.f = c(i2, s17Var2).a;
        f(ukVar);
        if (s17Var2 != null) {
            long j = s17Var2.d;
            if (s17Var2.c()) {
                if (ud3Var2 != null && ud3Var2.c == j && (s17Var = ud3Var2.d) != null && s17Var.b == s17Var2.b && s17Var.c == s17Var2.c) {
                    return;
                }
                c(i2, new s17(j, s17Var2.a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r4 == (-1)) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f(uk ukVar) {
        long j;
        this.d.getClass();
        if (ukVar.b.p()) {
            return;
        }
        s17 s17Var = ukVar.d;
        if (s17Var != null) {
            long j2 = s17Var.d;
            if (j2 != -1) {
                ud3 ud3Var = (ud3) this.c.get(this.f);
                if (ud3Var != null) {
                    j = ud3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            ud3 ud3Var2 = (ud3) this.c.get(this.f);
            if (ud3Var2 != null && ud3Var2.c == -1 && ud3Var2.b != ukVar.c) {
                return;
            }
        }
        ud3 c = c(ukVar.c, ukVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        s17 s17Var2 = ukVar.d;
        if (s17Var2 != null && s17Var2.c()) {
            s17 s17Var3 = ukVar.d;
            ud3 c2 = c(ukVar.c, new s17(s17Var3.a, s17Var3.d, s17Var3.b));
            if (!c2.e) {
                c2.e = true;
                ukVar.b.g(ukVar.d.a, this.b);
                this.b.d(ukVar.d.b);
                String str = ifc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(ukVar, c.a);
        }
    }

    public final synchronized void g(uk ukVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ud3 ud3Var = (ud3) it.next();
            if (ud3Var.a(ukVar)) {
                it.remove();
                boolean equals = ud3Var.a.equals(this.f);
                if (equals) {
                    a(ud3Var);
                }
                if (ud3Var.e) {
                    if (z && equals) {
                        boolean z2 = ud3Var.f;
                    }
                    this.d.p(ukVar, ud3Var.a);
                }
            }
        }
        e(ukVar);
    }
}
