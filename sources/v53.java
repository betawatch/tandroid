// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class v53 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        gp4 gp4Var = (gp4) this.b;
        WindowManager.LayoutParams layoutParams = gp4Var.f;
        int i = (int) (gp4Var.i() * gp4Var.C);
        layoutParams.width = i;
        gp4Var.A = i;
        km8 km8Var = gp4Var.b;
        int Z = km8Var.Z();
        int x0 = km8Var.x0();
        float f = (Z <= 0 || x0 <= 0) ? 0.5625f : x0 / Z;
        int j = (int) (((int) (gp4.j(f) * f)) * gp4Var.C);
        layoutParams.height = j;
        gp4Var.B = j;
        gp4Var.v();
        gp4Var.a.b.d();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                k63 k63Var = ((w53) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = k63Var.a;
                ImageView imageView = k63Var.b;
                if (k63Var.G) {
                    return true;
                }
                float f = k63Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                k63Var.M.f(scaleFactor, k63Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), k63Var.M.a() * (bh4.x((imageView.getHeight() - k63Var.E) - (!k63Var.r ? bm.m : 0), k63Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                k63Var.r(false);
                return true;
            default:
                gp4 gp4Var = (gp4) obj;
                gp4Var.C = r2f.a(scaleGestureDetector.getScaleFactor() * gp4Var.C, 0.75f, gp4Var.D);
                gp4Var.A = (int) (gp4Var.i() * gp4Var.C);
                km8 km8Var = gp4Var.b;
                int Z = km8Var.Z();
                int x0 = km8Var.x0();
                float f2 = (Z <= 0 || x0 <= 0) ? 0.5625f : x0 / Z;
                gp4Var.B = (int) (((int) (gp4.j(f2) * f2)) * gp4Var.C);
                bm.f3(new ok4(this, (byte) 6));
                float n = scaleGestureDetector.getFocusX() >= ((float) bm.q.x) / 2.0f ? (r0 - gp4Var.A) - gp4.n() : gp4.n();
                fya fyaVar = gp4Var.G;
                if (fyaVar.f) {
                    fyaVar.m.i = n;
                } else {
                    fyaVar.b = gp4Var.E;
                    fyaVar.c = true;
                    fyaVar.m.i = n;
                }
                fyaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = gp4Var.B;
                float e = gp4.e(focusY2 - (f3 / 2.0f), f3);
                fya fyaVar2 = gp4Var.H;
                if (fyaVar2.f) {
                    fyaVar2.m.i = e;
                } else {
                    fyaVar2.b = gp4Var.F;
                    fyaVar2.c = true;
                    fyaVar2.m.i = e;
                }
                fyaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                gp4 gp4Var = (gp4) this.b;
                WindowManager.LayoutParams layoutParams = gp4Var.f;
                km8 km8Var = gp4Var.b;
                if (gp4Var.u) {
                    gp4Var.u = false;
                    gp4Var.R = false;
                    km8Var.Y();
                    bm.r(gp4Var.T);
                }
                gp4Var.v = true;
                layoutParams.width = (int) (gp4Var.i() * gp4Var.D);
                int Z = km8Var.Z();
                int x0 = km8Var.x0();
                float f = (Z <= 0 || x0 <= 0) ? 0.5625f : x0 / Z;
                layoutParams.height = (int) (((int) (gp4.j(f) * f)) * gp4Var.D);
                gp4Var.v();
            case 0:
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                break;
            default:
                gp4 gp4Var = (gp4) this.b;
                tm4 P = tm4.P(gp4Var.d);
                ((SharedPreferences) P.b).edit().putFloat("scale_factor", gp4Var.C).apply();
                if (!gp4Var.G.f && !gp4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    bp4 bp4Var = new bp4(this, arrayList);
                    fya fyaVar = gp4Var.G;
                    if (fyaVar.f) {
                        fyaVar.a(bp4Var);
                    } else {
                        arrayList.add(fyaVar);
                    }
                    fya fyaVar2 = gp4Var.H;
                    if (!fyaVar2.f) {
                        arrayList.add(fyaVar2);
                        break;
                    } else {
                        fyaVar2.a(bp4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
