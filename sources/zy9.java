// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz9 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ zy9(uz9 uz9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                View L1 = uz9Var.L1(jn0Var);
                if (L1 instanceof p3a) {
                    p3a p3aVar = (p3a) L1;
                    p3aVar.A();
                    p3aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                uz9Var.i3(jn0Var);
                break;
            case 2:
                uz9Var.i3(jn0Var);
                break;
            case 3:
                uz9Var.j3(jn0Var);
                break;
            case 4:
                uz9Var.i3(jn0Var);
                break;
            default:
                uz9Var.i3(jn0Var);
                break;
        }
    }
}
