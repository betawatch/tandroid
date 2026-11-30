// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ym4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ float d;
    public final /* synthetic */ gn4 e;

    public /* synthetic */ ym4(gn4 gn4Var, int i, int i2, float f, byte b) {
        this.a = b;
        this.e = gn4Var;
        this.b = i;
        this.c = i2;
        this.d = f;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        float f2 = this.d;
        gn4 gn4Var = this.e;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                int i3 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout = gn4Var.f;
                gn4.l(relativeLayout, relativeLayout.getLayoutParams().width, i + i3);
                if (gn4Var.M) {
                    gn4Var.f.setY(f2 - r4.getHeight());
                    gn4Var.g();
                    break;
                }
                break;
            case 1:
                RelativeLayout relativeLayout2 = gn4Var.f;
                gn4.l(relativeLayout2, ((int) (f * (i2 - i))) + i, relativeLayout2.getLayoutParams().height);
                gn4Var.f.setX(f2 - r5.getWidth());
                gn4Var.g.setX(r5.getWidth() - i);
                gn4Var.h.setX(r5.getWidth() - i2);
                break;
            case 2:
                int i4 = (int) (f * (i2 - i));
                RelativeLayout relativeLayout3 = gn4Var.f;
                gn4.l(relativeLayout3, relativeLayout3.getLayoutParams().width, i4 + i);
                if (gn4Var.M) {
                    gn4Var.f.setY(f2 - (r4.getHeight() - i));
                    gn4Var.g();
                    break;
                }
                break;
            default:
                RelativeLayout relativeLayout4 = gn4Var.f;
                gn4.l(relativeLayout4, ((int) (f * (i2 - i))) + i, relativeLayout4.getLayoutParams().height);
                gn4Var.f.setX(f2 - r5.getWidth());
                gn4Var.g.setX(r5.getWidth() - i2);
                gn4Var.h.setX(r5.getWidth() - i);
                break;
        }
    }

    public /* synthetic */ ym4(gn4 gn4Var, int i, int i2, float f, float f2, byte b) {
        this.a = b;
        this.e = gn4Var;
        this.b = i;
        this.c = i2;
        this.d = f2;
    }
}
