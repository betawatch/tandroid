// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ zc7(li7 li7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                am.f3(new zc7(li7Var, arrayList, (byte) 2));
                return;
            case 1:
                am.f3(new zc7(li7Var, arrayList, (byte) 4));
                return;
            case 2:
                li7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    li7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                li7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                li7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                am.f3(new zc7(li7Var, arrayList, (byte) 8));
                return;
            default:
                li7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            li7Var.o4(li7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
