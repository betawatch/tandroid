// default package

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wt3 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au3 b;

    public /* synthetic */ wt3(au3 au3Var, byte b) {
        this.a = b;
        this.b = au3Var;
    }

    @Override // cnc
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
                    iib a = ((zt3) arrayList.get(i)).a();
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
                egb O1 = oj7.s1(au3Var.a).O1();
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    dgb dgbVar = new dgb(O1, (iib) obj2);
                    O1.c(dgbVar.K, dgbVar, O1.b, false);
                }
                uv7.f(O1.a).k(uv7.A5, new Object[0]);
                break;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                au3Var.getClass();
                long currentTimeMillis2 = System.currentTimeMillis();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                    iib a2 = ((zt3) arrayList5.get(i3)).a();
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
                uv7.f(au3Var.a).k(uv7.D5, new Object[0]);
                break;
        }
    }
}
