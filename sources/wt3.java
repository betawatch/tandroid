// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wt3 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au3 b;

    public /* synthetic */ wt3(au3 au3Var, byte b) {
        this.a = b;
        this.b = au3Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        File file;
        File file2;
        byte b = this.a;
        au3 au3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    gib a = ((zt3) arrayList.get(i)).a();
                    if ((a.v() || ((file = a.L) != null && file.exists())) && currentTimeMillis - a.d <= 604800000) {
                        arrayList4.add(a);
                        arrayList2.add(Long.valueOf(a.b));
                    } else {
                        arrayList3.add(a);
                    }
                }
                au3Var.c(arrayList3);
                au3Var.f = false;
                au3Var.e = true;
                cgb O1 = mj7.s1(au3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    bgb bgbVar = new bgb(O1, (gib) obj2);
                    O1.c(bgbVar.K, bgbVar, O1.b, false);
                }
                sv7.f(O1.a).k(sv7.A5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                au3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    gib a2 = ((zt3) arrayList5.get(i3)).a();
                    if ((a2.v() || ((file2 = a2.L) != null && file2.exists())) && (!a2.g ? currentTimeMillis2 - a2.d <= 604800000 : currentTimeMillis2 <= a2.J)) {
                        au3Var.b.add(a2);
                        arrayList6.add(Long.valueOf(a2.b));
                    } else {
                        arrayList7.add(a2);
                    }
                }
                au3Var.c(arrayList7);
                au3Var.d = false;
                au3Var.c = true;
                sv7.f(au3Var.a).k(sv7.D5, new Object[0]);
                break;
        }
    }
}
