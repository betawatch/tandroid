// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ dp4 e;

    public /* synthetic */ vo4(dp4 dp4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = dp4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        dp4 dp4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = dp4Var.f;
                dp4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (dp4Var.M) {
                    dp4Var.f.setY(f2 - r4.getHeight());
                    dp4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = dp4Var.f;
                dp4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                dp4Var.f.setX(f2 - r5.getWidth());
                dp4Var.g.setX(r5.getWidth() - i);
                dp4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = dp4Var.f;
                dp4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (dp4Var.M) {
                    dp4Var.f.setY(f2 - (r4.getHeight() - i));
                    dp4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = dp4Var.f;
                dp4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                dp4Var.f.setX(f2 - r5.getWidth());
                dp4Var.g.setX(r5.getWidth() - i2);
                dp4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ vo4(dp4 dp4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = dp4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
