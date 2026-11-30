// default package

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class x33 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        zm4 zm4Var = (zm4) this.b;
        WindowManager.LayoutParams layoutParams = zm4Var.f;
        int i = (int) (zm4Var.i() * zm4Var.C);
        layoutParams.width = i;
        zm4Var.A = i;
        th8 th8Var = zm4Var.b;
        int T = th8Var.T();
        int o0 = th8Var.o0();
        float f = (T <= 0 || o0 <= 0) ? 0.5625f : o0 / T;
        int j = (int) (((int) (zm4.j(f) * f)) * zm4Var.C);
        layoutParams.height = j;
        zm4Var.B = j;
        zm4Var.v();
        zm4Var.a.b.d();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        byte b = this.a;
        Object obj = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                m43 m43Var = ((y33) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = m43Var.a;
                ImageView imageView = m43Var.b;
                if (m43Var.G) {
                    return true;
                }
                float f = m43Var.M.e;
                if (f * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f;
                }
                m43Var.M.f(scaleFactor, m43Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), m43Var.M.a() * (se4.y((imageView.getHeight() - m43Var.E) - (!m43Var.r ? hl.m : 0), m43Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                m43Var.r(false);
                return true;
            default:
                zm4 zm4Var = (zm4) obj;
                zm4Var.C = xxe.a(scaleGestureDetector.getScaleFactor() * zm4Var.C, 0.75f, zm4Var.D);
                zm4Var.A = (int) (zm4Var.i() * zm4Var.C);
                th8 th8Var = zm4Var.b;
                int T = th8Var.T();
                int o0 = th8Var.o0();
                float f2 = (T <= 0 || o0 <= 0) ? 0.5625f : o0 / T;
                zm4Var.B = (int) (((int) (zm4.j(f2) * f2)) * zm4Var.C);
                hl.d3(new qm4(this, b2));
                float n = scaleGestureDetector.getFocusX() >= ((float) hl.q.x) / 2.0f ? (r0 - zm4Var.A) - zm4.n() : zm4.n();
                pta ptaVar = zm4Var.G;
                if (ptaVar.f) {
                    ptaVar.m.i = n;
                } else {
                    ptaVar.b = zm4Var.E;
                    ptaVar.c = true;
                    ptaVar.m.i = n;
                }
                ptaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = zm4Var.B;
                float e = zm4.e(focusY2 - (f3 / 2.0f), f3);
                pta ptaVar2 = zm4Var.H;
                if (ptaVar2.f) {
                    ptaVar2.m.i = e;
                } else {
                    ptaVar2.b = zm4Var.F;
                    ptaVar2.c = true;
                    ptaVar2.m.i = e;
                }
                ptaVar2.h();
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            default:
                zm4 zm4Var = (zm4) this.b;
                WindowManager.LayoutParams layoutParams = zm4Var.f;
                th8 th8Var = zm4Var.b;
                if (zm4Var.u) {
                    zm4Var.u = false;
                    zm4Var.R = false;
                    th8Var.S();
                    hl.r(zm4Var.T);
                }
                zm4Var.v = true;
                layoutParams.width = (int) (zm4Var.i() * zm4Var.D);
                int T = th8Var.T();
                int o0 = th8Var.o0();
                float f = (T <= 0 || o0 <= 0) ? 0.5625f : o0 / T;
                layoutParams.height = (int) (((int) (zm4.j(f) * f)) * zm4Var.D);
                zm4Var.v();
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
                zm4 zm4Var = (zm4) this.b;
                zh4 K = zh4.K(zm4Var.d);
                ((SharedPreferences) K.b).edit().putFloat("scale_factor", zm4Var.C).apply();
                if (!zm4Var.G.f && !zm4Var.H.f) {
                    b();
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    um4 um4Var = new um4(this, arrayList);
                    pta ptaVar = zm4Var.G;
                    if (ptaVar.f) {
                        ptaVar.a(um4Var);
                    } else {
                        arrayList.add(ptaVar);
                    }
                    pta ptaVar2 = zm4Var.H;
                    if (!ptaVar2.f) {
                        arrayList.add(ptaVar2);
                        break;
                    } else {
                        ptaVar2.a(um4Var);
                        break;
                    }
                }
                break;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
