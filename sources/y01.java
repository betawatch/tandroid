// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class y01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p11 b;

    public /* synthetic */ y01(p11 p11Var, byte b) {
        this.a = b;
        this.b = p11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        p11 p11Var = this.b;
        switch (b) {
            case 0:
                p11Var.m = null;
                if (p11Var.c == 1) {
                    p11Var.y();
                    break;
                }
                break;
            case 1:
                p11Var.O = null;
                p11Var.u();
                break;
            case 2:
                p11Var.O = null;
                p11Var.u();
                break;
            case 3:
                p11Var.O = null;
                p11Var.u();
                break;
            case 4:
                p11 p11Var2 = this.b;
                s84[] s84VarArr = p11Var2.z;
                p11Var2.n = null;
                byte b2 = p11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = p11Var2.d;
                    if (b2 == 2 && p11Var2.t) {
                        s84 s84Var = s84VarArr[p11Var2.y ? 1 : 0];
                        if (p11Var2.o(s84Var)) {
                            long h = p11Var2.a.h();
                            if (p11Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    f11 f11Var = (f11) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (n11 n11Var : f11Var.k.values()) {
                                        m11 l = p11Var2.l(n11Var.a);
                                        if (n11Var.d != null && l != null && n11Var.c > 0) {
                                            arrayList2.add(n11Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        n11 n11Var2 = (n11) arrayList2.get(i3);
                                        m11 l2 = p11Var2.l(n11Var2.a);
                                        s84 s84Var2 = s84VarArr[p11Var2.y ? 1 : 0];
                                        long j = n11Var2.g;
                                        int i5 = size2;
                                        int i6 = n11Var2.c;
                                        l2.getClass();
                                        int a = p11Var2.a(s84Var2, h, j, i6, 0, f11Var.a);
                                        if (a >= 0) {
                                            p11Var2.g(n11Var2);
                                            n11Var2.c = a;
                                            p11Var2.r(f11Var, n11Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (f11 f11Var2 : treeMap.values()) {
                                    if (f11Var2.c != null && f11Var2.b > 1) {
                                        arrayList3.add(f11Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    f11 f11Var3 = (f11) obj2;
                                    int a2 = p11Var2.a(s84Var, h, f11Var3.f, f11Var3.b, 1, f11Var3.a);
                                    if (a2 >= 0) {
                                        f11Var3.c.cancel();
                                        f11Var3.c = null;
                                        p11Var2.v--;
                                        f11Var3.b = a2;
                                        p11Var2.p(f11Var3);
                                    }
                                }
                            }
                        }
                    }
                    p11Var2.B();
                    break;
                }
                break;
            case 5:
                p11Var.l = null;
                p11Var.w();
                break;
            case 6:
                if (p11Var.c == 0) {
                    p11Var.a.a("start");
                    p11Var.y();
                    break;
                }
                break;
            default:
                e11 e11Var = p11Var.a;
                if (p11Var.c == 3) {
                    long h2 = e11Var.h() - p11Var.o;
                    e11Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        p11Var.e(false);
                        p11.d(p11Var.l);
                        p11Var.l = null;
                        p11Var.y();
                        break;
                    } else {
                        p11Var.c = (byte) 2;
                        p11Var.e = p11Var.b();
                        p11Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
