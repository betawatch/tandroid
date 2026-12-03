// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ cp4 e;

    public /* synthetic */ vo4(cp4 cp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = cp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        cp4 cp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = jg4.A(f2, f3, f, f3);
                cp4Var.getClass();
                cp4Var.i.setX(A + (cp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                cp4Var.l.setAlpha(f4);
                cp4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = jg4.A(f2, f3, f, f3);
                cp4Var.getClass();
                cp4Var.i.setX(A2 + (cp4Var.f.getWidth() - i));
                cp4Var.l.setAlpha(f);
                cp4Var.j.setAlpha(f);
                break;
        }
    }
}
