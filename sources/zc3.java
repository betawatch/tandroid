// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zc3 {
    public static final l40 h = new l40((byte) 2);
    public static final Random i = new Random();
    public cw6 d;
    public String f;
    public final wvb a = new wvb();
    public final uvb b = new uvb();
    public final HashMap c = new HashMap();
    public xvb e = xvb.a;
    public long g = -1;

    public final void a(yc3 yc3Var) {
        long j = yc3Var.c;
        if (j != -1 && yc3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(uj ujVar) {
        cw6 cw6Var;
        String str = this.f;
        if (str != null) {
            yc3 yc3Var = (yc3) this.c.get(str);
            yc3Var.getClass();
            a(yc3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            yc3 yc3Var2 = (yc3) it.next();
            it.remove();
            if (yc3Var2.e && (cw6Var = this.d) != null) {
                cw6Var.p(ujVar, yc3Var2.a);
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
    public final yc3 c(int i2, a27 a27Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        yc3 yc3Var = null;
        long j4 = Long.MAX_VALUE;
        for (yc3 yc3Var2 : hashMap.values()) {
            long j5 = yc3Var2.c;
            a27 a27Var2 = yc3Var2.d;
            if (j5 == -1 && i2 == yc3Var2.b && a27Var != null) {
                long j6 = a27Var.d;
                zc3 zc3Var = yc3Var2.g;
                j = -1;
                yc3 yc3Var3 = (yc3) zc3Var.c.get(zc3Var.f);
                if (yc3Var3 != null) {
                    j3 = yc3Var3.c;
                }
                j3 = zc3Var.g + 1;
                if (j6 >= j3) {
                    yc3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (a27Var != null) {
                long j7 = a27Var.d;
                if (j7 != j) {
                    if (a27Var2 == null) {
                        if (!a27Var.c() && j7 == yc3Var2.c) {
                            j2 = yc3Var2.c;
                            if (j2 == j || j2 < j4) {
                                yc3Var = yc3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = egc.a;
                                if (yc3Var.d != null && a27Var2 != null) {
                                    yc3Var = yc3Var2;
                                }
                            }
                        }
                    } else if (j7 == a27Var2.d && a27Var.b == a27Var2.b && a27Var.c == a27Var2.c) {
                        j2 = yc3Var2.c;
                        if (j2 == j) {
                        }
                        yc3Var = yc3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == yc3Var2.b) {
                j2 = yc3Var2.c;
                if (j2 == j) {
                }
                yc3Var = yc3Var2;
                j4 = j2;
            }
        }
        if (yc3Var != null) {
            return yc3Var;
        }
        String str2 = (String) h.get();
        yc3 yc3Var4 = new yc3(this, str2, i2, a27Var);
        hashMap.put(str2, yc3Var4);
        return yc3Var4;
    }

    public final synchronized String d(xvb xvbVar, a27 a27Var) {
        return c(xvbVar.g(a27Var.a, this.b).c, a27Var).a;
    }

    public final void e(uj ujVar) {
        a27 a27Var;
        xvb xvbVar = ujVar.b;
        int i2 = ujVar.c;
        a27 a27Var2 = ujVar.d;
        boolean p = xvbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                yc3 yc3Var = (yc3) hashMap.get(str);
                yc3Var.getClass();
                a(yc3Var);
                return;
            }
            return;
        }
        yc3 yc3Var2 = (yc3) hashMap.get(str);
        this.f = c(i2, a27Var2).a;
        f(ujVar);
        if (a27Var2 != null) {
            long j = a27Var2.d;
            if (a27Var2.c()) {
                if (yc3Var2 != null && yc3Var2.c == j && (a27Var = yc3Var2.d) != null && a27Var.b == a27Var2.b && a27Var.c == a27Var2.c) {
                    return;
                }
                c(i2, new a27(j, a27Var2.a));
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
    public final synchronized void f(uj ujVar) {
        long j;
        this.d.getClass();
        if (ujVar.b.p()) {
            return;
        }
        a27 a27Var = ujVar.d;
        if (a27Var != null) {
            long j2 = a27Var.d;
            if (j2 != -1) {
                yc3 yc3Var = (yc3) this.c.get(this.f);
                if (yc3Var != null) {
                    j = yc3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            yc3 yc3Var2 = (yc3) this.c.get(this.f);
            if (yc3Var2 != null && yc3Var2.c == -1 && yc3Var2.b != ujVar.c) {
                return;
            }
        }
        yc3 c = c(ujVar.c, ujVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        a27 a27Var2 = ujVar.d;
        if (a27Var2 != null && a27Var2.c()) {
            a27 a27Var3 = ujVar.d;
            yc3 c2 = c(ujVar.c, new a27(a27Var3.a, a27Var3.d, a27Var3.b));
            if (!c2.e) {
                c2.e = true;
                ujVar.b.g(ujVar.d.a, this.b);
                this.b.d(ujVar.d.b);
                String str = egc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(ujVar, c.a);
        }
    }

    public final synchronized void g(uj ujVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            yc3 yc3Var = (yc3) it.next();
            if (yc3Var.a(ujVar)) {
                it.remove();
                boolean equals = yc3Var.a.equals(this.f);
                if (equals) {
                    a(yc3Var);
                }
                if (yc3Var.e) {
                    if (z && equals) {
                        boolean z2 = yc3Var.f;
                    }
                    this.d.p(ujVar, yc3Var.a);
                }
            }
        }
        e(ujVar);
    }
}
