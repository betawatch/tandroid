// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu6 b;

    public /* synthetic */ vu6(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                wu6Var.d();
                bm.f3(new vu6(wu6Var, (byte) 1));
                break;
            default:
                wu6Var.X = false;
                wu6Var.Y = false;
                wu6Var.Z = null;
                ArrayList arrayList = wu6Var.a0;
                wu6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
