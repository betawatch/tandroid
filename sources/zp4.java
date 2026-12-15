// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ gq4 e;

    public /* synthetic */ zp4(gq4 gq4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = gq4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        gq4 gq4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = io4.z(f2, f3, f, f3);
                gq4Var.getClass();
                gq4Var.i.setX(z + (gq4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                gq4Var.l.setAlpha(f4);
                gq4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = io4.z(f2, f3, f, f3);
                gq4Var.getClass();
                gq4Var.i.setX(z2 + (gq4Var.f.getWidth() - i));
                gq4Var.l.setAlpha(f);
                gq4Var.j.setAlpha(f);
                break;
        }
    }
}
