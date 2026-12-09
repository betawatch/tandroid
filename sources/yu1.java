// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.l;
import org.telegram.ui.Components.r;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yu1 extends hva {
    public int T;
    public int U;
    public int V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public Paint d0;
    public int e0;
    public final wu1 f0;
    public final wu1 g0;
    public final RectF h0;
    public float i0;
    public float j0;
    public long k0;
    public boolean l0;
    public ColorDrawable m0;
    public final /* synthetic */ kw1 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [wu1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [wu1] */
    public yu1(kw1 kw1Var, Context context, jq5 jq5Var) {
        super(context, jq5Var);
        this.n0 = kw1Var;
        final byte b = 0;
        this.T = 0;
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.f0 = new lo5(this) { // from class: wu1
            public final /* synthetic */ yu1 b;

            {
                this.b = this;
            }

            @Override // lo5
            public final void a(enb enbVar, RectF rectF) {
                byte b2 = b;
                enbVar.b = true;
            }

            @Override // lo5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        kw1 kw1Var2 = this.b.n0;
                        if (kw1Var2.A0.e1() && kw1Var2.A0.getOverScrollMode() != 2) {
                            kw1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            kw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = kw1Var2.A0.getChildCount();
                                hs1 hs1Var = kw1Var2.A0;
                                if (i >= childCount) {
                                    hs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = hs1Var.getChildAt(i);
                                    if (!kw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof vd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            vd2 vd2Var = (vd2) childAt;
                                            if (vd2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, vd2Var.V);
                                                vd2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            kw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (vd2Var.k2()) {
                                                canvas.save();
                                                canvas.translate(vd2Var.getX(), vd2Var.getY());
                                                vd2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof pm1;
                                            hs1 hs1Var2 = kw1Var2.A0;
                                            if (z) {
                                                hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((pm1) childAt).H(canvas);
                                                canvas.restore();
                                            } else {
                                                hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        yu1 yu1Var = this.b;
                        kw1 kw1Var3 = yu1Var.n0;
                        RectF rectF2 = yu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, yu1Var.getWidth(), yu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = kw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, nwb.l0(nwb.r1(f * 0.85f, kw1Var3.getThemedColor(nwb.d6))));
                            }
                            dm0.b(yu1Var.f0, canvas, rectF, kw1Var3.A0, yu1Var, i2);
                            cv cvVar = kw1Var3.a4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, yu1Var, i3);
                            }
                            ts1 ts1Var = kw1Var3.F1;
                            if (ts1Var != null && ts1Var.getVisibility() == 0) {
                                int childCount2 = kw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = kw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof sw1) && childAt2.getVisibility() == 0) {
                                        yu1 yu1Var2 = ((sw1) childAt2).a.m1;
                                        dm0.a(yu1Var2.g0, canvas, rectF, yu1Var2, yu1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.g0 = new lo5(this) { // from class: wu1
            public final /* synthetic */ yu1 b;

            {
                this.b = this;
            }

            @Override // lo5
            public final void a(enb enbVar, RectF rectF) {
                byte b22 = b2;
                enbVar.b = true;
            }

            @Override // lo5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        kw1 kw1Var2 = this.b.n0;
                        if (kw1Var2.A0.e1() && kw1Var2.A0.getOverScrollMode() != 2) {
                            kw1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            kw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = kw1Var2.A0.getChildCount();
                                hs1 hs1Var = kw1Var2.A0;
                                if (i >= childCount) {
                                    hs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = hs1Var.getChildAt(i);
                                    if (!kw1Var2.Xa(childAt, rectF)) {
                                        if (childAt instanceof vd2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            vd2 vd2Var = (vd2) childAt;
                                            if (vd2Var.K0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, vd2Var.V);
                                                vd2Var.L0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            kw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (vd2Var.k2()) {
                                                canvas.save();
                                                canvas.translate(vd2Var.getX(), vd2Var.getY());
                                                vd2Var.h1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof pm1;
                                            hs1 hs1Var2 = kw1Var2.A0;
                                            if (z) {
                                                hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((pm1) childAt).H(canvas);
                                                canvas.restore();
                                            } else {
                                                hs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        yu1 yu1Var = this.b;
                        kw1 kw1Var3 = yu1Var.n0;
                        RectF rectF2 = yu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, yu1Var.getWidth(), yu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = kw1Var3.Dd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, nwb.l0(nwb.r1(f * 0.85f, kw1Var3.getThemedColor(nwb.d6))));
                            }
                            dm0.b(yu1Var.f0, canvas, rectF, kw1Var3.A0, yu1Var, i2);
                            cv cvVar = kw1Var3.a4;
                            if (cvVar != null) {
                                dm0.b(cvVar, canvas, rectF, cvVar, yu1Var, i3);
                            }
                            ts1 ts1Var = kw1Var3.F1;
                            if (ts1Var != null && ts1Var.getVisibility() == 0) {
                                int childCount2 = kw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = kw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof sw1) && childAt2.getVisibility() == 0) {
                                        yu1 yu1Var2 = ((sw1) childAt2).a.m1;
                                        dm0.a(yu1Var2.g0, canvas, rectF, yu1Var2, yu1Var);
                                    }
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.h0 = new RectF();
        this.I = new xu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        kw1 kw1Var = this.n0;
        kw1Var.m1.setTranslationY(f);
        aVar = ((e) kw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        qt1 qt1Var = kw1Var.Vb;
        if (qt1Var != null) {
            qt1Var.setTranslationY(kw1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        yl5 yl5Var = kw1Var.L1;
        if (yl5Var != null) {
            yl5Var.setTranslationY(0.0f);
        }
        yl5 yl5Var2 = kw1Var.K1;
        if (yl5Var2 != null) {
            yl5Var2.setTranslationY(0.0f);
        }
        kw1Var.f1.setTranslationY(0.0f);
        kw1Var.R.setTranslationY(0.0f);
        kw1Var.V9 = 0.0f;
        kw1Var.W9 = 0.0f;
        kw1Var.m1.setBackgroundTranslation(0);
        r rVar = kw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        k91 k91Var = kw1Var.N2;
        if (k91Var != null) {
            fm0 fm0Var = (fm0) k91Var.b;
            fm0Var.u = 0.0f;
            fm0Var.d.invalidate();
        }
        kw1Var.setFragmentPanTranslationOffset(0);
        kw1Var.N7();
    }

    @Override // hva
    public final boolean H() {
        return false;
    }

    @Override // hva
    public final boolean I() {
        return false;
    }

    @Override // hva
    public final int J() {
        o51 o51Var = this.n0.Y1;
        if (o51Var == null || !o51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // hva
    public final void N(Drawable drawable) {
        kw1 kw1Var = this.n0;
        f4d f4dVar = kw1Var.Y;
        q45 c = f4dVar.c(drawable);
        float B = bm.B(f4dVar.b(c));
        float B2 = bm.B(f4dVar.a(c));
        kw1Var.Bc = B <= 0.721f;
        kw1Var.Cc = B2 <= 0.9f;
        kw1Var.N.a = c;
        v45 v45Var = kw1Var.J;
        if (v45Var != null) {
            Iterator it = v45Var.w.iterator();
            while (it.hasNext()) {
                om0 om0Var = ((qm0) it.next()).j0;
                if (om0Var != null) {
                    om0Var.h = true;
                }
            }
        }
        v45 v45Var2 = kw1Var.K;
        if (v45Var2 != null) {
            Iterator it2 = v45Var2.w.iterator();
            while (it2.hasNext()) {
                om0 om0Var2 = ((qm0) it2.next()).j0;
                if (om0Var2 != null) {
                    om0Var2.h = true;
                }
            }
        }
        t02 t02Var = kw1Var.Z;
        if (t02Var != null) {
            t02Var.setOverlayColor(kw1Var.T7() ? kw1Var.getThemedColor(nwb.va) : 0);
            kw1Var.Z.invalidate();
        }
        yb2 yb2Var = kw1Var.U;
        if (yb2Var != null) {
            yb2Var.invalidate();
        }
        kw1Var.m1.invalidate();
        Iterator it3 = kw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        kw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, vd2 vd2Var, int i) {
        int save = canvas.save();
        kw1 kw1Var = this.n0;
        float x = vd2Var.getX() + kw1Var.A0.getLeft();
        float y = vd2Var.getY() + kw1Var.A0.getY() + vd2Var.getPaddingTop();
        float alpha = vd2Var.a() ? vd2Var.getAlpha() : 1.0f;
        canvas.clipRect(kw1Var.A0.getLeft(), f, kw1Var.A0.getRight(), ((((kw1Var.A0.getY() + kw1Var.A0.getMeasuredHeight()) - kw1Var.ab) - kw1Var.w.e()) - kw1Var.xd) - bm.M(9.0f));
        canvas.translate(x, y);
        vd2Var.setInvalidatesParent(true);
        if (i == 0) {
            vd2Var.z1(alpha, canvas, true);
        } else if (i == 1) {
            vd2Var.g1(canvas, alpha);
        } else if (i == 2) {
            vd2Var.P0(alpha, canvas, vd2Var.getCurrentPosition() != null && (vd2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = vd2Var.getCurrentPosition() != null && (vd2Var.getCurrentPosition().l & 1) == 0;
            vd2Var.U0(canvas, alpha);
            if (!z) {
                vd2Var.p1(canvas, alpha, null);
            }
        } else if (i == 4 && ((vd2Var.getCurrentPosition() == null || (vd2Var.getCurrentPosition().l & 1) != 0) && kw1Var.e9 != null)) {
            float f2 = (kw1Var.Z8 * kw1Var.c9) / 0.2f;
            canvas.save();
            vd2Var.t1(canvas, kw1Var.e9, f2, kw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            vd2Var.u1(this, canvas, kw1Var.f9, kw1Var.e9, f2);
            canvas.restore();
        }
        vd2Var.setInvalidatesParent(false);
        canvas.restoreToCount(save);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x007f, code lost:
    
        if (r11 != r0.d1) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00a2, code lost:
    
        if (r11 != r0.A0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r11 != r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r11 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(Canvas canvas, View view, long j) {
        k91 k91Var;
        a aVar;
        pa7 pa7Var;
        boolean z;
        boolean z2;
        bt1 bt1Var;
        pa7 pa7Var2;
        r rVar;
        a aVar2;
        a aVar3;
        kw1 kw1Var = this.n0;
        boolean z3 = false;
        if ((kw1Var.b9 == null && kw1Var.la.a.size() <= 0) || (view != kw1Var.y1 && view != kw1Var.m3 && view != kw1Var.n3 && view != kw1Var.L9 && view != kw1Var.wa && view != kw1Var.t2 && view != null && view != kw1Var.N3 && view != kw1Var.O3)) {
            if ((view != kw1Var.N3 || !PhotoViewer.r0().V0()) && (!kw1Var.ra || view != kw1Var.A0)) {
                if (kw1Var.Ja) {
                    aVar3 = ((e) kw1Var).actionBar;
                }
                if (view != kw1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (k91Var = kw1Var.N2) != null && k91Var.a() && kw1Var.N2.getTag() != null) {
                            aVar = ((e) kw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        pa7Var = MediaController.z().v0;
                        if (pa7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == kw1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) kw1Var).actionBar;
                    } else {
                        if (view != kw1Var.A0) {
                            if (view != kw1Var.U) {
                            }
                        }
                        pa7Var = MediaController.z().v0;
                        if (pa7Var == null && pa7Var.T == 0) {
                            z = pa7Var.h4();
                            if (z || pa7.L4(pa7Var.k)) {
                                z2 = true;
                                if (view == kw1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-kw1Var.ma) - (kw1Var.ta != 0.0f ? (kw1Var.A0.getMeasuredHeight() - kw1Var.ma) * kw1Var.ta : 0.0f));
                                    if (pa7Var != null && pa7Var.D == 5) {
                                        if (nwb.k3 != null && kw1Var.M8.d) {
                                            int x = ((int) view.getX()) - bm.M(3.0f);
                                            int y = ((int) view.getY()) - bm.M(2.0f);
                                            canvas.save();
                                            canvas.scale(kw1Var.K8.getScaleX(), kw1Var.K8.getScaleY(), view.getX(), view.getY());
                                            nwb.k3.setAlpha(dv7.d4);
                                            nwb.k3.setBounds(x, y, bm.M(6.0f) + bm.e3(kw1Var.e8(), kw1Var.T7()) + x, bm.M(6.0f) + bm.e3(kw1Var.e8(), kw1Var.T7()) + y);
                                            nwb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-bm.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == kw1Var.U && (rVar = kw1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, kw1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == kw1Var.A0 && pa7Var.D != 5 && (bt1Var = kw1Var.K8) != null && bt1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-kw1Var.ma) - (kw1Var.ta != 0.0f ? (kw1Var.A0.getMeasuredHeight() - kw1Var.ma) * kw1Var.ta : 0.0f)) + kw1Var.na);
                                    super.drawChild(canvas, kw1Var.K8, j);
                                    if (kw1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(kw1Var.L8.getX(), kw1Var.A0.getY() + kw1Var.L8.getTop());
                                        vd2 vd2Var = kw1Var.L8;
                                        if (z) {
                                            vd2Var.s1(canvas);
                                            invalidate();
                                            kw1Var.L8.invalidate();
                                        } else {
                                            vd2Var.i1(canvas);
                                            vd2 vd2Var2 = kw1Var.L8;
                                            if (!vd2Var2.V9 && ((pa7Var2 = vd2Var2.S5) == null || pa7Var2.D != 27)) {
                                                vd2Var2.z1(vd2Var2.getAlpha(), canvas, true);
                                            }
                                        }
                                        canvas.restore();
                                    }
                                    canvas.restore();
                                }
                            }
                        } else {
                            z = false;
                        }
                        z2 = false;
                        if (view == kw1Var.K8) {
                        }
                    }
                }
            }
            return true;
        }
        return z3;
    }

    public final boolean U(View view) {
        if (view == this.M) {
            return true;
        }
        kw1 kw1Var = this.n0;
        return view == kw1Var.N2 || view == kw1Var.F1 || view == kw1Var.L9 || view == kw1Var.Z || view == kw1Var.Z3 || view == kw1Var.n0 || (view instanceof gua);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        kw1 kw1Var = this.n0;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var == null || view != ys1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            t02 t02Var = kw1Var.Z;
            int indexOfChild = t02Var != null ? indexOfChild(t02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ys1 ys1Var2 = kw1Var.a0;
        if (ys1Var2 != null && view == ys1Var2.n0) {
            iq0 iq0Var = (iq0) view;
            iq0Var.setBackgroundDrawable(kw1Var.L.c(iq0Var.c, kw1Var.E, false));
        }
        ys1 ys1Var3 = kw1Var.a0;
        if (ys1Var3 == null || view != (lVar = ys1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(kw1Var.L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x06aa, code lost:
    
        if (r0.getTransitionParams().x0 != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x06ef, code lost:
    
        if ((r6 & 1) != 0) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x06b7, code lost:
    
        if (r6.c != 0) goto L242;
     */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0801 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x054c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        float f;
        float f2;
        Canvas canvas3;
        yu1 yu1Var;
        float f3;
        int i2;
        int i3;
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        float f4;
        ArrayList arrayList4;
        float f5;
        pm1 pm1Var;
        ka7 ka7Var;
        vd2 vd2Var;
        ha7 ha7Var;
        ka7 ka7Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        vd2 vd2Var2;
        ArrayList arrayList6;
        zy zyVar;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        qs1 qs1Var;
        float f8;
        float f9;
        ys1 ys1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        ha7 ha7Var2;
        Integer num;
        float f16;
        yu1 yu1Var2;
        cd9 cd9Var;
        pm1 pm1Var2;
        float f17;
        iwb iwbVar;
        float f18;
        pm1 pm1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        cz1 cz1Var;
        vd2 vd2Var3;
        boolean z3;
        int i6;
        a aVar6;
        float f21;
        a aVar7;
        int i7;
        a aVar8;
        a aVar9;
        boolean z4;
        a aVar10;
        js1 js1Var;
        yu1 yu1Var3 = this;
        kw1 kw1Var = yu1Var3.n0;
        zy zyVar2 = kw1Var.w;
        ArrayList arrayList7 = kw1Var.F6;
        kw1Var.a0.U2();
        kw1Var.Sc();
        if (kw1Var.Qa || ((js1Var = kw1Var.B0) != null && js1Var.k())) {
            kw1Var.Qa = false;
            kw1Var.ed();
        }
        kw1Var.xd(false, false);
        kw1Var.gd();
        yl5 yl5Var = kw1Var.v2;
        if (yl5Var != null && yl5Var.W) {
            yl5Var.z();
        }
        yl5 yl5Var2 = kw1Var.x2;
        if (yl5Var2 != null && yl5Var2.W) {
            yl5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (kw1Var.Ja) {
            aVar10 = ((e) kw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), yu1Var3.getMeasuredWidth(), yu1Var3.getMeasuredHeight(), (int) (kw1Var.Ka * 255.0f), 31);
            float f24 = (kw1Var.Ka * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, yu1Var3.getMeasuredWidth() / 2.0f, yu1Var3.getMeasuredHeight() / 2.0f);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        int i8 = i;
        super.dispatchDraw(canvas);
        int size = arrayList7.size();
        int i9 = 0;
        while (true) {
            f = 1.0f;
            f2 = 0.0f;
            if (i9 >= size) {
                break;
            }
            vd2 vd2Var4 = (vd2) arrayList7.get(i9);
            la7 la7Var = vd2Var4.getMessageObject().N1;
            if (la7Var != null) {
                canvas2.save();
                aVar7 = ((e) kw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) kw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) kw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    kt1 kt1Var = kw1Var.D1;
                    int currentHeight = measuredHeight + (kt1Var != null ? kt1Var.getCurrentHeight() : 0);
                    vs1 vs1Var = kw1Var.E1;
                    int currentHeight2 = currentHeight + (vs1Var != null ? vs1Var.getCurrentHeight() : 0);
                    z4 = ((e) kw1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? bm.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + kw1Var.S9, yu1Var3.getWidth(), yu1Var3.getHeight());
                ImageReceiver photoImage = vd2Var4.getPhotoImage();
                vd2Var4.getLocationInWindow(bm.R);
                int topViewEnterProgress = (int) ((kw1Var.a0.getTopViewEnterProgress() * bm.M(48.0f)) + ((int) j07.B(1.0f, la7Var.g, vd2Var4.getTranslationY(), r8[1])));
                boolean z5 = la7Var.h;
                float f25 = la7Var.e;
                float f26 = la7Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, bm.U1(f26, f27, la7Var.g));
                } else {
                    canvas2.translate(f25, bm.U1(f26, photoImage.s() + f27, la7Var.g));
                }
                float f28 = la7Var.d;
                canvas2.scale(f28, f28);
                if (!la7Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                vd2Var4.setTimeAlpha(la7Var.f);
                vd2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (kw1Var.e9 == null || kw1Var.b9 == null) {
            if (kw1Var.V8 != null) {
                kw1Var.W8.reset();
                float measuredWidth = yu1Var3.getMeasuredWidth() / kw1Var.T8.getWidth();
                kw1Var.W8.postScale(measuredWidth, measuredWidth);
                kw1Var.U8.setLocalMatrix(kw1Var.W8);
                kw1Var.V8.setAlpha((int) (kw1Var.d9 * 255.0f));
                if (kw1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, yu1Var3.getMeasuredWidth(), yu1Var3.getMeasuredHeight(), kw1Var.V8);
                }
            } else {
                kw1Var.X8.setAlpha((int) (kw1Var.Z8 * 255.0f * (kw1Var.b9 != null ? kw1Var.c9 : 1.0f)));
                if (kw1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, yu1Var3.getMeasuredWidth(), yu1Var3.getMeasuredHeight(), kw1Var.X8);
                }
            }
        }
        if (kw1Var.e9 != null && kw1Var.g9) {
            yu1Var3.invalidate();
        }
        View view4 = kw1Var.b9;
        if (view4 != null) {
            if (view4 == kw1Var.y1) {
                float f30 = kw1Var.c9;
                if (f30 < 1.0f) {
                    kw1Var.X8.setAlpha((int) ((1.0f - f30) * kw1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, yu1Var3.getMeasuredWidth(), yu1Var3.getMeasuredHeight(), kw1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                yu1Var = yu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (kw1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(kw1Var.b9.getLeft(), kw1Var.b9.getTop(), kw1Var.b9.getRight(), kw1Var.b9.getBottom(), (int) (kw1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(kw1Var.b9.getLeft(), kw1Var.b9.getTop());
                View view5 = kw1Var.b9;
                aVar6 = ((e) kw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(kw1Var.b9.getX() - kw1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = kw1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = kw1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, kw1Var.Y8);
                }
                kw1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = kw1Var.c9;
                if (f31 < 1.0f) {
                    kw1Var.X8.setAlpha((int) ((1.0f - f31) * kw1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, yu1Var3.getMeasuredWidth(), yu1Var3.getMeasuredHeight(), kw1Var.X8);
                }
                yu1Var = yu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((kw1Var.A0.getY() + kw1Var.R9) - kw1Var.T9) - bm.M(4.0f);
                View view6 = kw1Var.b9;
                ka7 currentMessagesGroup = view6 instanceof vd2 ? ((vd2) view6).getCurrentMessagesGroup() : null;
                int childCount = kw1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = yu1Var3.b0;
                    float f32 = f22;
                    arrayList2 = yu1Var3.a0;
                    arrayList3 = yu1Var3.W;
                    f4 = f2;
                    arrayList4 = yu1Var3.c0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = kw1Var.A0.getChildAt(i10);
                    if (childAt instanceof vd2) {
                        vd2Var = (vd2) childAt;
                        ka7Var = vd2Var.getCurrentMessagesGroup();
                        ha7Var = vd2Var.getCurrentPosition();
                        pm1Var = null;
                    } else {
                        pm1Var = childAt instanceof pm1 ? (pm1) childAt : null;
                        ka7Var = null;
                        vd2Var = null;
                        ha7Var = null;
                    }
                    float f33 = y;
                    if ((childAt == kw1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == ka7Var)) && childAt.getAlpha() != f4) {
                        if (z6 || vd2Var == null || currentMessagesGroup == null) {
                            ka7Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            vd2Var2 = vd2Var;
                            arrayList6 = arrayList4;
                            zyVar = zyVar2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            ja7 ja7Var = currentMessagesGroup.m;
                            ka7Var2 = currentMessagesGroup;
                            vd2 vd2Var5 = ja7Var.m;
                            i4 = childCount;
                            if (vd2Var5 != null) {
                                float T1 = vd2Var5.T1(true);
                                float f34 = ja7Var.a + T1 + ja7Var.e;
                                float f35 = ja7Var.b + ja7Var.f;
                                float f36 = ja7Var.c + T1 + ja7Var.g;
                                float f37 = f35;
                                float f38 = ja7Var.d + ja7Var.h;
                                if (!ja7Var.j) {
                                    f37 = ja7Var.m.getTranslationY() + f37;
                                    f38 = ja7Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (kw1Var.R9 - ((float) kw1Var.T9)) - ((float) bm.M(20.0f)) ? (kw1Var.R9 - kw1Var.T9) - bm.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (bm.M(20.0f) + kw1Var.A0.getMeasuredHeight())) ? bm.M(20.0f) + kw1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        vd2Var3 = vd2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    pa7 pa7Var = (pa7) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (kw1Var.o6[pa7.B0(pa7Var.k) == kw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(pa7Var.f1()) < 0) {
                                        vd2Var3 = vd2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - zyVar2.e()) - kw1Var.xd) - bm.M(9.0f);
                                qs1 qs1Var2 = kw1Var.X1;
                                float d = measuredHeight3 - (qs1Var2 != null ? qs1Var2.d() : f4);
                                qs1 qs1Var3 = kw1Var.X1;
                                canvas3.clipRect(f4, f33 + (qs1Var3 != null ? qs1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, kw1Var.A0.getY());
                                boolean z7 = ja7Var.k;
                                boolean z8 = ja7Var.l;
                                arrayList6 = arrayList4;
                                zyVar = zyVar2;
                                vd2Var2 = vd2Var3;
                                z = true;
                                f6 = 1.0f;
                                ja7Var.m.J0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (vd2Var2 != null && vd2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = kw1Var.A0.getLeft();
                                float right = kw1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - zyVar.e()) - kw1Var.xd) - kw1Var.t7(t9c.c)) - bm.M(f7);
                                qs1Var = kw1Var.X1;
                                if (qs1Var == null) {
                                    float max = Math.max(0.0f, qs1Var.e());
                                    f9 = Math.max(0.0f, kw1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ys1Var = kw1Var.a0;
                                if (ys1Var != null && (cz1Var = ys1Var.n0) != null) {
                                    f9 = Math.max(f9, !cz1Var.f ? 0.0f : Math.max(0.0f, cz1Var.getMeasuredHeight() - (cz1Var.c.getTranslationY() + cz1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (vd2Var2 != null || !vd2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + kw1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + kw1Var.A0.getY());
                                    right = Math.min(right, view.getX() + kw1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + kw1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, kw1Var.n7());
                                if (f11 >= f10) {
                                    if (view.getAlpha() != f6) {
                                        canvas4 = canvas;
                                        canvas4.saveLayerAlpha(max2, f11, f41, f10, (int) (view.getAlpha() * 255.0f), 31);
                                        f12 = f11;
                                        f13 = f10;
                                        f14 = max2;
                                        f15 = f41;
                                    } else {
                                        canvas4 = canvas;
                                        f12 = f11;
                                        f13 = f10;
                                        f14 = max2;
                                        f15 = f41;
                                        canvas4.save();
                                    }
                                    if (vd2Var2 != null) {
                                        vd2Var2.setInvalidatesParent(z);
                                        vd2Var2.setScrimReaction(kw1Var.e9);
                                    } else if (pm1Var != null) {
                                        pm1Var.setInvalidatesParent(z);
                                        pm1Var.setScrimReaction(kw1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + kw1Var.A0.getLeft(), view.getY() + kw1Var.A0.getY());
                                    if (vd2Var2 != null && ka7Var2 == null && vd2Var2.K0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, vd2Var2.getPaddingTop());
                                        vd2Var2.L0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (vd2Var2 != null && ka7Var2 == null) {
                                        vd2Var2.a1(canvas4, kw1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (vd2Var2 != null && vd2Var2.k2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, vd2Var2.getPaddingTop());
                                        vd2Var2.h1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (pm1Var != null) {
                                        pm1Var.H(canvas4);
                                    }
                                    canvas4.restore();
                                    if (vd2Var2 != null) {
                                        vd2Var2.setInvalidatesParent(false);
                                        vd2Var2.setScrimReaction(null);
                                    } else if (pm1Var != null) {
                                        pm1Var.setInvalidatesParent(false);
                                        pm1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                ha7Var2 = ha7Var;
                                if (ha7Var2 != null) {
                                    if (vd2Var2 != null) {
                                    }
                                    num = kw1Var.e9;
                                    if (num == null && vd2Var2 != null && ka7Var2 == null) {
                                        if (kw1Var.V8 != null) {
                                            kw1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / kw1Var.T8.getWidth();
                                            kw1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            kw1Var.U8.setLocalMatrix(kw1Var.W8);
                                            kw1Var.V8.setAlpha((int) (kw1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), kw1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            kw1Var.X8.setAlpha((int) (kw1Var.Z8 * 255.0f * kw1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), kw1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (kw1Var.Z8 * kw1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * kw1Var.c9;
                                            if (alpha < f6) {
                                                int i14 = (int) (alpha * 255.0f);
                                                float f43 = f12;
                                                canvas5 = canvas;
                                                canvas5.saveLayerAlpha(f20, f43, f19, f13, i14, 31);
                                                f12 = f43;
                                            } else {
                                                canvas5 = canvas;
                                                canvas5.save();
                                            }
                                            canvas5.clipRect(f20, f12, f19, f13);
                                            canvas5.translate(view3.getX() + kw1Var.A0.getLeft(), view3.getY() + kw1Var.A0.getY() + view3.getPaddingTop());
                                            vd2Var2.t1(canvas5, kw1Var.e9, f42, kw1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + kw1Var.A0.getLeft(), view3.getY() + kw1Var.A0.getY() + view3.getPaddingTop());
                                            vd2Var2.u1(this, canvas5, kw1Var.f9, kw1Var.e9, f42);
                                            yu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            yu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        yu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && pm1Var != null) {
                                            iwb iwbVar2 = pm1Var.g1;
                                            cd9 cd9Var2 = pm1Var.E0;
                                            if (kw1Var.V8 == null) {
                                                kw1Var.W8.reset();
                                                float measuredWidth4 = yu1Var2.getMeasuredWidth() / kw1Var.T8.getWidth();
                                                kw1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                kw1Var.U8.setLocalMatrix(kw1Var.W8);
                                                kw1Var.V8.setAlpha((int) (kw1Var.d9 * 255.0f));
                                                pm1Var2 = pm1Var;
                                                cd9Var = cd9Var2;
                                                canvas.drawRect(0.0f, 0.0f, yu1Var2.getMeasuredWidth(), yu1Var2.getMeasuredHeight(), kw1Var.V8);
                                            } else {
                                                cd9Var = cd9Var2;
                                                pm1Var2 = pm1Var;
                                                kw1Var.X8.setAlpha((int) (kw1Var.Z8 * 255.0f * kw1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, yu1Var2.getMeasuredWidth(), yu1Var2.getMeasuredHeight(), kw1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (kw1Var.Z8 * kw1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * kw1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    iwbVar = iwbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    iwbVar = iwbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + kw1Var.A0.getLeft(), view7.getY() + kw1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = kw1Var.e9;
                                                boolean z9 = kw1Var.a9;
                                                cd9Var.getClass();
                                                if (iwbVar != null) {
                                                    pm1Var3 = pm1Var2;
                                                    iwbVar.c(pm1Var3.u0, pm1Var3.t0 + bm.M(4.0f), pm1Var2.getMeasuredWidth(), pm1Var3.v0);
                                                } else {
                                                    pm1Var3 = pm1Var2;
                                                    nwb.q(pm1Var3.u0, pm1Var3.t0 + bm.M(4.0f), pm1Var3.getMeasuredWidth(), pm1Var3.v0);
                                                }
                                                cd9 cd9Var3 = cd9Var;
                                                cd9Var3.A = f46;
                                                cd9Var3.B = z9;
                                                cd9Var3.d(canvas3, pm1Var3.w2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + kw1Var.A0.getLeft(), view7.getY() + kw1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = kw1Var.f9;
                                                Integer num3 = kw1Var.e9;
                                                cd9Var3.getClass();
                                                if (iwbVar != null) {
                                                    iwbVar.c(pm1Var3.u0, pm1Var3.t0 + bm.M(4.0f), pm1Var3.getMeasuredWidth(), pm1Var3.v0);
                                                } else {
                                                    nwb.q(pm1Var3.u0, pm1Var3.t0 + bm.M(4.0f), pm1Var3.getMeasuredWidth(), pm1Var3.v0);
                                                }
                                                cd9Var3.A = f46;
                                                cd9Var3.f(yu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!ha7Var2.h) {
                                    if (ha7Var2.a == 0) {
                                    }
                                    if (ha7Var2 != null || (ha7Var2.l & vd2Var2.B()) != 0) {
                                        arrayList5.add(vd2Var2);
                                    }
                                    if (ha7Var2 != null) {
                                        int i16 = ha7Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = kw1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        yu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            iwb iwbVar22 = pm1Var.g1;
                                            cd9 cd9Var22 = pm1Var.E0;
                                            if (kw1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(vd2Var2);
                                    num = kw1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    yu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (ha7Var2 != null || ha7Var2.h) {
                                    arrayList3.add(vd2Var2);
                                }
                                if (ha7Var2 != null || (ha7Var2.a == 0 && ha7Var2.c == 0 && vd2Var2.j2())) {
                                    arrayList2.add(vd2Var2);
                                }
                                if (ha7Var2 != null) {
                                }
                                arrayList5.add(vd2Var2);
                                if (ha7Var2 != null) {
                                }
                                arrayList6.add(vd2Var2);
                                num = kw1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                yu1Var2 = this;
                                float f44222 = f15;
                                float f45222 = f14;
                                View view7222 = view2;
                                if (num != null) {
                                }
                                canvas3 = canvas;
                                z6 = z2;
                            } else {
                                view = childAt;
                                i5 = i10;
                                arrayList5 = arrayList;
                                vd2Var2 = vd2Var;
                                arrayList6 = arrayList4;
                                zyVar = zyVar2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (vd2Var2 != null) {
                            invalidate();
                        }
                        float left2 = kw1Var.A0.getLeft();
                        float right2 = kw1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - zyVar.e()) - kw1Var.xd) - kw1Var.t7(t9c.c)) - bm.M(f7);
                        qs1Var = kw1Var.X1;
                        if (qs1Var == null) {
                        }
                        ys1Var = kw1Var.a0;
                        if (ys1Var != null) {
                            f9 = Math.max(f9, !cz1Var.f ? 0.0f : Math.max(0.0f, cz1Var.getMeasuredHeight() - (cz1Var.c.getTranslationY() + cz1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (vd2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + kw1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + kw1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + kw1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + kw1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, kw1Var.n7());
                        if (f11 >= f10) {
                        }
                        ha7Var2 = ha7Var;
                        if (ha7Var2 != null) {
                        }
                        if (ha7Var2 != null) {
                        }
                        arrayList3.add(vd2Var2);
                        if (ha7Var2 != null) {
                        }
                        arrayList2.add(vd2Var2);
                        if (ha7Var2 != null) {
                        }
                        arrayList5.add(vd2Var2);
                        if (ha7Var2 != null) {
                        }
                        arrayList6.add(vd2Var2);
                        num = kw1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        yu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        yu1Var2 = this;
                        ka7Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        zyVar = zyVar2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    yu1Var3 = yu1Var2;
                    f22 = f32;
                    zyVar2 = zyVar;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = ka7Var2;
                    childCount = i4;
                }
                float f49 = y;
                yu1Var = yu1Var3;
                ka7 ka7Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        yu1Var.S(canvas3, f49, (vd2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        yu1Var.S(canvas3, f49, (vd2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        vd2 vd2Var6 = (vd2) arrayList.get(i19);
                        if (vd2Var6.getCurrentPosition() != null || vd2Var6.getTransitionParams().x0) {
                            yu1Var.S(canvas3, f49, vd2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        vd2 vd2Var7 = (vd2) arrayList4.get(i20);
                        if (vd2Var7.getCurrentPosition() != null || vd2Var7.getTransitionParams().x0) {
                            yu1Var.S(canvas3, f49, vd2Var7, 3);
                        }
                    }
                }
                if (kw1Var.e9 != null && ka7Var3 != null) {
                    if (kw1Var.V8 != null) {
                        kw1Var.W8.reset();
                        float measuredWidth5 = yu1Var.getMeasuredWidth() / kw1Var.T8.getWidth();
                        kw1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        kw1Var.U8.setLocalMatrix(kw1Var.W8);
                        kw1Var.V8.setAlpha((int) (kw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, yu1Var.getMeasuredWidth(), yu1Var.getMeasuredHeight(), kw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        kw1Var.X8.setAlpha((int) (kw1Var.Z8 * 255.0f * kw1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, yu1Var.getMeasuredWidth(), yu1Var.getMeasuredHeight(), kw1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        vd2 vd2Var8 = (vd2) arrayList4.get(i21);
                        if (vd2Var8.getCurrentPosition() != null || vd2Var8.getTransitionParams().x0) {
                            yu1Var.S(canvas3, f49, vd2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (kw1Var.e9 == null) {
                float f50 = kw1Var.c9;
                if (f50 < f5) {
                    if (kw1Var.V8 != null) {
                        kw1Var.W8.reset();
                        float measuredWidth6 = yu1Var.getMeasuredWidth() / kw1Var.T8.getWidth();
                        kw1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        kw1Var.U8.setLocalMatrix(kw1Var.W8);
                        kw1Var.V8.setAlpha((int) (kw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, yu1Var.getMeasuredWidth(), yu1Var.getMeasuredHeight(), kw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        kw1Var.X8.setAlpha((int) ((f5 - f50) * kw1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, yu1Var.getMeasuredWidth(), yu1Var.getMeasuredHeight(), kw1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            yu1Var = yu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (kw1Var.b9 != null || kw1Var.la.a.size() > 0) {
            qs1 qs1Var4 = kw1Var.X1;
            if (qs1Var4 == null || qs1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, kw1Var.y1, SystemClock.uptimeMillis());
            }
            ps1 ps1Var = kw1Var.m3;
            if (ps1Var != null && ps1Var.getTag() != null) {
                super.drawChild(canvas3, kw1Var.m3, SystemClock.uptimeMillis());
            }
            os1 os1Var = kw1Var.n3;
            if (os1Var != null && os1Var.getTag() != null) {
                super.drawChild(canvas3, kw1Var.n3, SystemClock.uptimeMillis());
            }
            bn4 bn4Var = kw1Var.L9;
            if (bn4Var != null) {
                super.drawChild(canvas3, bn4Var, SystemClock.uptimeMillis());
            }
            q99 q99Var = kw1Var.wa;
            if (q99Var != null) {
                super.drawChild(canvas3, q99Var, SystemClock.uptimeMillis());
            }
            yl5 yl5Var3 = kw1Var.t2;
            if (yl5Var3 != null) {
                super.drawChild(canvas3, yl5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = kw1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, kw1Var.N3, SystemClock.uptimeMillis());
            }
            vt1 vt1Var = kw1Var.O3;
            if (vt1Var != null && vt1Var.getVisibility() == 0) {
                super.drawChild(canvas3, kw1Var.O3, SystemClock.uptimeMillis());
            }
            yl5 yl5Var4 = kw1Var.M1;
            if (yl5Var4 != null && yl5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, kw1Var.M1, SystemClock.uptimeMillis());
            }
            iu1 iu1Var = kw1Var.Q1;
            if (iu1Var != null && iu1Var.getVisibility() == 0) {
                super.drawChild(canvas3, kw1Var.Q1, SystemClock.uptimeMillis());
            }
            yl5 yl5Var5 = kw1Var.O1;
            if (yl5Var5 != null && yl5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, kw1Var.O1, SystemClock.uptimeMillis());
            }
            ys1 ys1Var2 = kw1Var.a0;
            if (ys1Var2 != null && ys1Var2.M != null) {
                canvas3.save();
                canvas3.translate(kw1Var.a0.M.getX() + kw1Var.a0.getX(), kw1Var.a0.M.getY() + kw1Var.a0.getY());
                kw1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (kw1Var.Oa > 0 && yu1Var.f < bm.M(20.0f)) {
            int themedColor = kw1Var.getThemedColor(nwb.d6);
            Paint paint = yu1Var.d0;
            if (paint == null) {
                paint = new Paint();
                yu1Var.d0 = paint;
            }
            if (yu1Var.e0 != themedColor) {
                yu1Var.e0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, yu1Var.getMeasuredHeight() - kw1Var.Oa, yu1Var.getMeasuredWidth(), yu1Var.getMeasuredHeight(), yu1Var.d0);
            canvas3 = canvas6;
        }
        ze2 ze2Var = kw1Var.oa;
        if (ze2Var != null) {
            if (((ze2Var.T <= f3 || ze2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) kw1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) kw1Var.U.getInputBubbleBottom();
                kw1 kw1Var2 = kw1Var.sa;
                int i22 = inputBubbleTop - ((int) ((kw1Var2 == null ? f3 : kw1Var2.na) * kw1Var.ta));
                ze2 ze2Var2 = kw1Var.oa;
                yu1Var.getMeasuredWidth();
                ze2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (kw1Var.sa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, yu1Var.getMeasuredWidth(), yu1Var.getMeasuredHeight(), (int) (kw1Var.ta * 255.0f), 31);
            canvas3 = canvas;
            kw1Var.sa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        kw1Var.Wa.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (kw1Var.Ja) {
            canvas3.save();
            aVar = ((e) kw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) kw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) kw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) kw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (kw1Var.Ka * 255.0f), 31);
            aVar5 = ((e) kw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        kw1 kw1Var = this.n0;
        if (kw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            kw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ut1 ut1Var;
        kw1 kw1Var = this.n0;
        c12 c12Var = kw1Var.c4;
        if (c12Var != null) {
            c12Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (ut1Var = kw1Var.eb) == null || !ut1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ut1Var.a(true);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r4 == r6.getBackButton()) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0242  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y;
        boolean z;
        ht1 ht1Var;
        jq5 jq5Var;
        jq5 jq5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        kw1 kw1Var = this.n0;
        c12 c12Var = kw1Var.c4;
        if (c12Var != null) {
            c12Var.f();
        }
        if (bm.E || kw1Var.isInBubbleMode()) {
            a54 emojiView = kw1Var.a0.getEmojiView();
            ys1 ys1Var = kw1Var.a0;
            y = emojiView != null ? ys1Var.getEmojiView().getY() : ys1Var.getY();
        } else {
            y = kw1Var.a0.getY();
        }
        View view = kw1Var.b9;
        if (view != null) {
            aVar = ((e) kw1Var).actionBar;
        }
        ys1 ys1Var2 = kw1Var.a0;
        if (ys1Var2 == null || !ys1Var2.o4 || motionEvent.getY() >= y) {
            kw1Var.I9 = motionEvent.getY();
            avb m = kw1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!kw1Var.w9.w() || !kw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                ts1 ts1Var = kw1Var.F1;
                if (ts1Var != null) {
                    if (kw1Var.J3 != null) {
                        z = ts1Var.B(motionEvent);
                        if (kw1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !kw1Var.w9.w() || (motionEvent.getY() >= kw1Var.A0.getTop() && motionEvent.getY() <= kw1Var.A0.getBottom())) {
                            ht1Var = kw1Var.Va;
                            if (!ht1Var.n) {
                                return ht1Var.h(motionEvent);
                            }
                            hl4 hl4Var = hl4.f;
                            if (hl4Var == null || !hl4Var.a) {
                                if (kw1Var.isInPreviewMode() && kw1Var.ia) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (kw1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                j37 j37Var = kw1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (j37Var != null) {
                                                    ((nw1) j37Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = bm.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], bm.M(56.0f) + i4, bm.M(61.0f) + (iArr2[1] - iArr[1]));
                                                    if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                                i2++;
                                                i = 2;
                                            }
                                        }
                                        z2 = false;
                                        cs1 cs1Var = kw1Var.p1;
                                        if (cs1Var != null) {
                                            cs1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = bm.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], kw1Var.p1.getMeasuredWidth() + i5, kw1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.i0 = motionEvent.getX();
                                                    this.j0 = motionEvent.getY();
                                                    this.k0 = SystemClock.elapsedRealtime();
                                                    this.l0 = z3;
                                                    cs1 cs1Var2 = kw1Var.p1;
                                                    if (cs1Var2 != null) {
                                                        cs1Var2.i0.c(z3);
                                                    }
                                                    z = true;
                                                } else {
                                                    this.k0 = -1L;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (z2) {
                                        }
                                    } else if (motionEvent.getAction() == 1) {
                                        cs1 cs1Var3 = kw1Var.p1;
                                        if (cs1Var3 != null) {
                                            cs1Var3.i0.c(false);
                                        }
                                        if (this.l0 || (n2f.a(this.i0, this.j0, motionEvent.getX(), motionEvent.getY()) < bm.M(6.0f) && SystemClock.elapsedRealtime() - this.k0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.l0) {
                                                jq5Var2 = ((e) kw1Var).parentLayout;
                                                kw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) jq5Var2).S(ProfileActivity.a3(kw1Var.l6));
                                            } else {
                                                jq5Var = ((e) kw1Var).parentLayout;
                                                ((ActionBarLayout) jq5Var).p();
                                            }
                                            motionEvent.setAction(3);
                                        }
                                        this.k0 = -1L;
                                    } else if (motionEvent.getAction() == 3) {
                                        this.k0 = -1L;
                                    }
                                }
                                if (super.dispatchTouchEvent(motionEvent) || z) {
                                }
                            } else {
                                bd0 bd0Var = (bd0) hl4.r().d;
                                if (bd0Var != null) {
                                    bd0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (kw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = ts1Var.e;
                        if (ts1Var.I) {
                            ts1Var.J = true;
                            ts1Var.I = false;
                            ts1Var.F(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                ts1Var.F(view2, ts1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            ts1Var.d = 0;
                            ts1Var.c = 1.0f;
                            crc crcVar = ts1Var.N;
                            if (crcVar != null) {
                                crcVar.f(1.0f, 0, ts1Var.b);
                            }
                            ts1Var.w(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                ht1Var = kw1Var.Va;
                if (!ht1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kw1 kw1Var = this.n0;
        z8c z8cVar = kw1Var.n0;
        float progress = (view == z8cVar || (view != null && (view == this.M || view == this.N)) || view == kw1Var.Z || (view instanceof gua) || z8cVar == null) ? 0.0f : z8cVar.getProgress() * kw1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public kw1 getChatActivity() {
        return this.n0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.n0.getThemedColor(nwb.ua);
        ColorDrawable colorDrawable = this.m0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.m0 = new ColorDrawable(themedColor);
        }
        return this.m0;
    }

    @Override // hva
    public int getKeyboardHeight() {
        if (this.n0.ob) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // hva
    public Drawable getNewDrawable() {
        kw1 kw1Var = this.n0;
        if (kw1Var.T7()) {
            return getCompactBackground();
        }
        Drawable m = kw1Var.Da.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // hva
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.n0.Da.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        jq5 jq5Var;
        jq5 jq5Var2;
        jq5 jq5Var3;
        hs1 hs1Var;
        super.onAttachedToWindow();
        kw1 kw1Var = this.n0;
        if (kw1Var.ob) {
            this.I.b = kw1Var.m1;
        } else {
            jq5Var = ((e) kw1Var).parentLayout;
            if (jq5Var != null) {
                jq5Var2 = ((e) kw1Var).parentLayout;
                if (((ActionBarLayout) jq5Var2).b) {
                    kb kbVar = this.I;
                    jq5Var3 = ((e) kw1Var).parentLayout;
                    kbVar.b = (FrameLayout) jq5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        kw1Var.a0.setAdjustPanLayoutHelper(this.I);
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && ((pa7Var.h4() || pa7.L4(pa7Var.k)) && pa7Var.T == 0 && pa7.B0(pa7Var.k) == kw1Var.l6)) {
            MediaController.z().s0(kw1Var.e6(false), kw1Var.M8, kw1Var.K8, true);
        }
        ze2 ze2Var = kw1Var.oa;
        if (ze2Var != null) {
            ze2Var.G.I();
            qm qmVar = ze2Var.l0;
            if (qmVar != null && (hs1Var = ze2Var.b0) != null) {
                qmVar.b(hs1Var);
            }
            dv7.f(ze2Var.f0).b(ze2Var, 2);
        }
        kw1Var.Wa.i();
    }

    @Override // hva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        hs1 hs1Var;
        super.onDetachedFromWindow();
        this.I.d();
        kw1 kw1Var = this.n0;
        ze2 ze2Var = kw1Var.oa;
        if (ze2Var != null) {
            dv7.f(ze2Var.f0).n(ze2Var, 2);
            ze2Var.G.K();
            qm qmVar = ze2Var.l0;
            if (qmVar != null && (hs1Var = ze2Var.b0) != null) {
                qmVar.o(hs1Var);
            }
            ze2Var.R = 0.0f;
            ze2Var.Q = 0L;
            kw1Var.oa = null;
        }
        kw1Var.Wa.j();
        bm.f3(new vc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kw1 kw1Var;
        k91 k91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (k91Var = (kw1Var = this.n0).N2) == null || !k91Var.a() || kw1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Kd) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int g;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        a aVar2;
        int M;
        boolean z2;
        a aVar3;
        int i11;
        a aVar4;
        a aVar5;
        a aVar6;
        a aVar7;
        int childCount = getChildCount();
        int measuredWidth = getMeasuredWidth();
        kw1 kw1Var = this.n0;
        zy zyVar = kw1Var.w;
        int i12 = (measuredWidth - kw1Var.Lb) - kw1Var.Mb;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = layoutParams.gravity;
                if (i14 == -1) {
                    i14 = 51;
                }
                int i15 = i14 & dv7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = js8.g(i12, measuredWidth2, 2, kw1Var.Lb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = kw1Var.Lb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) kw1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) kw1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) kw1Var).actionBar;
                                    i9 += aVar7.getMeasuredHeight();
                                }
                            }
                        } else if (i15 != 80) {
                            i9 = layoutParams.topMargin;
                        } else {
                            i7 = (i4 - i2) - measuredHeight;
                            i8 = layoutParams.bottomMargin;
                        }
                        if (U(childAt)) {
                            i9 = 0;
                            i6 = 0;
                        } else {
                            if (childAt != kw1Var.la && childAt != kw1Var.wa && childAt != kw1Var.U && !(childAt instanceof zl5) && childAt != kw1Var.n0) {
                                if (childAt instanceof avb) {
                                    i10 = kw1Var.Za;
                                } else if (childAt == kw1Var.f1) {
                                    aVar3 = ((e) kw1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) kw1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (kw1Var.a0.U0(childAt)) {
                                    if (!bm.E) {
                                        z2 = ((e) kw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = kw1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = kw1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = bm.M(1.0f);
                                    i9 += M;
                                } else {
                                    ys1 ys1Var = kw1Var.a0;
                                    if (ys1Var != null && (childAt == ys1Var.D2 || childAt == ys1Var.C2)) {
                                        i9 = js8.D(7.0f, zyVar.e(), i9);
                                        i6 -= bm.M(3.0f);
                                    } else if (childAt == kw1Var.L2) {
                                        i9 = js8.D(7.0f, zyVar.e(), i9);
                                    } else if (ys1Var != null && childAt == ys1Var.f1) {
                                        i9 = js8.D(9.0f, zyVar.e(), i9);
                                    } else if (childAt == kw1Var.A0 || childAt == kw1Var.y0 || childAt == kw1Var.m3 || childAt == kw1Var.n3 || childAt == kw1Var.o3) {
                                        i10 = kw1Var.Za;
                                    } else if (childAt != kw1Var.R) {
                                        aVar = ((e) kw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (kw1Var.isInPreviewMode()) {
                                                M = bm.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == kw1Var.K8) {
                                            aVar2 = ((e) kw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != kw1Var.q3 && childAt != kw1Var.r3 && childAt != kw1Var.x0) {
                                            if (childAt instanceof rb7) {
                                                i9 = bm.m;
                                            } else if (childAt != kw1Var.V) {
                                                if (childAt != kw1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (ys1Var.Z0()) {
                                        i9 -= bm.M(48.0f);
                                    }
                                }
                                i9 = -i10;
                            }
                            i9 = 0;
                        }
                        childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
                    } else {
                        i7 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i8 = layoutParams.bottomMargin;
                    }
                    i9 = i7 - i8;
                    if (U(childAt)) {
                    }
                    childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
                } else {
                    g = (measuredWidth - kw1Var.Mb) - measuredWidth2;
                    i5 = layoutParams.rightMargin;
                }
                i6 = g - i5;
                if (i15 == 16) {
                }
                i9 = i7 - i8;
                if (U(childAt)) {
                }
                childAt.layout(i6, i9, measuredWidth2 + i6, measuredHeight + i9);
            }
        }
        os1 os1Var = kw1Var.n3;
        if (os1Var != null) {
            os1Var.setBackgroundHeight(getMeasuredHeight());
        }
        kw1Var.N7();
        kw1Var.P7();
        kw1Var.xd(false, false);
        K();
        kw1Var.F5();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04f2 A[EDGE_INSN: B:246:0x04f2->B:247:0x04f2 BREAK  A[LOOP:1: B:135:0x028c->B:149:0x04ed], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        int i3;
        int childCount;
        boolean z;
        int i4;
        int i5;
        e41 e41Var;
        a aVar4;
        a aVar5;
        int i6;
        a aVar6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        cs1 cs1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        kw1 kw1Var = this.n0;
        zy zyVar = kw1Var.w;
        int i7 = (size - kw1Var.Lb) - kw1Var.Mb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        q45 q45Var = kw1Var.N.a;
        if (q45Var instanceof r45) {
            ((r45) q45Var).c(i7, size2);
        }
        int i8 = 0;
        if (this.V != i7) {
            kw1Var.T4 = false;
            this.V = makeMeasureSpec;
            z4 = ((e) kw1Var).inPreviewMode;
            if (z4 || (user = kw1Var.f) == null || !user.self) {
                kw1Var.ja = false;
            } else {
                qua titleTextView = kw1Var.p1.getTitleTextView();
                if (i7 - bm.M(152.0f) > bm.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !kw1Var.ka;
                    kw1Var.ja = z5;
                    if (!z5 || kw1Var.ka || bkc.x(kw1Var.f)) {
                        cs1Var = kw1Var.p1;
                        if (cs1Var != null && cs1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) kw1Var.p1.getLayoutParams()).rightMargin = bm.M(kw1Var.g4 != 3 && ((t7Var = kw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        cs1 cs1Var2 = kw1Var.p1;
                        if (cs1Var2 != null && cs1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) kw1Var.p1.getLayoutParams()).rightMargin = bm.M(52.0f);
                        }
                    }
                    if (kw1Var.ja) {
                        t7 t7Var4 = kw1Var.j0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = kw1Var.p0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) kw1Var).actionBar;
                        if (!aVar8.o0 && (t7Var3 = kw1Var.p0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = kw1Var.j0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) kw1Var).actionBar;
                    if (!aVar7.o0 && (r6Var = kw1Var.q0) != null) {
                        r6Var.e((kw1Var.ka || kw1Var.ja) ? 8 : 0);
                    }
                    t7Var2 = kw1Var.j0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = kw1Var.t8;
                        if (kw1Var.ka) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    kw1Var.T4 = false;
                } else {
                    kw1Var.ja = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            cs1Var = kw1Var.p1;
            if (cs1Var != null) {
                ((ViewGroup.MarginLayoutParams) kw1Var.p1.getLayoutParams()).rightMargin = bm.M(kw1Var.g4 != 3 && ((t7Var = kw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (kw1Var.ja) {
            }
            aVar7 = ((e) kw1Var).actionBar;
            if (!aVar7.o0) {
                r6Var.e((kw1Var.ka || kw1Var.ja) ? 8 : 0);
            }
            t7Var2 = kw1Var.j0;
            if (t7Var2 != null) {
            }
            kw1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) kw1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) kw1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) kw1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + kw1Var.Na >= bm.M(20.0f);
        if (this.U != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (kw1Var.Oa > 0 && keyboardHeight <= bm.M(20.0f)) {
            i3 = kw1Var.Oa;
            kw1Var.Na = i3;
        } else if (keyboardHeight <= bm.M(20.0f)) {
            i3 = kw1Var.a0.T0() ? kw1Var.a0.getEmojiPadding() : 0;
            kw1Var.Na = i3;
        } else {
            kw1Var.Na = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + kw1Var.Na >= bm.M(20.0f);
        if (MediaController.z().v0 != null && MediaController.z().v0.h4() && z6 != z7) {
            for (int i9 = 0; i9 < kw1Var.A0.getChildCount(); i9++) {
                View childAt = kw1Var.A0.getChildAt(i9);
                if (childAt instanceof vd2) {
                    pa7 messageObject = ((vd2) childAt).getMessageObject();
                    if (messageObject.h4() && MediaController.z().H(messageObject)) {
                        kw1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            kw1Var.C0.h1(S, (int) (((((kw1Var.A0.getMeasuredHeight() - kw1Var.R9) - kw1Var.ab) + ((this.f + kw1Var.Na) - r1)) - (z7 ? bm.u : bm.e3(kw1Var.e8(), kw1Var.T7()))) / 2.0f), false);
                            kw1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(kw1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) kw1Var).inPreviewMode;
                            if (!z || kw1Var.ob) {
                                this.T = 0;
                            } else {
                                this.T = kw1Var.a0.getMeasuredHeight();
                            }
                            kw1Var.Za = 0;
                            kw1Var.ab = 0;
                            if (bna.f() && !kw1Var.ob && kw1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = kw1Var.I;
                                kw1Var.Za = i11;
                                kw1Var.ab = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != kw1Var.a0) {
                                    aVar4 = ((e) kw1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == kw1Var.A0 || childAt2 == kw1Var.y0 || (childAt2 instanceof avb)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), kw1Var.Za + size2 + kw1Var.ab), TLObject.FLAG_30));
                                        } else if (childAt2 == kw1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = bm.M(10.0f);
                                            int i13 = i10 - this.T;
                                            z3 = ((e) kw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, bm.M((kw1Var.a0.Z0() ? 48 : i8) + 2) + (i13 - (z3 ? bm.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == kw1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            kw1Var.q3.setInternalPadding(bm.M(12.0f) + zyVar.e() + ((int) kw1Var.yd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == kw1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - zyVar.e()) - ((int) kw1Var.yd)) - bm.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == kw1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (kw1Var.a0.U0(childAt2)) {
                                            uz1 uz1Var = kw1Var.a0.w2;
                                            if (childAt2 == uz1Var && uz1Var != null) {
                                                i12 = uz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) kw1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.T) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, bm.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (bm.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.T) + measuredHeight) - bm.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, bm.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            qs1 qs1Var = kw1Var.X1;
                                            if (childAt2 == qs1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qs1Var.getLayoutParams();
                                                k77 adapter = kw1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    kw1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    kw1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == kw1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + kw1Var.Za;
                                                if (keyboardHeight <= bm.M(20.0f) || getLayoutParams().height >= 0 || kw1Var.ob) {
                                                    zu1 zu1Var = kw1Var.w9;
                                                    zu1Var.d0 = 0;
                                                    zu1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    zu1 zu1Var2 = kw1Var.w9;
                                                    zu1Var2.d0 = keyboardHeight;
                                                    zu1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof rb7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - bm.m) - bm.n, TLObject.FLAG_30));
                                            } else if (childAt2 == kw1Var.g2) {
                                                aVar5 = ((e) kw1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) kw1Var).actionBar;
                                                    i6 = size2 - aVar6.getMeasuredHeight();
                                                } else {
                                                    i6 = size2;
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i6, TLObject.FLAG_30));
                                            } else {
                                                measureChildWithMargins(childAt2, makeMeasureSpec, 0, i2, 0);
                                            }
                                        }
                                    }
                                }
                                i4++;
                                i8 = 0;
                            }
                            if (kw1Var.S4) {
                                kw1Var.T4 = true;
                                kw1Var.N7();
                                kw1Var.P7();
                                kw1Var.S4 = false;
                                hs1 hs1Var = kw1Var.A0;
                                hs1Var.measure(View.MeasureSpec.makeMeasureSpec(hs1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(kw1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                kw1Var.T4 = false;
                            }
                            i5 = kw1Var.N4;
                            if (i5 != -1) {
                                bm.f3(new be((Object) this, i5, (byte) 21));
                                kw1Var.N4 = -1;
                            }
                            e41Var = e41.x;
                            if (e41Var != null && kw1Var.bd != null) {
                                e41Var.l();
                            }
                            kw1Var.e5();
                            this.U = size2;
                        }
                    }
                }
            }
        }
        py1 py1Var = kw1Var.a0.M4;
        bm.r(py1Var);
        py1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(kw1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) kw1Var).inPreviewMode;
        if (z) {
        }
        this.T = 0;
        kw1Var.Za = 0;
        kw1Var.ab = 0;
        if (bna.f()) {
            int i112 = kw1Var.I;
            kw1Var.Za = i112;
            kw1Var.ab = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (kw1Var.S4) {
        }
        i5 = kw1Var.N4;
        if (i5 != -1) {
        }
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
        }
        kw1Var.e5();
        this.U = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        kw1 kw1Var = this.n0;
        dm0.d(kw1Var.R8, kw1Var.fragmentView);
        kw1Var.S8.d();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n0.T4) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        kw1 kw1Var = this.n0;
        kw1Var.U9 = i2;
        kw1Var.N7();
        kw1Var.P7();
    }
}
