// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vu4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ dv4 e;

    public /* synthetic */ vu4(dv4 dv4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = dv4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        dv4 dv4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = dv4Var.f;
                dv4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (dv4Var.M) {
                    dv4Var.f.setY(f2 - r4.getHeight());
                    dv4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = dv4Var.f;
                dv4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                dv4Var.f.setX(f2 - r5.getWidth());
                dv4Var.g.setX(r5.getWidth() - i);
                dv4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = dv4Var.f;
                dv4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (dv4Var.M) {
                    dv4Var.f.setY(f2 - (r4.getHeight() - i));
                    dv4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = dv4Var.f;
                dv4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                dv4Var.f.setX(f2 - r5.getWidth());
                dv4Var.g.setX(r5.getWidth() - i2);
                dv4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ vu4(dv4 dv4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = dv4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
