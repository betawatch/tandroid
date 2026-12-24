// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zt3 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du3 b;

    public /* synthetic */ zt3(du3 du3Var, byte b) {
        this.a = b;
        this.b = du3Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        du3 du3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    hkb a = ((cu3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                du3Var.c(arrayList3);
                du3Var.f = false;
                du3Var.e = true;
                yhb Q1 = pk7.u1(du3Var.a).Q1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    xhb xhbVar = new xhb(Q1, (hkb) obj2);
                    Q1.c(xhbVar.K, xhbVar, Q1.b, false);
                }
                xw7.f(Q1.a).k(xw7.D5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                du3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    hkb a2 = ((cu3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        du3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                du3Var.c(arrayList7);
                du3Var.d = false;
                du3Var.c = true;
                xw7.f(du3Var.a).k(xw7.G5, new Object[0]);
                break;
        }
    }
}
