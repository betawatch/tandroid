// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ zx9(uy9 uy9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                View L1 = uy9Var.L1(jn0Var);
                if (L1 instanceof q2a) {
                    q2a q2aVar = (q2a) L1;
                    q2aVar.A();
                    q2aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                uy9Var.i3(jn0Var);
                break;
            case 2:
                uy9Var.i3(jn0Var);
                break;
            case 3:
                uy9Var.j3(jn0Var);
                break;
            case 4:
                uy9Var.i3(jn0Var);
                break;
            default:
                uy9Var.i3(jn0Var);
                break;
        }
    }
}
