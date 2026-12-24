// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                float z = ho4.z(f2, f3, f, f3);
                gq4Var.getClass();
                gq4Var.i.setX(z + (gq4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                gq4Var.l.setAlpha(f4);
                gq4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = ho4.z(f2, f3, f, f3);
                gq4Var.getClass();
                gq4Var.i.setX(z2 + (gq4Var.f.getWidth() - i));
                gq4Var.l.setAlpha(f);
                gq4Var.j.setAlpha(f);
                break;
        }
    }
}
