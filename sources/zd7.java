// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ zd7(lj7 lj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new zd7(lj7Var, arrayList, (byte) 2));
                return;
            case 1:
                bm.f3(new zd7(lj7Var, arrayList, (byte) 4));
                return;
            case 2:
                lj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    lj7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                lj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                lj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                bm.f3(new zd7(lj7Var, arrayList, (byte) 8));
                return;
            default:
                lj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lj7Var.o4(lj7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
