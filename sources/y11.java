// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class y11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p21 b;

    public /* synthetic */ y11(p21 p21Var, byte b) {
        this.a = b;
        this.b = p21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        p21 p21Var = this.b;
        switch (b) {
            case 0:
                p21Var.m = null;
                if (p21Var.c == 1) {
                    p21Var.y();
                    break;
                }
                break;
            case 1:
                p21Var.O = null;
                p21Var.u();
                break;
            case 2:
                p21Var.O = null;
                p21Var.u();
                break;
            case 3:
                p21Var.O = null;
                p21Var.u();
                break;
            case 4:
                p21 p21Var2 = this.b;
                fc4[] fc4VarArr = p21Var2.z;
                p21Var2.n = null;
                byte b2 = p21Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = p21Var2.d;
                    if (b2 == 2 && p21Var2.t) {
                        fc4 fc4Var = fc4VarArr[p21Var2.y ? 1 : 0];
                        if (p21Var2.o(fc4Var)) {
                            long h = p21Var2.a.h();
                            if (p21Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    f21 f21Var = (f21) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (n21 n21Var : f21Var.k.values()) {
                                        m21 l = p21Var2.l(n21Var.a);
                                        if (n21Var.d != null && l != null && n21Var.c > 0) {
                                            arrayList2.add(n21Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        n21 n21Var2 = (n21) arrayList2.get(i3);
                                        m21 l2 = p21Var2.l(n21Var2.a);
                                        fc4 fc4Var2 = fc4VarArr[p21Var2.y ? 1 : 0];
                                        long j = n21Var2.g;
                                        int i5 = size2;
                                        int i6 = n21Var2.c;
                                        l2.getClass();
                                        int a = p21Var2.a(fc4Var2, h, j, i6, 0, f21Var.a);
                                        if (a >= 0) {
                                            p21Var2.g(n21Var2);
                                            n21Var2.c = a;
                                            p21Var2.r(f21Var, n21Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (f21 f21Var2 : treeMap.values()) {
                                    if (f21Var2.c != null && f21Var2.b > 1) {
                                        arrayList3.add(f21Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    f21 f21Var3 = (f21) obj2;
                                    int a2 = p21Var2.a(fc4Var, h, f21Var3.f, f21Var3.b, 1, f21Var3.a);
                                    if (a2 >= 0) {
                                        f21Var3.c.cancel();
                                        f21Var3.c = null;
                                        p21Var2.v--;
                                        f21Var3.b = a2;
                                        p21Var2.p(f21Var3);
                                    }
                                }
                            }
                        }
                    }
                    p21Var2.B();
                    break;
                }
                break;
            case 5:
                p21Var.l = null;
                p21Var.w();
                break;
            case 6:
                if (p21Var.c == 0) {
                    p21Var.a.a("start");
                    p21Var.y();
                    break;
                }
                break;
            default:
                e21 e21Var = p21Var.a;
                if (p21Var.c == 3) {
                    long h2 = e21Var.h() - p21Var.o;
                    e21Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        p21Var.e(false);
                        p21.d(p21Var.l);
                        p21Var.l = null;
                        p21Var.y();
                        break;
                    } else {
                        p21Var.c = (byte) 2;
                        p21Var.e = p21Var.b();
                        p21Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
