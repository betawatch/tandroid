// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz7 b;

    public /* synthetic */ wz7(yz7 yz7Var, byte b) {
        this.a = b;
        this.b = yz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yz7 yz7Var = this.b;
        switch (b) {
            case 0:
                yz7Var.invalidate();
                yz7Var.b();
                break;
            default:
                ArrayList arrayList = yz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((k79) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
