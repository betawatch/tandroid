// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xu4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ fv4 e;

    public /* synthetic */ xu4(fv4 fv4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = fv4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        fv4 fv4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = fv4Var.f;
                fv4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (fv4Var.M) {
                    fv4Var.f.setY(f2 - r4.getHeight());
                    fv4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = fv4Var.f;
                fv4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                fv4Var.f.setX(f2 - r5.getWidth());
                fv4Var.g.setX(r5.getWidth() - i);
                fv4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = fv4Var.f;
                fv4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (fv4Var.M) {
                    fv4Var.f.setY(f2 - (r4.getHeight() - i));
                    fv4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = fv4Var.f;
                fv4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                fv4Var.f.setX(f2 - r5.getWidth());
                fv4Var.g.setX(r5.getWidth() - i2);
                fv4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ xu4(fv4 fv4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = fv4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
