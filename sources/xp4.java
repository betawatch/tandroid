// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ eq4 e;

    public /* synthetic */ xp4(eq4 eq4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = eq4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        eq4 eq4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = go4.z(f2, f3, f, f3);
                eq4Var.getClass();
                eq4Var.i.setX(z + (eq4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                eq4Var.l.setAlpha(f4);
                eq4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = go4.z(f2, f3, f, f3);
                eq4Var.getClass();
                eq4Var.i.setX(z2 + (eq4Var.f.getWidth() - i));
                eq4Var.l.setAlpha(f);
                eq4Var.j.setAlpha(f);
                break;
        }
    }
}
