// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wc3 {
    public static final l40 h = new l40((byte) 2);
    public static final Random i = new Random();
    public zu6 d;
    public String f;
    public final pub a = new pub();
    public final nub b = new nub();
    public final HashMap c = new HashMap();
    public qub e = qub.a;
    public long g = -1;

    public final void a(vc3 vc3Var) {
        long j = vc3Var.c;
        if (j != -1 && vc3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(tj tjVar) {
        zu6 zu6Var;
        String str = this.f;
        if (str != null) {
            vc3 vc3Var = (vc3) this.c.get(str);
            vc3Var.getClass();
            a(vc3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            vc3 vc3Var2 = (vc3) it.next();
            it.remove();
            if (vc3Var2.e && (zu6Var = this.d) != null) {
                zu6Var.p(tjVar, vc3Var2.a);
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
    public final vc3 c(int i2, z07 z07Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        vc3 vc3Var = null;
        long j4 = Long.MAX_VALUE;
        for (vc3 vc3Var2 : hashMap.values()) {
            long j5 = vc3Var2.c;
            z07 z07Var2 = vc3Var2.d;
            if (j5 == -1 && i2 == vc3Var2.b && z07Var != null) {
                long j6 = z07Var.d;
                wc3 wc3Var = vc3Var2.g;
                j = -1;
                vc3 vc3Var3 = (vc3) wc3Var.c.get(wc3Var.f);
                if (vc3Var3 != null) {
                    j3 = vc3Var3.c;
                }
                j3 = wc3Var.g + 1;
                if (j6 >= j3) {
                    vc3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (z07Var != null) {
                long j7 = z07Var.d;
                if (j7 != j) {
                    if (z07Var2 == null) {
                        if (!z07Var.c() && j7 == vc3Var2.c) {
                            j2 = vc3Var2.c;
                            if (j2 == j || j2 < j4) {
                                vc3Var = vc3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = xec.a;
                                if (vc3Var.d != null && z07Var2 != null) {
                                    vc3Var = vc3Var2;
                                }
                            }
                        }
                    } else if (j7 == z07Var2.d && z07Var.b == z07Var2.b && z07Var.c == z07Var2.c) {
                        j2 = vc3Var2.c;
                        if (j2 == j) {
                        }
                        vc3Var = vc3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == vc3Var2.b) {
                j2 = vc3Var2.c;
                if (j2 == j) {
                }
                vc3Var = vc3Var2;
                j4 = j2;
            }
        }
        if (vc3Var != null) {
            return vc3Var;
        }
        String str2 = (String) h.get();
        vc3 vc3Var4 = new vc3(this, str2, i2, z07Var);
        hashMap.put(str2, vc3Var4);
        return vc3Var4;
    }

    public final synchronized String d(qub qubVar, z07 z07Var) {
        return c(qubVar.g(z07Var.a, this.b).c, z07Var).a;
    }

    public final void e(tj tjVar) {
        z07 z07Var;
        qub qubVar = tjVar.b;
        int i2 = tjVar.c;
        z07 z07Var2 = tjVar.d;
        boolean p = qubVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                vc3 vc3Var = (vc3) hashMap.get(str);
                vc3Var.getClass();
                a(vc3Var);
                return;
            }
            return;
        }
        vc3 vc3Var2 = (vc3) hashMap.get(str);
        this.f = c(i2, z07Var2).a;
        f(tjVar);
        if (z07Var2 != null) {
            long j = z07Var2.d;
            if (z07Var2.c()) {
                if (vc3Var2 != null && vc3Var2.c == j && (z07Var = vc3Var2.d) != null && z07Var.b == z07Var2.b && z07Var.c == z07Var2.c) {
                    return;
                }
                c(i2, new z07(j, z07Var2.a));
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
    public final synchronized void f(tj tjVar) {
        long j;
        this.d.getClass();
        if (tjVar.b.p()) {
            return;
        }
        z07 z07Var = tjVar.d;
        if (z07Var != null) {
            long j2 = z07Var.d;
            if (j2 != -1) {
                vc3 vc3Var = (vc3) this.c.get(this.f);
                if (vc3Var != null) {
                    j = vc3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            vc3 vc3Var2 = (vc3) this.c.get(this.f);
            if (vc3Var2 != null && vc3Var2.c == -1 && vc3Var2.b != tjVar.c) {
                return;
            }
        }
        vc3 c = c(tjVar.c, tjVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        z07 z07Var2 = tjVar.d;
        if (z07Var2 != null && z07Var2.c()) {
            z07 z07Var3 = tjVar.d;
            vc3 c2 = c(tjVar.c, new z07(z07Var3.a, z07Var3.d, z07Var3.b));
            if (!c2.e) {
                c2.e = true;
                tjVar.b.g(tjVar.d.a, this.b);
                this.b.d(tjVar.d.b);
                String str = xec.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(tjVar, c.a);
        }
    }

    public final synchronized void g(tj tjVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            vc3 vc3Var = (vc3) it.next();
            if (vc3Var.a(tjVar)) {
                it.remove();
                boolean equals = vc3Var.a.equals(this.f);
                if (equals) {
                    a(vc3Var);
                }
                if (vc3Var.e) {
                    if (z && equals) {
                        boolean z2 = vc3Var.f;
                    }
                    this.d.p(tjVar, vc3Var.a);
                }
            }
        }
        e(tjVar);
    }
}
