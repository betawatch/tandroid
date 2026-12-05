// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ wb7(kh7 kh7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object[] objArr = 0;
        ArrayList arrayList = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 1:
                pl.e3(new wb7(kh7Var, arrayList, (byte) 2));
                return;
            case 2:
                kh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                pl.e3(new wb7(kh7Var, arrayList, (byte) 4));
                return;
            case 4:
                kh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    kh7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 6:
                break;
            case 7:
                kh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            default:
                pl.e3(new wb7(kh7Var, arrayList, objArr == true ? 1 : 0));
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            kh7Var.o4(kh7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
