// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws6 b;

    public /* synthetic */ vs6(ws6 ws6Var, byte b) {
        this.a = b;
        this.b = ws6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws6 ws6Var = this.b;
        switch (b) {
            case 0:
                ws6Var.d();
                pl.e3(new vs6(ws6Var, (byte) 1));
                break;
            default:
                ws6Var.X = false;
                ws6Var.Y = false;
                ws6Var.Z = null;
                ArrayList arrayList = ws6Var.a0;
                ws6Var.a0 = null;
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
