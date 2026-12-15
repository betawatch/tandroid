// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ eq4 e;

    public /* synthetic */ wp4(eq4 eq4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = eq4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        eq4 eq4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = eq4Var.f;
                eq4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (eq4Var.M) {
                    eq4Var.f.setY(f2 - r4.getHeight());
                    eq4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = eq4Var.f;
                eq4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                eq4Var.f.setX(f2 - r5.getWidth());
                eq4Var.g.setX(r5.getWidth() - i);
                eq4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = eq4Var.f;
                eq4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (eq4Var.M) {
                    eq4Var.f.setY(f2 - (r4.getHeight() - i));
                    eq4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = eq4Var.f;
                eq4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                eq4Var.f.setX(f2 - r5.getWidth());
                eq4Var.g.setX(r5.getWidth() - i2);
                eq4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ wp4(eq4 eq4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = eq4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
