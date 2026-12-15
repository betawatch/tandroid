// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ gq4 e;

    public /* synthetic */ yp4(gq4 gq4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = gq4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        gq4 gq4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = gq4Var.f;
                gq4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (gq4Var.M) {
                    gq4Var.f.setY(f2 - r4.getHeight());
                    gq4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = gq4Var.f;
                gq4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                gq4Var.f.setX(f2 - r5.getWidth());
                gq4Var.g.setX(r5.getWidth() - i);
                gq4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = gq4Var.f;
                gq4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (gq4Var.M) {
                    gq4Var.f.setY(f2 - (r4.getHeight() - i));
                    gq4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = gq4Var.f;
                gq4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                gq4Var.f.setX(f2 - r5.getWidth());
                gq4Var.g.setX(r5.getWidth() - i2);
                gq4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ yp4(gq4 gq4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = gq4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
