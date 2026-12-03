// default package

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wo4 extends Animation {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ dp4 e;

    public /* synthetic */ wo4(dp4 dp4Var, float f, float f2, int i, byte b) {
        this.a = b;
        this.e = dp4Var;
        this.b = f;
        this.c = f2;
        this.d = i;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.a;
        int i = this.d;
        dp4 dp4Var = this.e;
        float f2 = this.c;
        float f3 = this.b;
        switch (b) {
            case 0:
                float z = en4.z(f2, f3, f, f3);
                dp4Var.getClass();
                dp4Var.i.setX(z + (dp4Var.f.getWidth() - i));
                float f4 = 1.0f - f;
                dp4Var.l.setAlpha(f4);
                dp4Var.j.setAlpha(f4);
                break;
            default:
                float z2 = en4.z(f2, f3, f, f3);
                dp4Var.getClass();
                dp4Var.i.setX(z2 + (dp4Var.f.getWidth() - i));
                dp4Var.l.setAlpha(f);
                dp4Var.j.setAlpha(f);
                break;
        }
    }
}
