// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob0 b;

    public /* synthetic */ ya0(ob0 ob0Var, byte b) {
        this.a = b;
        this.b = ob0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob0 ob0Var = this.b;
        switch (b) {
            case 0:
                if (!ob0Var.V) {
                    if (ob0Var.O <= 0.0f) {
                        ob0Var.j0(!ob0Var.a.w, true, false);
                        break;
                    } else {
                        if (ob0Var.N != null) {
                            ob0Var.F = 1.0f;
                            ob0Var.G = true;
                        }
                        gl.u1(ob0Var.fragmentView);
                        break;
                    }
                }
                break;
            default:
                ob0Var.getClass();
                ob0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                break;
        }
    }
}
