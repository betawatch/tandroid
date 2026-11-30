// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zm4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ gn4 e;

    public /* synthetic */ zm4(gn4 gn4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = gn4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        gn4 gn4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float A = me4.A(f2, f3, f, f3);
                gn4Var.getClass();
                gn4Var.i.setX(A + (gn4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                gn4Var.l.setAlpha(f4);
                gn4Var.j.setAlpha(f4);
                break;
            default:
                float A2 = me4.A(f2, f3, f, f3);
                gn4Var.getClass();
                gn4Var.i.setX(A2 + (gn4Var.f.getWidth() - i));
                gn4Var.l.setAlpha(f);
                gn4Var.j.setAlpha(f);
                break;
        }
    }
}
