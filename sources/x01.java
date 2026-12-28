// default package

import java.util.ArrayList;
import java.util.TreeMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class x01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o11 b;

    public /* synthetic */ x01(o11 o11Var, byte b) {
        this.a = b;
        this.b = o11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        o11 o11Var = this.b;
        switch (b) {
            case 0:
                o11Var.m = null;
                if (o11Var.c == 1) {
                    o11Var.y();
                    break;
                }
                break;
            case 1:
                o11Var.O = null;
                o11Var.u();
                break;
            case 2:
                o11Var.O = null;
                o11Var.u();
                break;
            case 3:
                o11Var.O = null;
                o11Var.u();
                break;
            case 4:
                o11 o11Var2 = this.b;
                r84[] r84VarArr = o11Var2.z;
                o11Var2.n = null;
                byte b2 = o11Var2.c;
                if (b2 != 4) {
                    TreeMap treeMap = o11Var2.d;
                    if (b2 == 2 && o11Var2.t) {
                        r84 r84Var = r84VarArr[o11Var2.y ? 1 : 0];
                        if (o11Var2.o(r84Var)) {
                            long h = o11Var2.a.h();
                            if (o11Var2.F) {
                                ArrayList arrayList = new ArrayList(treeMap.values());
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    e11 e11Var = (e11) obj;
                                    ArrayList arrayList2 = new ArrayList();
                                    for (m11 m11Var : e11Var.k.values()) {
                                        l11 l = o11Var2.l(m11Var.a);
                                        if (m11Var.d != null && l != null && m11Var.c > 0) {
                                            arrayList2.add(m11Var);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = i;
                                    while (i3 < size2) {
                                        int i4 = i3 + 1;
                                        m11 m11Var2 = (m11) arrayList2.get(i3);
                                        l11 l2 = o11Var2.l(m11Var2.a);
                                        r84 r84Var2 = r84VarArr[o11Var2.y ? 1 : 0];
                                        long j = m11Var2.g;
                                        int i5 = size2;
                                        int i6 = m11Var2.c;
                                        l2.getClass();
                                        int a = o11Var2.a(r84Var2, h, j, i6, 0, e11Var.a);
                                        if (a >= 0) {
                                            o11Var2.g(m11Var2);
                                            m11Var2.c = a;
                                            o11Var2.r(e11Var, m11Var2);
                                        }
                                        i3 = i4;
                                        size2 = i5;
                                        i = 0;
                                    }
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (e11 e11Var2 : treeMap.values()) {
                                    if (e11Var2.c != null && e11Var2.b > 1) {
                                        arrayList3.add(e11Var2);
                                    }
                                }
                                int size3 = arrayList3.size();
                                while (i < size3) {
                                    Object obj2 = arrayList3.get(i);
                                    i++;
                                    e11 e11Var3 = (e11) obj2;
                                    int a2 = o11Var2.a(r84Var, h, e11Var3.f, e11Var3.b, 1, e11Var3.a);
                                    if (a2 >= 0) {
                                        e11Var3.c.cancel();
                                        e11Var3.c = null;
                                        o11Var2.v--;
                                        e11Var3.b = a2;
                                        o11Var2.p(e11Var3);
                                    }
                                }
                            }
                        }
                    }
                    o11Var2.B();
                    break;
                }
                break;
            case 5:
                o11Var.l = null;
                o11Var.w();
                break;
            case 6:
                if (o11Var.c == 0) {
                    o11Var.a.a("start");
                    o11Var.y();
                    break;
                }
                break;
            default:
                d11 d11Var = o11Var.a;
                if (o11Var.c == 3) {
                    long h2 = d11Var.h() - o11Var.o;
                    d11Var.a("rejoined after " + h2 + " ms");
                    if (h2 > 30000) {
                        o11Var.e(false);
                        o11.d(o11Var.l);
                        o11Var.l = null;
                        o11Var.y();
                        break;
                    } else {
                        o11Var.c = (byte) 2;
                        o11Var.e = o11Var.b();
                        o11Var.w();
                        break;
                    }
                }
                break;
        }
    }
}
