// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ve3 {
    public static final t50 h = new t50((byte) 2);
    public static final Random i = new Random();
    public cz6 d;
    public String f;
    public final i0c a = new i0c();
    public final g0c b = new g0c();
    public final HashMap c = new HashMap();
    public j0c e = j0c.a;
    public long g = -1;

    public final void a(ue3 ue3Var) {
        long j = ue3Var.c;
        if (j != -1 && ue3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(nk nkVar) {
        cz6 cz6Var;
        String str = this.f;
        if (str != null) {
            ue3 ue3Var = (ue3) this.c.get(str);
            ue3Var.getClass();
            a(ue3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ue3 ue3Var2 = (ue3) it.next();
            it.remove();
            if (ue3Var2.e && (cz6Var = this.d) != null) {
                cz6Var.p(nkVar, ue3Var2.a);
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
    public final ue3 c(int i2, b57 b57Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        ue3 ue3Var = null;
        long j4 = Long.MAX_VALUE;
        for (ue3 ue3Var2 : hashMap.values()) {
            long j5 = ue3Var2.c;
            b57 b57Var2 = ue3Var2.d;
            if (j5 == -1 && i2 == ue3Var2.b && b57Var != null) {
                long j6 = b57Var.d;
                ve3 ve3Var = ue3Var2.g;
                j = -1;
                ue3 ue3Var3 = (ue3) ve3Var.c.get(ve3Var.f);
                if (ue3Var3 != null) {
                    j3 = ue3Var3.c;
                }
                j3 = ve3Var.g + 1;
                if (j6 >= j3) {
                    ue3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (b57Var != null) {
                long j7 = b57Var.d;
                if (j7 != j) {
                    if (b57Var2 == null) {
                        if (!b57Var.c() && j7 == ue3Var2.c) {
                            j2 = ue3Var2.c;
                            if (j2 == j || j2 < j4) {
                                ue3Var = ue3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = nkc.a;
                                if (ue3Var.d != null && b57Var2 != null) {
                                    ue3Var = ue3Var2;
                                }
                            }
                        }
                    } else if (j7 == b57Var2.d && b57Var.b == b57Var2.b && b57Var.c == b57Var2.c) {
                        j2 = ue3Var2.c;
                        if (j2 == j) {
                        }
                        ue3Var = ue3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ue3Var2.b) {
                j2 = ue3Var2.c;
                if (j2 == j) {
                }
                ue3Var = ue3Var2;
                j4 = j2;
            }
        }
        if (ue3Var != null) {
            return ue3Var;
        }
        String str2 = (String) h.get();
        ue3 ue3Var4 = new ue3(this, str2, i2, b57Var);
        hashMap.put(str2, ue3Var4);
        return ue3Var4;
    }

    public final synchronized String d(j0c j0cVar, b57 b57Var) {
        return c(j0cVar.g(b57Var.a, this.b).c, b57Var).a;
    }

    public final void e(nk nkVar) {
        b57 b57Var;
        j0c j0cVar = nkVar.b;
        int i2 = nkVar.c;
        b57 b57Var2 = nkVar.d;
        boolean p = j0cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ue3 ue3Var = (ue3) hashMap.get(str);
                ue3Var.getClass();
                a(ue3Var);
                return;
            }
            return;
        }
        ue3 ue3Var2 = (ue3) hashMap.get(str);
        this.f = c(i2, b57Var2).a;
        f(nkVar);
        if (b57Var2 != null) {
            long j = b57Var2.d;
            if (b57Var2.c()) {
                if (ue3Var2 != null && ue3Var2.c == j && (b57Var = ue3Var2.d) != null && b57Var.b == b57Var2.b && b57Var.c == b57Var2.c) {
                    return;
                }
                c(i2, new b57(j, b57Var2.a));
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
    public final synchronized void f(nk nkVar) {
        long j;
        this.d.getClass();
        if (nkVar.b.p()) {
            return;
        }
        b57 b57Var = nkVar.d;
        if (b57Var != null) {
            long j2 = b57Var.d;
            if (j2 != -1) {
                ue3 ue3Var = (ue3) this.c.get(this.f);
                if (ue3Var != null) {
                    j = ue3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            ue3 ue3Var2 = (ue3) this.c.get(this.f);
            if (ue3Var2 != null && ue3Var2.c == -1 && ue3Var2.b != nkVar.c) {
                return;
            }
        }
        ue3 c = c(nkVar.c, nkVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        b57 b57Var2 = nkVar.d;
        if (b57Var2 != null && b57Var2.c()) {
            b57 b57Var3 = nkVar.d;
            ue3 c2 = c(nkVar.c, new b57(b57Var3.a, b57Var3.d, b57Var3.b));
            if (!c2.e) {
                c2.e = true;
                nkVar.b.g(nkVar.d.a, this.b);
                this.b.d(nkVar.d.b);
                String str = nkc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(nkVar, c.a);
        }
    }

    public final synchronized void g(nk nkVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ue3 ue3Var = (ue3) it.next();
            if (ue3Var.a(nkVar)) {
                it.remove();
                boolean equals = ue3Var.a.equals(this.f);
                if (equals) {
                    a(ue3Var);
                }
                if (ue3Var.e) {
                    if (z && equals) {
                        boolean z2 = ue3Var.f;
                    }
                    this.d.p(nkVar, ue3Var.a);
                }
            }
        }
        e(nkVar);
    }
}
