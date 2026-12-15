// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw3 b;

    public /* synthetic */ yw3(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                zw3Var.post(new yw3(zw3Var, b2));
                break;
            case 1:
                zw3Var.h();
                zw3Var.d();
                break;
            case 2:
                zw3Var.y = false;
                zw3Var.d = false;
                zw3Var.h();
                ArrayList arrayList = zw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((zya) arrayList.get(0)).q = new yw3(zw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(zw3Var.getHeight(), 2.0d) + Math.pow(zw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((zya) obj).j(zw3Var.w, zw3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                zw3Var.post(new yw3(zw3Var, (byte) 4));
                break;
            default:
                zw3Var.j(false, true);
                break;
        }
    }
}
