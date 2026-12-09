// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ze9 implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ af9 e;

    public ze9(af9 af9Var, View view, int i, float f, float f2) {
        this.e = af9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xz5 xz5Var = this.e.b;
        hf9 hf9Var = (hf9) xz5Var.b;
        if (this == hf9Var.R1) {
            hf9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            hf9Var.r1(view, 0.0f, 0.0f, false);
            if (((hf9) xz5Var.b).Q1) {
                return;
            }
            try {
                view.playSoundEffect(0);
            } catch (Exception unused) {
            }
            view.sendAccessibilityEvent(1);
            int i = this.b;
            if (i != -1) {
                hf9 hf9Var2 = (hf9) xz5Var.b;
                ve9 ve9Var = hf9Var2.U0;
                if (ve9Var != null) {
                    ve9Var.d(i, view);
                    return;
                }
                we9 we9Var = hf9Var2.V0;
                if (we9Var != null) {
                    we9Var.c(this.c - view.getX(), this.d - view.getY(), i, view);
                }
            }
        }
    }
}
