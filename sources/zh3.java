// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zh3 {
    public static final d70 h = new d70(2);
    public static final Random i = new Random();
    public m67 d;
    public String f;
    public final mud a = new mud();
    public final kud b = new kud();
    public final HashMap c = new HashMap();
    public nud e = nud.a;
    public long g = -1;

    public final void a(yh3 yh3Var) {
        long j = yh3Var.c;
        if (j != -1 && yh3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(nl nlVar) {
        m67 m67Var;
        String str = this.f;
        if (str != null) {
            yh3 yh3Var = (yh3) this.c.get(str);
            yh3Var.getClass();
            a(yh3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            yh3 yh3Var2 = (yh3) it.next();
            it.remove();
            if (yh3Var2.e && (m67Var = this.d) != null) {
                m67Var.q(nlVar, yh3Var2.a);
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
    public final yh3 c(int i2, jc7 jc7Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        yh3 yh3Var = null;
        long j4 = Long.MAX_VALUE;
        for (yh3 yh3Var2 : hashMap.values()) {
            long j5 = yh3Var2.c;
            jc7 jc7Var2 = yh3Var2.d;
            if (j5 == -1 && i2 == yh3Var2.b && jc7Var != null) {
                long j6 = jc7Var.d;
                zh3 zh3Var = yh3Var2.g;
                j = -1;
                yh3 yh3Var3 = (yh3) zh3Var.c.get(zh3Var.f);
                if (yh3Var3 != null) {
                    j3 = yh3Var3.c;
                }
                j3 = zh3Var.g + 1;
                if (j6 >= j3) {
                    yh3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (jc7Var != null) {
                long j7 = jc7Var.d;
                if (j7 != j) {
                    if (jc7Var2 == null) {
                        if (!jc7Var.c() && j7 == yh3Var2.c) {
                            j2 = yh3Var2.c;
                            if (j2 == j || j2 < j4) {
                                yh3Var = yh3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = ufe.a;
                                if (yh3Var.d != null && jc7Var2 != null) {
                                    yh3Var = yh3Var2;
                                }
                            }
                        }
                    } else if (j7 == jc7Var2.d && jc7Var.b == jc7Var2.b && jc7Var.c == jc7Var2.c) {
                        j2 = yh3Var2.c;
                        if (j2 == j) {
                        }
                        yh3Var = yh3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == yh3Var2.b) {
                j2 = yh3Var2.c;
                if (j2 == j) {
                }
                yh3Var = yh3Var2;
                j4 = j2;
            }
        }
        if (yh3Var != null) {
            return yh3Var;
        }
        String str2 = (String) h.get();
        yh3 yh3Var4 = new yh3(this, str2, i2, jc7Var);
        hashMap.put(str2, yh3Var4);
        return yh3Var4;
    }

    public final synchronized String d(nud nudVar, jc7 jc7Var) {
        return c(nudVar.g(jc7Var.a, this.b).c, jc7Var).a;
    }

    public final void e(nl nlVar) {
        jc7 jc7Var;
        nud nudVar = nlVar.b;
        int i2 = nlVar.c;
        jc7 jc7Var2 = nlVar.d;
        boolean p = nudVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                yh3 yh3Var = (yh3) hashMap.get(str);
                yh3Var.getClass();
                a(yh3Var);
                return;
            }
            return;
        }
        yh3 yh3Var2 = (yh3) hashMap.get(str);
        this.f = c(i2, jc7Var2).a;
        f(nlVar);
        if (jc7Var2 != null) {
            long j = jc7Var2.d;
            if (jc7Var2.c()) {
                if (yh3Var2 != null && yh3Var2.c == j && (jc7Var = yh3Var2.d) != null && jc7Var.b == jc7Var2.b && jc7Var.c == jc7Var2.c) {
                    return;
                }
                c(i2, new jc7(j, jc7Var2.a));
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
    public final synchronized void f(nl nlVar) {
        long j;
        this.d.getClass();
        if (nlVar.b.p()) {
            return;
        }
        jc7 jc7Var = nlVar.d;
        if (jc7Var != null) {
            long j2 = jc7Var.d;
            if (j2 != -1) {
                yh3 yh3Var = (yh3) this.c.get(this.f);
                if (yh3Var != null) {
                    j = yh3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            yh3 yh3Var2 = (yh3) this.c.get(this.f);
            if (yh3Var2 != null && yh3Var2.c == -1 && yh3Var2.b != nlVar.c) {
                return;
            }
        }
        yh3 c = c(nlVar.c, nlVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        jc7 jc7Var2 = nlVar.d;
        if (jc7Var2 != null && jc7Var2.c()) {
            jc7 jc7Var3 = nlVar.d;
            yh3 c2 = c(nlVar.c, new jc7(jc7Var3.a, jc7Var3.d, jc7Var3.b));
            if (!c2.e) {
                c2.e = true;
                nlVar.b.g(nlVar.d.a, this.b);
                this.b.d(nlVar.d.b);
                String str = ufe.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.p(nlVar, c.a);
        }
    }

    public final synchronized void g(nl nlVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            yh3 yh3Var = (yh3) it.next();
            if (yh3Var.a(nlVar)) {
                it.remove();
                boolean equals = yh3Var.a.equals(this.f);
                if (equals) {
                    a(yh3Var);
                }
                if (yh3Var.e) {
                    if (z && equals) {
                        boolean z2 = yh3Var.f;
                    }
                    this.d.q(nlVar, yh3Var.a);
                }
            }
        }
        e(nlVar);
    }
}
