// default package

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class yt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yt7(fu7 fu7Var, int i, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                fu7Var.getClass();
                es7.e().k(es7.J4, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(es7.d2, Integer.valueOf(i));
                break;
            case 1:
                es7.e().k(es7.J4, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(es7.d2, Integer.valueOf(i));
                break;
            case 2:
                es7.e().k(es7.J4, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(es7.d2, Integer.valueOf(i));
                break;
            case 3:
                es7.e().k(es7.J4, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(es7.d2, Integer.valueOf(i));
                break;
            case 4:
                if (fu7Var.J == 0) {
                    fu7Var.w.clear();
                    es7.e().k(es7.g4, new Object[0]);
                }
                es7.e().k(es7.J4, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(es7.d2, Integer.valueOf(i));
                break;
            case 5:
                am6 am6Var = fu7Var.c;
                ArrayList arrayList = fu7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    t87 t87Var = (t87) arrayList.get(i2);
                    if (t87Var.J && Math.abs(t87Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) am6Var.f(t87.B0(t87Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(t87Var.e1());
                            if (sparseArray.size() <= 0) {
                                am6Var.l(t87.B0(t87Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(t87Var.e1()));
                        fu7Var.getMessagesStorage().F(arrayList2, t87.B0(t87Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    fu7Var.Z(false);
                    break;
                }
                break;
            case 6:
                fu7Var.getClass();
                am6 am6Var2 = new am6();
                am6Var2.k(0L, kze.a(Integer.valueOf(i)));
                fu7Var.M(am6Var2, false);
                break;
            case 7:
                if (d21.a) {
                    ve4.b("set last online from other device = " + i);
                }
                fu7Var.M = i;
                break;
            default:
                fu7Var.h(i);
                break;
        }
    }
}
