// default package

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xe3 {
    public static final t50 h = new t50((byte) 2);
    public static final Random i = new Random();
    public oz6 d;
    public String f;
    public final n0c a = new n0c();
    public final l0c b = new l0c();
    public final HashMap c = new HashMap();
    public o0c e = o0c.a;
    public long g = -1;

    public final void a(we3 we3Var) {
        long j = we3Var.c;
        if (j != -1 && we3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ok okVar) {
        oz6 oz6Var;
        String str = this.f;
        if (str != null) {
            we3 we3Var = (we3) this.c.get(str);
            we3Var.getClass();
            a(we3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            we3 we3Var2 = (we3) it.next();
            it.remove();
            if (we3Var2.e && (oz6Var = this.d) != null) {
                oz6Var.p(okVar, we3Var2.a);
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
    public final we3 c(int i2, n57 n57Var) {
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.c;
        we3 we3Var = null;
        long j4 = Long.MAX_VALUE;
        for (we3 we3Var2 : hashMap.values()) {
            long j5 = we3Var2.c;
            n57 n57Var2 = we3Var2.d;
            if (j5 == -1 && i2 == we3Var2.b && n57Var != null) {
                long j6 = n57Var.d;
                xe3 xe3Var = we3Var2.g;
                j = -1;
                we3 we3Var3 = (we3) xe3Var.c.get(xe3Var.f);
                if (we3Var3 != null) {
                    j3 = we3Var3.c;
                }
                j3 = xe3Var.g + 1;
                if (j6 >= j3) {
                    we3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (n57Var != null) {
                long j7 = n57Var.d;
                if (j7 != j) {
                    if (n57Var2 == null) {
                        if (!n57Var.c() && j7 == we3Var2.c) {
                            j2 = we3Var2.c;
                            if (j2 == j || j2 < j4) {
                                we3Var = we3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = wkc.a;
                                if (we3Var.d != null && n57Var2 != null) {
                                    we3Var = we3Var2;
                                }
                            }
                        }
                    } else if (j7 == n57Var2.d && n57Var.b == n57Var2.b && n57Var.c == n57Var2.c) {
                        j2 = we3Var2.c;
                        if (j2 == j) {
                        }
                        we3Var = we3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == we3Var2.b) {
                j2 = we3Var2.c;
                if (j2 == j) {
                }
                we3Var = we3Var2;
                j4 = j2;
            }
        }
        if (we3Var != null) {
            return we3Var;
        }
        String str2 = (String) h.get();
        we3 we3Var4 = new we3(this, str2, i2, n57Var);
        hashMap.put(str2, we3Var4);
        return we3Var4;
    }

    public final synchronized String d(o0c o0cVar, n57 n57Var) {
        return c(o0cVar.g(n57Var.a, this.b).c, n57Var).a;
    }

    public final void e(ok okVar) {
        n57 n57Var;
        o0c o0cVar = okVar.b;
        int i2 = okVar.c;
        n57 n57Var2 = okVar.d;
        boolean p = o0cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                we3 we3Var = (we3) hashMap.get(str);
                we3Var.getClass();
                a(we3Var);
                return;
            }
            return;
        }
        we3 we3Var2 = (we3) hashMap.get(str);
        this.f = c(i2, n57Var2).a;
        f(okVar);
        if (n57Var2 != null) {
            long j = n57Var2.d;
            if (n57Var2.c()) {
                if (we3Var2 != null && we3Var2.c == j && (n57Var = we3Var2.d) != null && n57Var.b == n57Var2.b && n57Var.c == n57Var2.c) {
                    return;
                }
                c(i2, new n57(j, n57Var2.a));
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
    public final synchronized void f(ok okVar) {
        long j;
        this.d.getClass();
        if (okVar.b.p()) {
            return;
        }
        n57 n57Var = okVar.d;
        if (n57Var != null) {
            long j2 = n57Var.d;
            if (j2 != -1) {
                we3 we3Var = (we3) this.c.get(this.f);
                if (we3Var != null) {
                    j = we3Var.c;
                }
                j = this.g + 1;
                if (j2 < j) {
                    return;
                }
            }
            we3 we3Var2 = (we3) this.c.get(this.f);
            if (we3Var2 != null && we3Var2.c == -1 && we3Var2.b != okVar.c) {
                return;
            }
        }
        we3 c = c(okVar.c, okVar.d);
        if (this.f == null) {
            this.f = c.a;
        }
        n57 n57Var2 = okVar.d;
        if (n57Var2 != null && n57Var2.c()) {
            n57 n57Var3 = okVar.d;
            we3 c2 = c(okVar.c, new n57(n57Var3.a, n57Var3.d, n57Var3.b));
            if (!c2.e) {
                c2.e = true;
                okVar.b.g(okVar.d.a, this.b);
                this.b.d(okVar.d.b);
                String str = wkc.a;
                this.d.getClass();
            }
        }
        if (!c.e) {
            c.e = true;
            this.d.getClass();
        }
        if (c.a.equals(this.f) && !c.f) {
            c.f = true;
            this.d.o(okVar, c.a);
        }
    }

    public final synchronized void g(ok okVar, int i2) {
        this.d.getClass();
        boolean z = i2 == 0;
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            we3 we3Var = (we3) it.next();
            if (we3Var.a(okVar)) {
                it.remove();
                boolean equals = we3Var.a.equals(this.f);
                if (equals) {
                    a(we3Var);
                }
                if (we3Var.e) {
                    if (z && equals) {
                        boolean z2 = we3Var.f;
                    }
                    this.d.p(okVar, we3Var.a);
                }
            }
        }
        e(okVar);
    }
}
