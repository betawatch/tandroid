// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a27 b;

    public /* synthetic */ z17(a27 a27Var, byte b) {
        this.a = b;
        this.b = a27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a27 a27Var = this.b;
        switch (b) {
            case 0:
                a27Var.d();
                cn.g3(new z17(a27Var, (byte) 1));
                break;
            default:
                a27Var.X = false;
                a27Var.Y = false;
                a27Var.Z = null;
                ArrayList arrayList = a27Var.a0;
                a27Var.a0 = null;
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
