// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw7 b;

    public /* synthetic */ vw7(xw7 xw7Var, byte b) {
        this.a = b;
        this.b = xw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xw7 xw7Var = this.b;
        switch (b) {
            case 0:
                xw7Var.invalidate();
                xw7Var.b();
                break;
            default:
                ArrayList arrayList = xw7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((j49) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
