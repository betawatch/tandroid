// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x53 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ b63 e;

    public /* synthetic */ x53(b63 b63Var, es6 es6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = b63Var;
        this.b = es6Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        float f;
        float f2;
        float f3;
        float f4;
        byte b = this.a;
        es6 es6Var = this.b;
        b63 b63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                b63Var.l(false);
                CropAreaView cropAreaView = b63Var.a;
                if (es6Var != null) {
                    float f5 = es6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        a63 a63Var = b63Var.N;
                        if (a63Var != null) {
                            a63Var.b0(true);
                        }
                    }
                    b63Var.setFreeform(es6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = es6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        z53 z53Var = b63Var.M;
                        f = z53Var.b;
                        f2 = z53Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        z53 z53Var2 = b63Var.M;
                        f = z53Var2.a;
                        f2 = z53Var2.b;
                    }
                    if (!b63Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(b63Var.getCurrentWidth(), b63Var.getCurrentHeight(), (((float) i3) + b63Var.M.g) % 180.0f != 0.0f, b63Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    b63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * es6Var.e) / es6Var.f);
                    z53 z53Var3 = b63Var.M;
                    z53Var3.j = es6Var.l;
                    z53Var3.e(es6Var.d);
                    z53 z53Var4 = b63Var.M;
                    float f6 = es6Var.a * i;
                    float f7 = z53Var4.f;
                    z53Var4.g(f6 * f7, es6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    z53 z53Var5 = b63Var.M;
                    z53Var5.f(es6Var.c * (max / z53Var5.f), 0.0f, 0.0f);
                    b63Var.r(false);
                    a63 a63Var2 = b63Var.N;
                    if (a63Var2 != null) {
                        a63Var2.r0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                b63Var.l(false);
                CropAreaView cropAreaView2 = b63Var.a;
                if (es6Var != null) {
                    float f8 = es6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        a63 a63Var3 = b63Var.N;
                        if (a63Var3 != null) {
                            a63Var3.b0(true);
                        }
                    }
                    b63Var.setFreeform(es6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = es6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        z53 z53Var6 = b63Var.M;
                        f3 = z53Var6.b;
                        f4 = z53Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        z53 z53Var7 = b63Var.M;
                        f3 = z53Var7.a;
                        f4 = z53Var7.b;
                    }
                    if (!b63Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(b63Var.getCurrentWidth(), b63Var.getCurrentHeight(), (((float) i4) + b63Var.M.g) % 180.0f != 0.0f, b63Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    b63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * es6Var.e) / es6Var.f);
                    z53 z53Var8 = b63Var.M;
                    z53Var8.j = es6Var.l;
                    z53Var8.e(es6Var.d);
                    z53 z53Var9 = b63Var.M;
                    float f9 = es6Var.a * i;
                    float f10 = z53Var9.f;
                    z53Var9.g(f9 * f10, es6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    z53 z53Var10 = b63Var.M;
                    z53Var10.f(es6Var.c * (max2 / z53Var10.f), 0.0f, 0.0f);
                    b63Var.r(false);
                    a63 a63Var4 = b63Var.N;
                    if (a63Var4 != null) {
                        a63Var4.r0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
