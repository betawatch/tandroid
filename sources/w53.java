// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w53 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ a63 e;

    public /* synthetic */ w53(a63 a63Var, cs6 cs6Var, int i, int i2, byte b) {
        this.a = b;
        this.e = a63Var;
        this.b = cs6Var;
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
        cs6 cs6Var = this.b;
        a63 a63Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                a63Var.l(false);
                CropAreaView cropAreaView = a63Var.a;
                if (cs6Var != null) {
                    float f5 = cs6Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        z53 z53Var = a63Var.N;
                        if (z53Var != null) {
                            z53Var.b0(true);
                        }
                    }
                    a63Var.setFreeform(cs6Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = cs6Var.k;
                    if (i3 == 90 || i3 == 270) {
                        aspectRatio = 1.0f / aspectRatio;
                        y53 y53Var = a63Var.M;
                        f = y53Var.b;
                        f2 = y53Var.a;
                        i2 = i;
                        i = i2;
                    } else {
                        y53 y53Var2 = a63Var.M;
                        f = y53Var2.a;
                        f2 = y53Var2.b;
                    }
                    if (!a63Var.y || cropAreaView.getLockAspectRatio() <= 0.0f) {
                        cropAreaView.e(a63Var.getCurrentWidth(), a63Var.getCurrentHeight(), (((float) i3) + a63Var.M.g) % 180.0f != 0.0f, a63Var.y);
                    } else {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    }
                    a63Var.M.d(i3);
                    cropAreaView.setActualRect((aspectRatio * cs6Var.e) / cs6Var.f);
                    y53 y53Var3 = a63Var.M;
                    y53Var3.j = cs6Var.l;
                    y53Var3.e(cs6Var.d);
                    y53 y53Var4 = a63Var.M;
                    float f6 = cs6Var.a * i;
                    float f7 = y53Var4.f;
                    y53Var4.g(f6 * f7, cs6Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    y53 y53Var5 = a63Var.M;
                    y53Var5.f(cs6Var.c * (max / y53Var5.f), 0.0f, 0.0f);
                    a63Var.r(false);
                    z53 z53Var2 = a63Var.N;
                    if (z53Var2 != null) {
                        z53Var2.r0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
            default:
                a63Var.l(false);
                CropAreaView cropAreaView2 = a63Var.a;
                if (cs6Var != null) {
                    float f8 = cs6Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        z53 z53Var3 = a63Var.N;
                        if (z53Var3 != null) {
                            z53Var3.b0(true);
                        }
                    }
                    a63Var.setFreeform(cs6Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = cs6Var.k;
                    if (i4 == 90 || i4 == 270) {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        y53 y53Var6 = a63Var.M;
                        f3 = y53Var6.b;
                        f4 = y53Var6.a;
                        i2 = i;
                        i = i2;
                    } else {
                        y53 y53Var7 = a63Var.M;
                        f3 = y53Var7.a;
                        f4 = y53Var7.b;
                    }
                    if (!a63Var.y || cropAreaView2.getLockAspectRatio() <= 0.0f) {
                        cropAreaView2.e(a63Var.getCurrentWidth(), a63Var.getCurrentHeight(), (((float) i4) + a63Var.M.g) % 180.0f != 0.0f, a63Var.y);
                    } else {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    }
                    a63Var.M.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * cs6Var.e) / cs6Var.f);
                    y53 y53Var8 = a63Var.M;
                    y53Var8.j = cs6Var.l;
                    y53Var8.e(cs6Var.d);
                    y53 y53Var9 = a63Var.M;
                    float f9 = cs6Var.a * i;
                    float f10 = y53Var9.f;
                    y53Var9.g(f9 * f10, cs6Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    y53 y53Var10 = a63Var.M;
                    y53Var10.f(cs6Var.c * (max2 / y53Var10.f), 0.0f, 0.0f);
                    a63Var.r(false);
                    z53 z53Var4 = a63Var.N;
                    if (z53Var4 != null) {
                        z53Var4.r0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                break;
        }
        return false;
    }
}
