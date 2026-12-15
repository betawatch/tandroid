// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zp4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ hq4 e;

    public /* synthetic */ zp4(hq4 hq4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = hq4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        hq4 hq4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = hq4Var.f;
                hq4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (hq4Var.M) {
                    hq4Var.f.setY(f2 - r4.getHeight());
                    hq4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = hq4Var.f;
                hq4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                hq4Var.f.setX(f2 - r5.getWidth());
                hq4Var.g.setX(r5.getWidth() - i);
                hq4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = hq4Var.f;
                hq4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (hq4Var.M) {
                    hq4Var.f.setY(f2 - (r4.getHeight() - i));
                    hq4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = hq4Var.f;
                hq4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                hq4Var.f.setX(f2 - r5.getWidth());
                hq4Var.g.setX(r5.getWidth() - i2);
                hq4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ zp4(hq4 hq4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = hq4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
