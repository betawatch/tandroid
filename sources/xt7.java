// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xt7(eu7 eu7Var, int i, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                eu7Var.getClass();
                ds7.e().k(ds7.J4, Integer.valueOf(eu7Var.currentAccount));
                eu7Var.getNotificationCenter().k(ds7.d2, Integer.valueOf(i));
                break;
            case 1:
                ds7.e().k(ds7.J4, Integer.valueOf(eu7Var.currentAccount));
                eu7Var.getNotificationCenter().k(ds7.d2, Integer.valueOf(i));
                break;
            case 2:
                ds7.e().k(ds7.J4, Integer.valueOf(eu7Var.currentAccount));
                eu7Var.getNotificationCenter().k(ds7.d2, Integer.valueOf(i));
                break;
            case 3:
                ds7.e().k(ds7.J4, Integer.valueOf(eu7Var.currentAccount));
                eu7Var.getNotificationCenter().k(ds7.d2, Integer.valueOf(i));
                break;
            case 4:
                if (eu7Var.J == 0) {
                    eu7Var.w.clear();
                    ds7.e().k(ds7.g4, new Object[0]);
                }
                ds7.e().k(ds7.J4, Integer.valueOf(eu7Var.currentAccount));
                eu7Var.getNotificationCenter().k(ds7.d2, Integer.valueOf(i));
                break;
            case 5:
                zl6 zl6Var = eu7Var.c;
                ArrayList arrayList = eu7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    s87 s87Var = (s87) arrayList.get(i2);
                    if (s87Var.J && Math.abs(s87Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(s87Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(s87Var.e1());
                            if (sparseArray.size() <= 0) {
                                zl6Var.l(s87.B0(s87Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(s87Var.e1()));
                        eu7Var.getMessagesStorage().F(arrayList2, s87.B0(s87Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    eu7Var.Z(false);
                    break;
                }
                break;
            case 6:
                eu7Var.getClass();
                zl6 zl6Var2 = new zl6();
                zl6Var2.k(0L, jze.a(Integer.valueOf(i)));
                eu7Var.M(zl6Var2, false);
                break;
            case 7:
                if (d21.a) {
                    ue4.b("set last online from other device = " + i);
                }
                eu7Var.M = i;
                break;
            default:
                eu7Var.h(i);
                break;
        }
    }
}
