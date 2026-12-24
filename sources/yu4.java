// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yu4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ fv4 e;

    public /* synthetic */ yu4(fv4 fv4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = fv4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        fv4 fv4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = rl4.z(f2, f3, f, f3);
                fv4Var.getClass();
                fv4Var.i.setX(z + (fv4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                fv4Var.l.setAlpha(f4);
                fv4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = rl4.z(f2, f3, f, f3);
                fv4Var.getClass();
                fv4Var.i.setX(z2 + (fv4Var.f.getWidth() - i));
                fv4Var.l.setAlpha(f);
                fv4Var.j.setAlpha(f);
                break;
        }
    }
}
