// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xy7(dz7 dz7Var, int i, byte b) {
        this.a = b;
        this.b = dz7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dz7 dz7Var = this.b;
        switch (b) {
            case 0:
                dz7Var.getClass();
                ex7.e().k(ex7.P4, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(ex7.f2, Integer.valueOf(i));
                break;
            case 1:
                ex7.e().k(ex7.P4, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(ex7.f2, Integer.valueOf(i));
                break;
            case 2:
                ex7.e().k(ex7.P4, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(ex7.f2, Integer.valueOf(i));
                break;
            case 3:
                ex7.e().k(ex7.P4, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(ex7.f2, Integer.valueOf(i));
                break;
            case 4:
                if (dz7Var.M == 0) {
                    dz7Var.w.clear();
                    ex7.e().k(ex7.m4, new Object[0]);
                }
                ex7.e().k(ex7.P4, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(ex7.f2, Integer.valueOf(i));
                break;
            case 5:
                sp6 sp6Var = dz7Var.c;
                ArrayList arrayList = dz7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    dc7 dc7Var = (dc7) arrayList.get(i2);
                    if (dc7Var.J && Math.abs(dc7Var.j1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) sp6Var.f(dc7.E0(dc7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(dc7Var.j1());
                            if (sparseArray.size() <= 0) {
                                sp6Var.l(dc7.E0(dc7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(dc7Var.j1()));
                        dz7Var.getMessagesStorage().H(arrayList2, dc7.E0(dc7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    dz7Var.Z(false);
                    break;
                }
                break;
            case 6:
                dz7Var.getClass();
                sp6 sp6Var2 = new sp6();
                sp6Var2.k(0L, suh.a(Integer.valueOf(i)));
                dz7Var.M(sp6Var2, false);
                break;
            case 7:
                if (z21.a) {
                    ug4.b("set last online from other device = " + i);
                }
                dz7Var.P = i;
                break;
            default:
                dz7Var.h(i);
                break;
        }
    }
}
