// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ wd7(ij7 ij7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new wd7(ij7Var, arrayList, (byte) 2));
                return;
            case 1:
                bm.f3(new wd7(ij7Var, arrayList, (byte) 4));
                return;
            case 2:
                ij7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ij7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                ij7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                ij7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                bm.f3(new wd7(ij7Var, arrayList, (byte) 8));
                return;
            default:
                ij7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ij7Var.o4(ij7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
