// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vq4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ cr4 e;

    public /* synthetic */ vq4(cr4 cr4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = cr4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        cr4 cr4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = sh4.z(f2, f3, f, f3);
                cr4Var.getClass();
                cr4Var.i.setX(z + (cr4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                cr4Var.l.setAlpha(f4);
                cr4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = sh4.z(f2, f3, f, f3);
                cr4Var.getClass();
                cr4Var.i.setX(z2 + (cr4Var.f.getWidth() - i));
                cr4Var.l.setAlpha(f);
                cr4Var.j.setAlpha(f);
                break;
        }
    }
}
