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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vu1 extends bva {
    public int T;
    public int U;
    public int V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public final ArrayList c0;
    public Paint d0;
    public int e0;
    public final tu1 f0;
    public final tu1 g0;
    public final RectF h0;
    public float i0;
    public float j0;
    public long k0;
    public boolean l0;
    public ColorDrawable m0;
    public final /* synthetic */ hw1 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [tu1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [tu1] */
    public vu1(hw1 hw1Var, Context context, iq5 iq5Var) {
        super(context, iq5Var);
        this.n0 = hw1Var;
        final byte b = 0;
        this.T = 0;
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.f0 = new ko5(this) { // from class: tu1
            public final /* synthetic */ vu1 b;

            {
                this.b = this;
            }

            @Override // ko5
            public final void a(anb anbVar, RectF rectF) {
                byte b2 = b;
                anbVar.b = true;
            }

            @Override // ko5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        hw1 hw1Var2 = this.b.n0;
                        if (hw1Var2.A0.e1() && hw1Var2.A0.getOverScrollMode() != 2) {
                            hw1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            hw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = hw1Var2.A0.getChildCount();
                                fs1 fs1Var = hw1Var2.A0;
                                if (i >= childCount) {
                                    fs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = fs1Var.getChildAt(i);
                                    if (!hw1Var2.Ya(childAt, rectF)) {
                                        if (childAt instanceof td2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            td2 td2Var = (td2) childAt;
                                            if (td2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, td2Var.V);
                                                td2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            hw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (td2Var.n2()) {
                                                canvas.save();
                                                canvas.translate(td2Var.getX(), td2Var.getY());
                                                td2Var.j1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof mm1;
                                            fs1 fs1Var2 = hw1Var2.A0;
                                            if (z) {
                                                fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((mm1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        vu1 vu1Var = this.b;
                        hw1 hw1Var3 = vu1Var.n0;
                        RectF rectF2 = vu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, vu1Var.getWidth(), vu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = hw1Var3.Hd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, jwb.l0(jwb.r1(f * 0.85f, hw1Var3.getThemedColor(jwb.d6))));
                            }
                            em0.b(vu1Var.f0, canvas, rectF, hw1Var3.A0, vu1Var, i2);
                            bv bvVar = hw1Var3.a4;
                            if (bvVar != null) {
                                em0.b(bvVar, canvas, rectF, bvVar, vu1Var, i3);
                            }
                            rs1 rs1Var = hw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = hw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = hw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        vu1 vu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(vu1Var2.g0, canvas, rectF, vu1Var2, vu1Var);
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
        this.g0 = new ko5(this) { // from class: tu1
            public final /* synthetic */ vu1 b;

            {
                this.b = this;
            }

            @Override // ko5
            public final void a(anb anbVar, RectF rectF) {
                byte b22 = b2;
                anbVar.b = true;
            }

            @Override // ko5
            public final void f(Canvas canvas, RectF rectF) {
                switch (b2) {
                    case 0:
                        long uptimeMillis = SystemClock.uptimeMillis();
                        hw1 hw1Var2 = this.b.n0;
                        if (hw1Var2.A0.e1() && hw1Var2.A0.getOverScrollMode() != 2) {
                            hw1Var2.A0.f(canvas, rectF);
                            break;
                        } else {
                            hw1Var2.A0.G1(canvas, rectF);
                            int i = 0;
                            while (true) {
                                int childCount = hw1Var2.A0.getChildCount();
                                fs1 fs1Var = hw1Var2.A0;
                                if (i >= childCount) {
                                    fs1Var.H1(canvas, rectF);
                                    break;
                                } else {
                                    View childAt = fs1Var.getChildAt(i);
                                    if (!hw1Var2.Ya(childAt, rectF)) {
                                        if (childAt instanceof td2) {
                                            canvas.save();
                                            canvas.translate(childAt.getX(), childAt.getY());
                                            td2 td2Var = (td2) childAt;
                                            if (td2Var.M0()) {
                                                canvas.save();
                                                canvas.translate(0.0f, td2Var.V);
                                                td2Var.N0(canvas, true, false);
                                                canvas.restore();
                                            }
                                            canvas.restore();
                                            hw1Var2.A0.drawChild(canvas, childAt, uptimeMillis);
                                            if (td2Var.n2()) {
                                                canvas.save();
                                                canvas.translate(td2Var.getX(), td2Var.getY());
                                                td2Var.j1(canvas);
                                                canvas.restore();
                                            }
                                        } else {
                                            boolean z = childAt instanceof mm1;
                                            fs1 fs1Var2 = hw1Var2.A0;
                                            if (z) {
                                                fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                                canvas.save();
                                                canvas.translate(childAt.getX(), childAt.getY());
                                                ((mm1) childAt).G(canvas);
                                                canvas.restore();
                                            } else {
                                                fs1Var2.drawChild(canvas, childAt, uptimeMillis);
                                            }
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        break;
                    default:
                        vu1 vu1Var = this.b;
                        hw1 hw1Var3 = vu1Var.n0;
                        RectF rectF2 = vu1Var.h0;
                        rectF2.set(rectF);
                        rectF2.intersect(0.0f, 0.0f, vu1Var.getWidth(), vu1Var.getHeight());
                        if (!rectF2.isEmpty()) {
                            float f = hw1Var3.Hd.e;
                            int i2 = (int) ((1.0f - f) * 255.0f);
                            int i3 = (int) (255.0f * f);
                            if (f > 0.0f) {
                                canvas.drawRect(rectF2, jwb.l0(jwb.r1(f * 0.85f, hw1Var3.getThemedColor(jwb.d6))));
                            }
                            em0.b(vu1Var.f0, canvas, rectF, hw1Var3.A0, vu1Var, i2);
                            bv bvVar = hw1Var3.a4;
                            if (bvVar != null) {
                                em0.b(bvVar, canvas, rectF, bvVar, vu1Var, i3);
                            }
                            rs1 rs1Var = hw1Var3.F1;
                            if (rs1Var != null && rs1Var.getVisibility() == 0) {
                                int childCount2 = hw1Var3.F1.getChildCount();
                                for (int i4 = 0; i4 < childCount2; i4++) {
                                    View childAt2 = hw1Var3.F1.getChildAt(i4);
                                    if ((childAt2 instanceof pw1) && childAt2.getVisibility() == 0) {
                                        vu1 vu1Var2 = ((pw1) childAt2).a.m1;
                                        em0.a(vu1Var2.g0, canvas, rectF, vu1Var2, vu1Var);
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
        this.I = new uu1(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNonNoveTranslation(float f) {
        a aVar;
        hw1 hw1Var = this.n0;
        hw1Var.m1.setTranslationY(f);
        aVar = ((e) hw1Var).actionBar;
        aVar.setTranslationY(0.0f);
        nt1 nt1Var = hw1Var.Zb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(hw1Var.D1 != null ? r2.getCurrentHeight() : 0);
        }
        xl5 xl5Var = hw1Var.L1;
        if (xl5Var != null) {
            xl5Var.setTranslationY(0.0f);
        }
        xl5 xl5Var2 = hw1Var.K1;
        if (xl5Var2 != null) {
            xl5Var2.setTranslationY(0.0f);
        }
        hw1Var.f1.setTranslationY(0.0f);
        hw1Var.R.setTranslationY(0.0f);
        hw1Var.V9 = 0.0f;
        hw1Var.W9 = 0.0f;
        hw1Var.m1.setBackgroundTranslation(0);
        r rVar = hw1Var.q3;
        if (rVar != null) {
            rVar.y0 = 0.0f;
            rVar.w.setTranslationY(rVar.z0 + 0.0f);
        }
        k91 k91Var = hw1Var.N2;
        if (k91Var != null) {
            gm0 gm0Var = (gm0) k91Var.b;
            gm0Var.u = 0.0f;
            gm0Var.d.invalidate();
        }
        hw1Var.setFragmentPanTranslationOffset(0);
        hw1Var.O7();
    }

    @Override // bva
    public final boolean H() {
        return false;
    }

    @Override // bva
    public final boolean I() {
        return false;
    }

    @Override // bva
    public final int J() {
        o51 o51Var = this.n0.Y1;
        if (o51Var == null || !o51Var.isShowing()) {
            return super.J();
        }
        this.f = 0;
        return 0;
    }

    @Override // bva
    public final void N(Drawable drawable) {
        hw1 hw1Var = this.n0;
        v3d v3dVar = hw1Var.Y;
        q45 c = v3dVar.c(drawable);
        float B = am.B(v3dVar.b(c));
        float B2 = am.B(v3dVar.a(c));
        hw1Var.Fc = B <= 0.721f;
        hw1Var.Gc = B2 <= 0.9f;
        hw1Var.N.a = c;
        v45 v45Var = hw1Var.J;
        if (v45Var != null) {
            Iterator it = v45Var.w.iterator();
            while (it.hasNext()) {
                pm0 pm0Var = ((rm0) it.next()).j0;
                if (pm0Var != null) {
                    pm0Var.h = true;
                }
            }
        }
        v45 v45Var2 = hw1Var.K;
        if (v45Var2 != null) {
            Iterator it2 = v45Var2.w.iterator();
            while (it2.hasNext()) {
                pm0 pm0Var2 = ((rm0) it2.next()).j0;
                if (pm0Var2 != null) {
                    pm0Var2.h = true;
                }
            }
        }
        q02 q02Var = hw1Var.Z;
        if (q02Var != null) {
            q02Var.setOverlayColor(hw1Var.U7() ? hw1Var.getThemedColor(jwb.va) : 0);
            hw1Var.Z.invalidate();
        }
        wb2 wb2Var = hw1Var.U;
        if (wb2Var != null) {
            wb2Var.invalidate();
        }
        hw1Var.m1.invalidate();
        Iterator it3 = hw1Var.F.iterator();
        while (it3.hasNext()) {
            ((View) it3.next()).invalidate();
        }
        hw1Var.checkSystemBarColors();
    }

    public final void S(Canvas canvas, float f, td2 td2Var, int i) {
        int save = canvas.save();
        hw1 hw1Var = this.n0;
        float x = td2Var.getX() + hw1Var.A0.getLeft();
        float y = td2Var.getY() + hw1Var.A0.getY() + td2Var.getPaddingTop();
        float alpha = td2Var.a() ? td2Var.getAlpha() : 1.0f;
        canvas.clipRect(hw1Var.A0.getLeft(), f, hw1Var.A0.getRight(), ((((hw1Var.A0.getY() + hw1Var.A0.getMeasuredHeight()) - hw1Var.eb) - hw1Var.w.e()) - hw1Var.Bd) - am.M(9.0f));
        canvas.translate(x, y);
        td2Var.setInvalidatesParent(true);
        if (i == 0) {
            td2Var.B1(alpha, canvas, true);
        } else if (i == 1) {
            td2Var.i1(canvas, alpha);
        } else if (i == 2) {
            td2Var.R0(alpha, canvas, td2Var.getCurrentPosition() != null && (td2Var.getCurrentPosition().l & 1) == 0);
        } else if (i == 3) {
            boolean z = td2Var.getCurrentPosition() != null && (td2Var.getCurrentPosition().l & 1) == 0;
            td2Var.W0(canvas, alpha);
            if (!z) {
                td2Var.r1(canvas, alpha, null);
            }
        } else if (i == 4 && ((td2Var.getCurrentPosition() == null || (td2Var.getCurrentPosition().l & 1) != 0) && hw1Var.e9 != null)) {
            float f2 = (hw1Var.Z8 * hw1Var.c9) / 0.2f;
            canvas.save();
            td2Var.v1(canvas, hw1Var.e9, f2, hw1Var.a9);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(x, y);
            td2Var.w1(this, canvas, hw1Var.f9, hw1Var.e9, f2);
            canvas.restore();
        }
        td2Var.setInvalidatesParent(false);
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
        ca7 ca7Var;
        boolean z;
        boolean z2;
        zs1 zs1Var;
        ca7 ca7Var2;
        r rVar;
        a aVar2;
        a aVar3;
        hw1 hw1Var = this.n0;
        boolean z3 = false;
        if ((hw1Var.b9 == null && hw1Var.pa.a.size() <= 0) || (view != hw1Var.y1 && view != hw1Var.m3 && view != hw1Var.n3 && view != hw1Var.L9 && view != hw1Var.Aa && view != hw1Var.t2 && view != null && view != hw1Var.N3 && view != hw1Var.O3)) {
            if ((view != hw1Var.N3 || !PhotoViewer.r0().V0()) && (!hw1Var.va || view != hw1Var.A0)) {
                if (hw1Var.Na) {
                    aVar3 = ((e) hw1Var).actionBar;
                }
                if (view != hw1Var.q3) {
                    if (getTag(67108867) == null) {
                        if (getTag(67108867) == null && (k91Var = hw1Var.N2) != null && k91Var.a() && hw1Var.N2.getTag() != null) {
                            aVar = ((e) hw1Var).actionBar;
                            if (view != aVar) {
                            }
                        }
                        ca7Var = MediaController.y().v0;
                        if (ca7Var == null) {
                        }
                        z = false;
                        z2 = false;
                        if (view == hw1Var.K8) {
                        }
                    } else if (((Integer) getTag(67108867)).intValue() == 0) {
                        aVar2 = ((e) hw1Var).actionBar;
                    } else {
                        if (view != hw1Var.A0) {
                            if (view != hw1Var.U) {
                            }
                        }
                        ca7Var = MediaController.y().v0;
                        if (ca7Var == null && ca7Var.T == 0) {
                            z = ca7Var.h4();
                            if (z || ca7.L4(ca7Var.k)) {
                                z2 = true;
                                if (view == hw1Var.K8) {
                                    canvas.save();
                                    canvas.translate(0.0f, (-hw1Var.qa) - (hw1Var.xa != 0.0f ? (hw1Var.A0.getMeasuredHeight() - hw1Var.qa) * hw1Var.xa : 0.0f));
                                    if (ca7Var != null && ca7Var.D == 5) {
                                        if (jwb.k3 != null && hw1Var.M8.d) {
                                            int x = ((int) view.getX()) - am.M(3.0f);
                                            int y = ((int) view.getY()) - am.M(2.0f);
                                            canvas.save();
                                            canvas.scale(hw1Var.K8.getScaleX(), hw1Var.K8.getScaleY(), view.getX(), view.getY());
                                            jwb.k3.setAlpha(ru7.d4);
                                            jwb.k3.setBounds(x, y, am.M(6.0f) + am.e3(hw1Var.f8(), hw1Var.U7()) + x, am.M(6.0f) + am.e3(hw1Var.f8(), hw1Var.U7()) + y);
                                            jwb.k3.draw(canvas);
                                            canvas.restore();
                                        }
                                        z3 = super.drawChild(canvas, view, j);
                                    } else if (view.getTag() == null) {
                                        float translationY = view.getTranslationY();
                                        view.setTranslationY(-am.M(1000.0f));
                                        z3 = super.drawChild(canvas, view, j);
                                        view.setTranslationY(translationY);
                                    }
                                    canvas.restore();
                                    return z3;
                                }
                                if (view == hw1Var.U && (rVar = hw1Var.q3) != null && rVar.getVisibility() == 0) {
                                    super.drawChild(canvas, hw1Var.q3, j);
                                }
                                z3 = super.drawChild(canvas, view, j);
                                if (z2 && view == hw1Var.A0 && ca7Var.D != 5 && (zs1Var = hw1Var.K8) != null && zs1Var.getTag() != null) {
                                    canvas.save();
                                    canvas.translate(0.0f, ((-hw1Var.qa) - (hw1Var.xa != 0.0f ? (hw1Var.A0.getMeasuredHeight() - hw1Var.qa) * hw1Var.xa : 0.0f)) + hw1Var.ra);
                                    super.drawChild(canvas, hw1Var.K8, j);
                                    if (hw1Var.L8 != null) {
                                        canvas.save();
                                        canvas.translate(hw1Var.L8.getX(), hw1Var.A0.getY() + hw1Var.L8.getTop());
                                        td2 td2Var = hw1Var.L8;
                                        if (z) {
                                            td2Var.u1(canvas);
                                            invalidate();
                                            hw1Var.L8.invalidate();
                                        } else {
                                            td2Var.k1(canvas);
                                            td2 td2Var2 = hw1Var.L8;
                                            if (!td2Var2.V9 && ((ca7Var2 = td2Var2.S5) == null || ca7Var2.D != 27)) {
                                                td2Var2.B1(td2Var2.getAlpha(), canvas, true);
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
                        if (view == hw1Var.K8) {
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
        hw1 hw1Var = this.n0;
        return view == hw1Var.N2 || view == hw1Var.F1 || view == hw1Var.L9 || view == hw1Var.Z || view == hw1Var.Z3 || view == hw1Var.n0 || (view instanceof zta);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        l lVar;
        hw1 hw1Var = this.n0;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var == null || view != ws1Var.n0) {
            super.addView(view, i, layoutParams);
        } else {
            q02 q02Var = hw1Var.Z;
            int indexOfChild = q02Var != null ? indexOfChild(q02Var) : -1;
            if (indexOfChild >= 0) {
                i = indexOfChild;
            }
            super.addView(view, i, layoutParams);
        }
        ws1 ws1Var2 = hw1Var.a0;
        if (ws1Var2 != null && view == ws1Var2.n0) {
            jq0 jq0Var = (jq0) view;
            jq0Var.setBackgroundDrawable(hw1Var.L.c(jq0Var.c, hw1Var.E, false));
        }
        ws1 ws1Var3 = hw1Var.a0;
        if (ws1Var3 == null || view != (lVar = ws1Var3.D2)) {
            return;
        }
        lVar.setBlurredBackgroundFactory(hw1Var.L);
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
        vu1 vu1Var;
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
        mm1 mm1Var;
        x97 x97Var;
        td2 td2Var;
        u97 u97Var;
        x97 x97Var2;
        int i4;
        View view;
        int i5;
        ArrayList arrayList5;
        td2 td2Var2;
        ArrayList arrayList6;
        yy yyVar;
        boolean z;
        float f6;
        float f7;
        boolean z2;
        os1 os1Var;
        float f8;
        float f9;
        ws1 ws1Var;
        float f10;
        float f11;
        Canvas canvas4;
        float f12;
        float f13;
        float f14;
        float f15;
        View view2;
        u97 u97Var2;
        Integer num;
        float f16;
        vu1 vu1Var2;
        tc9 tc9Var;
        mm1 mm1Var2;
        float f17;
        ewb ewbVar;
        float f18;
        mm1 mm1Var3;
        float f19;
        float f20;
        View view3;
        Canvas canvas5;
        yy1 yy1Var;
        td2 td2Var3;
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
        hs1 hs1Var;
        vu1 vu1Var3 = this;
        hw1 hw1Var = vu1Var3.n0;
        yy yyVar2 = hw1Var.w;
        ArrayList arrayList7 = hw1Var.F6;
        hw1Var.a0.V2();
        hw1Var.Tc();
        if (hw1Var.Ua || ((hs1Var = hw1Var.B0) != null && hs1Var.k())) {
            hw1Var.Ua = false;
            hw1Var.fd();
        }
        hw1Var.yd(false, false);
        hw1Var.hd();
        xl5 xl5Var = hw1Var.v2;
        if (xl5Var != null && xl5Var.W) {
            xl5Var.z();
        }
        xl5 xl5Var2 = hw1Var.x2;
        if (xl5Var2 != null && xl5Var2.W) {
            xl5Var2.z();
        }
        float f22 = 0.2f;
        float f23 = 2.0f;
        if (hw1Var.Na) {
            aVar10 = ((e) hw1Var).actionBar;
            canvas2 = canvas;
            i = canvas2.saveLayerAlpha(0.0f, aVar10.getBottom(), vu1Var3.getMeasuredWidth(), vu1Var3.getMeasuredHeight(), (int) (hw1Var.Oa * 255.0f), 31);
            float f24 = (hw1Var.Oa * 0.2f) + 0.8f;
            canvas2.scale(f24, f24, vu1Var3.getMeasuredWidth() / 2.0f, vu1Var3.getMeasuredHeight() / 2.0f);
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
            td2 td2Var4 = (td2) arrayList7.get(i9);
            y97 y97Var = td2Var4.getMessageObject().N1;
            if (y97Var != null) {
                canvas2.save();
                aVar7 = ((e) hw1Var).actionBar;
                if (aVar7.getVisibility() == 0) {
                    aVar8 = ((e) hw1Var).actionBar;
                    int translationY = (int) aVar8.getTranslationY();
                    aVar9 = ((e) hw1Var).actionBar;
                    int measuredHeight = aVar9.getMeasuredHeight() + translationY;
                    ht1 ht1Var = hw1Var.D1;
                    int currentHeight = measuredHeight + (ht1Var != null ? ht1Var.getCurrentHeight() : 0);
                    ts1 ts1Var = hw1Var.E1;
                    int currentHeight2 = currentHeight + (ts1Var != null ? ts1Var.getCurrentHeight() : 0);
                    z4 = ((e) hw1Var).inPreviewMode;
                    i7 = currentHeight2 + (z4 ? am.m : 0);
                } else {
                    i7 = 0;
                }
                f21 = f23;
                canvas2.clipRect(0.0f, i7 + hw1Var.S9, vu1Var3.getWidth(), vu1Var3.getHeight());
                ImageReceiver photoImage = td2Var4.getPhotoImage();
                td2Var4.getLocationInWindow(am.R);
                int topViewEnterProgress = (int) ((hw1Var.a0.getTopViewEnterProgress() * am.M(48.0f)) + ((int) xz6.B(1.0f, y97Var.g, td2Var4.getTranslationY(), r8[1])));
                boolean z5 = y97Var.h;
                float f25 = y97Var.e;
                float f26 = y97Var.b;
                float f27 = topViewEnterProgress;
                if (z5) {
                    canvas2.translate(f25, am.U1(f26, f27, y97Var.g));
                } else {
                    canvas2.translate(f25, am.U1(f26, photoImage.s() + f27, y97Var.g));
                }
                float f28 = y97Var.d;
                canvas2.scale(f28, f28);
                if (!y97Var.h) {
                    canvas2.translate(-photoImage.r(), -photoImage.s());
                }
                td2Var4.setTimeAlpha(y97Var.f);
                td2Var4.draw(canvas2);
                canvas2.restore();
            } else {
                f21 = f23;
            }
            i9++;
            f23 = f21;
        }
        float f29 = f23;
        if (hw1Var.e9 == null || hw1Var.b9 == null) {
            if (hw1Var.V8 != null) {
                hw1Var.W8.reset();
                float measuredWidth = vu1Var3.getMeasuredWidth() / hw1Var.T8.getWidth();
                hw1Var.W8.postScale(measuredWidth, measuredWidth);
                hw1Var.U8.setLocalMatrix(hw1Var.W8);
                hw1Var.V8.setAlpha((int) (hw1Var.d9 * 255.0f));
                if (hw1Var.V8.getAlpha() > 0) {
                    canvas2.drawRect(0.0f, 0.0f, vu1Var3.getMeasuredWidth(), vu1Var3.getMeasuredHeight(), hw1Var.V8);
                }
            } else {
                hw1Var.X8.setAlpha((int) (hw1Var.Z8 * 255.0f * (hw1Var.b9 != null ? hw1Var.c9 : 1.0f)));
                if (hw1Var.X8.getAlpha() > 0) {
                    canvas.drawRect(0.0f, 0.0f, vu1Var3.getMeasuredWidth(), vu1Var3.getMeasuredHeight(), hw1Var.X8);
                }
            }
        }
        if (hw1Var.e9 != null && hw1Var.g9) {
            vu1Var3.invalidate();
        }
        View view4 = hw1Var.b9;
        if (view4 != null) {
            if (view4 == hw1Var.y1) {
                float f30 = hw1Var.c9;
                if (f30 < 1.0f) {
                    hw1Var.X8.setAlpha((int) ((1.0f - f30) * hw1Var.Z8 * 255.0f));
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, vu1Var3.getMeasuredWidth(), vu1Var3.getMeasuredHeight(), hw1Var.X8);
                } else {
                    canvas3 = canvas;
                }
                vu1Var = vu1Var3;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
                i3 = 1;
            } else if (view4 instanceof ImageView) {
                int save = canvas.save();
                if (hw1Var.c9 < 1.0f) {
                    canvas3 = canvas;
                    i6 = 1;
                    canvas3.saveLayerAlpha(hw1Var.b9.getLeft(), hw1Var.b9.getTop(), hw1Var.b9.getRight(), hw1Var.b9.getBottom(), (int) (hw1Var.c9 * 255.0f), 31);
                } else {
                    canvas3 = canvas;
                    i6 = 1;
                }
                canvas3.translate(hw1Var.b9.getLeft(), hw1Var.b9.getTop());
                View view5 = hw1Var.b9;
                aVar6 = ((e) hw1Var).actionBar;
                if (view5 == aVar6.getBackButton()) {
                    canvas3.translate(hw1Var.b9.getX() - hw1Var.b9.getLeft(), 0.0f);
                    float measuredWidth2 = hw1Var.b9.getMeasuredWidth() / f29;
                    float measuredHeight2 = hw1Var.b9.getMeasuredHeight() / f29;
                    canvas3.drawCircle(measuredWidth2, measuredHeight2, Math.max(measuredWidth2, measuredHeight2) * 0.7f, hw1Var.Y8);
                }
                hw1Var.b9.draw(canvas3);
                canvas3.restoreToCount(save);
                float f31 = hw1Var.c9;
                if (f31 < 1.0f) {
                    hw1Var.X8.setAlpha((int) ((1.0f - f31) * hw1Var.Z8 * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, vu1Var3.getMeasuredWidth(), vu1Var3.getMeasuredHeight(), hw1Var.X8);
                }
                vu1Var = vu1Var3;
                i3 = i6;
                f5 = 1.0f;
                f3 = 0.0f;
                i2 = 0;
            } else {
                canvas3 = canvas;
                float y = ((hw1Var.A0.getY() + hw1Var.R9) - hw1Var.T9) - am.M(4.0f);
                View view6 = hw1Var.b9;
                x97 currentMessagesGroup = view6 instanceof td2 ? ((td2) view6).getCurrentMessagesGroup() : null;
                int childCount = hw1Var.A0.getChildCount();
                int i10 = 0;
                boolean z6 = false;
                while (true) {
                    arrayList = vu1Var3.b0;
                    float f32 = f22;
                    arrayList2 = vu1Var3.a0;
                    arrayList3 = vu1Var3.W;
                    f4 = f2;
                    arrayList4 = vu1Var3.c0;
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = hw1Var.A0.getChildAt(i10);
                    if (childAt instanceof td2) {
                        td2Var = (td2) childAt;
                        x97Var = td2Var.getCurrentMessagesGroup();
                        u97Var = td2Var.getCurrentPosition();
                        mm1Var = null;
                    } else {
                        mm1Var = childAt instanceof mm1 ? (mm1) childAt : null;
                        x97Var = null;
                        td2Var = null;
                        u97Var = null;
                    }
                    float f33 = y;
                    if ((childAt == hw1Var.b9 || (currentMessagesGroup != null && currentMessagesGroup == x97Var)) && childAt.getAlpha() != f4) {
                        if (z6 || td2Var == null || currentMessagesGroup == null) {
                            x97Var2 = currentMessagesGroup;
                            i4 = childCount;
                            view = childAt;
                            i5 = i10;
                            arrayList5 = arrayList;
                            td2Var2 = td2Var;
                            arrayList6 = arrayList4;
                            yyVar = yyVar2;
                            z = true;
                            f6 = 1.0f;
                            f7 = 9.0f;
                        } else {
                            ArrayList arrayList8 = currentMessagesGroup.d;
                            f7 = 9.0f;
                            w97 w97Var = currentMessagesGroup.m;
                            x97Var2 = currentMessagesGroup;
                            td2 td2Var5 = w97Var.m;
                            i4 = childCount;
                            if (td2Var5 != null) {
                                float W1 = td2Var5.W1(true);
                                float f34 = w97Var.a + W1 + w97Var.e;
                                float f35 = w97Var.b + w97Var.f;
                                float f36 = w97Var.c + W1 + w97Var.g;
                                float f37 = f35;
                                float f38 = w97Var.d + w97Var.h;
                                if (!w97Var.j) {
                                    f37 = w97Var.m.getTranslationY() + f37;
                                    f38 = w97Var.m.getTranslationY() + f38;
                                }
                                float M = f37 < (hw1Var.R9 - ((float) hw1Var.T9)) - ((float) am.M(20.0f)) ? (hw1Var.R9 - hw1Var.T9) - am.M(20.0f) : f37;
                                view = childAt;
                                float M2 = f38 > ((float) (am.M(20.0f) + hw1Var.A0.getMeasuredHeight())) ? am.M(20.0f) + hw1Var.A0.getMeasuredHeight() : f38;
                                i5 = i10;
                                int size2 = arrayList8.size();
                                arrayList5 = arrayList;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= size2) {
                                        td2Var3 = td2Var;
                                        z3 = true;
                                        break;
                                    }
                                    int i12 = size2;
                                    ca7 ca7Var = (ca7) arrayList8.get(i11);
                                    int i13 = i11;
                                    if (hw1Var.o6[ca7.B0(ca7Var.k) == hw1Var.l6 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) < 0) {
                                        td2Var3 = td2Var;
                                        z3 = false;
                                        break;
                                    } else {
                                        i11 = i13 + 1;
                                        size2 = i12;
                                    }
                                }
                                canvas3.save();
                                float measuredHeight3 = ((getMeasuredHeight() - yyVar2.e()) - hw1Var.Bd) - am.M(9.0f);
                                os1 os1Var2 = hw1Var.X1;
                                float d = measuredHeight3 - (os1Var2 != null ? os1Var2.d() : f4);
                                os1 os1Var3 = hw1Var.X1;
                                canvas3.clipRect(f4, f33 + (os1Var3 != null ? os1Var3.e() : f4), getMeasuredWidth(), d);
                                canvas3.translate(f4, hw1Var.A0.getY());
                                boolean z7 = w97Var.k;
                                boolean z8 = w97Var.l;
                                arrayList6 = arrayList4;
                                yyVar = yyVar2;
                                td2Var2 = td2Var3;
                                z = true;
                                f6 = 1.0f;
                                w97Var.m.L0(canvas, (int) f34, (int) M, (int) f36, (int) M2, z7, z8, z3, 0);
                                canvas.restore();
                                z2 = true;
                                if (td2Var2 != null && td2Var2.getPhotoImage().F()) {
                                    invalidate();
                                }
                                float left = hw1Var.A0.getLeft();
                                float right = hw1Var.A0.getRight();
                                float measuredHeight4 = (((getMeasuredHeight() - yyVar.e()) - hw1Var.Bd) - hw1Var.u7(n9c.c)) - am.M(f7);
                                os1Var = hw1Var.X1;
                                if (os1Var == null) {
                                    float max = Math.max(0.0f, os1Var.e());
                                    f9 = Math.max(0.0f, hw1Var.X1.d());
                                    f8 = max;
                                } else {
                                    f8 = 0.0f;
                                    f9 = 0.0f;
                                }
                                ws1Var = hw1Var.a0;
                                if (ws1Var != null && (yy1Var = ws1Var.n0) != null) {
                                    f9 = Math.max(f9, !yy1Var.f ? 0.0f : Math.max(0.0f, yy1Var.getMeasuredHeight() - (yy1Var.c.getTranslationY() + yy1Var.e)));
                                }
                                float f39 = f33 + f8;
                                float f40 = measuredHeight4 - f9;
                                if (td2Var2 != null || !td2Var2.getTransitionParams().x0) {
                                    left = Math.max(left, view.getX() + hw1Var.A0.getLeft());
                                    f39 = Math.max(f39, view.getY() + hw1Var.A0.getY());
                                    right = Math.min(right, view.getX() + hw1Var.A0.getLeft() + view.getMeasuredWidth());
                                    f40 = Math.min(f40, view.getY() + hw1Var.A0.getY() + view.getMeasuredHeight());
                                }
                                f10 = f40;
                                f11 = f39;
                                float f41 = right;
                                float max2 = Math.max(left, hw1Var.o7());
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
                                    if (td2Var2 != null) {
                                        td2Var2.setInvalidatesParent(z);
                                        td2Var2.setScrimReaction(hw1Var.e9);
                                    } else if (mm1Var != null) {
                                        mm1Var.setInvalidatesParent(z);
                                        mm1Var.setScrimReaction(hw1Var.e9);
                                    }
                                    canvas4.clipRect(f14, f12, f15, f13);
                                    canvas4.translate(view.getX() + hw1Var.A0.getLeft(), view.getY() + hw1Var.A0.getY());
                                    if (td2Var2 != null && x97Var2 == null && td2Var2.M0()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, td2Var2.getPaddingTop());
                                        td2Var2.N0(canvas4, z, false);
                                        canvas4.restore();
                                    }
                                    if (td2Var2 != null && x97Var2 == null) {
                                        td2Var2.c1(canvas4, hw1Var.d9);
                                    }
                                    view2 = view;
                                    view2.draw(canvas4);
                                    if (td2Var2 != null && td2Var2.n2()) {
                                        canvas4.save();
                                        canvas4.translate(0.0f, td2Var2.getPaddingTop());
                                        td2Var2.j1(canvas4);
                                        canvas4.restore();
                                    }
                                    if (mm1Var != null) {
                                        mm1Var.G(canvas4);
                                    }
                                    canvas4.restore();
                                    if (td2Var2 != null) {
                                        td2Var2.setInvalidatesParent(false);
                                        td2Var2.setScrimReaction(null);
                                    } else if (mm1Var != null) {
                                        mm1Var.setInvalidatesParent(false);
                                        mm1Var.setScrimReaction(null);
                                    }
                                } else {
                                    canvas4 = canvas;
                                    f12 = f11;
                                    f13 = f10;
                                    f14 = max2;
                                    f15 = f41;
                                    view2 = view;
                                }
                                u97Var2 = u97Var;
                                if (u97Var2 != null) {
                                    if (td2Var2 != null) {
                                    }
                                    num = hw1Var.e9;
                                    if (num == null && td2Var2 != null && x97Var2 == null) {
                                        if (hw1Var.V8 != null) {
                                            hw1Var.W8.reset();
                                            float measuredWidth3 = getMeasuredWidth() / hw1Var.T8.getWidth();
                                            hw1Var.W8.postScale(measuredWidth3, measuredWidth3);
                                            hw1Var.U8.setLocalMatrix(hw1Var.W8);
                                            hw1Var.V8.setAlpha((int) (hw1Var.d9 * 255.0f));
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            canvas4.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hw1Var.V8);
                                        } else {
                                            f19 = f15;
                                            f20 = f14;
                                            view3 = view2;
                                            f16 = 0.0f;
                                            hw1Var.X8.setAlpha((int) (hw1Var.Z8 * 255.0f * hw1Var.c9));
                                            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), hw1Var.X8);
                                        }
                                        if (f11 < f10) {
                                            float f42 = (hw1Var.Z8 * hw1Var.c9) / f32;
                                            float alpha = view3.getAlpha() * hw1Var.c9;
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
                                            canvas5.translate(view3.getX() + hw1Var.A0.getLeft(), view3.getY() + hw1Var.A0.getY() + view3.getPaddingTop());
                                            td2Var2.v1(canvas5, hw1Var.e9, f42, hw1Var.a9);
                                            canvas5.restore();
                                            canvas5.save();
                                            canvas5.translate(view3.getX() + hw1Var.A0.getLeft(), view3.getY() + hw1Var.A0.getY() + view3.getPaddingTop());
                                            td2Var2.w1(this, canvas5, hw1Var.f9, hw1Var.e9, f42);
                                            vu1Var2 = this;
                                            canvas.restore();
                                        } else {
                                            vu1Var2 = this;
                                        }
                                    } else {
                                        f16 = 0.0f;
                                        vu1Var2 = this;
                                        float f44 = f15;
                                        float f45 = f14;
                                        View view7 = view2;
                                        if (num != null && mm1Var != null) {
                                            ewb ewbVar2 = mm1Var.g1;
                                            tc9 tc9Var2 = mm1Var.E0;
                                            if (hw1Var.V8 == null) {
                                                hw1Var.W8.reset();
                                                float measuredWidth4 = vu1Var2.getMeasuredWidth() / hw1Var.T8.getWidth();
                                                hw1Var.W8.postScale(measuredWidth4, measuredWidth4);
                                                hw1Var.U8.setLocalMatrix(hw1Var.W8);
                                                hw1Var.V8.setAlpha((int) (hw1Var.d9 * 255.0f));
                                                mm1Var2 = mm1Var;
                                                tc9Var = tc9Var2;
                                                canvas.drawRect(0.0f, 0.0f, vu1Var2.getMeasuredWidth(), vu1Var2.getMeasuredHeight(), hw1Var.V8);
                                            } else {
                                                tc9Var = tc9Var2;
                                                mm1Var2 = mm1Var;
                                                hw1Var.X8.setAlpha((int) (hw1Var.Z8 * 255.0f * hw1Var.c9));
                                                canvas.drawRect(0.0f, 0.0f, vu1Var2.getMeasuredWidth(), vu1Var2.getMeasuredHeight(), hw1Var.X8);
                                            }
                                            if (f11 < f10) {
                                                float f46 = (hw1Var.Z8 * hw1Var.c9) / f32;
                                                float alpha2 = view7.getAlpha() * hw1Var.c9;
                                                if (alpha2 < f6) {
                                                    float f47 = f12;
                                                    float f48 = f13;
                                                    ewbVar = ewbVar2;
                                                    canvas.saveLayerAlpha(f45, f47, f44, f48, (int) (alpha2 * 255.0f), 31);
                                                    f18 = f48;
                                                    f17 = f47;
                                                    canvas3 = canvas;
                                                } else {
                                                    canvas3 = canvas;
                                                    f17 = f12;
                                                    ewbVar = ewbVar2;
                                                    f18 = f13;
                                                    canvas3.save();
                                                }
                                                canvas3.clipRect(f45, f17, f44, f18);
                                                canvas3.translate(view7.getX() + hw1Var.A0.getLeft(), view7.getY() + hw1Var.A0.getY() + view7.getPaddingTop());
                                                Integer num2 = hw1Var.e9;
                                                boolean z9 = hw1Var.a9;
                                                tc9Var.getClass();
                                                if (ewbVar != null) {
                                                    mm1Var3 = mm1Var2;
                                                    ewbVar.c(mm1Var3.u0, mm1Var3.t0 + am.M(4.0f), mm1Var2.getMeasuredWidth(), mm1Var3.v0);
                                                } else {
                                                    mm1Var3 = mm1Var2;
                                                    jwb.q(mm1Var3.u0, mm1Var3.t0 + am.M(4.0f), mm1Var3.getMeasuredWidth(), mm1Var3.v0);
                                                }
                                                tc9 tc9Var3 = tc9Var;
                                                tc9Var3.A = f46;
                                                tc9Var3.B = z9;
                                                tc9Var3.d(canvas3, mm1Var3.w2.c, num2);
                                                canvas3.restore();
                                                canvas3.save();
                                                canvas3.translate(view7.getX() + hw1Var.A0.getLeft(), view7.getY() + hw1Var.A0.getY() + view7.getPaddingTop());
                                                int i15 = hw1Var.f9;
                                                Integer num3 = hw1Var.e9;
                                                tc9Var3.getClass();
                                                if (ewbVar != null) {
                                                    ewbVar.c(mm1Var3.u0, mm1Var3.t0 + am.M(4.0f), mm1Var3.getMeasuredWidth(), mm1Var3.v0);
                                                } else {
                                                    jwb.q(mm1Var3.u0, mm1Var3.t0 + am.M(4.0f), mm1Var3.getMeasuredWidth(), mm1Var3.v0);
                                                }
                                                tc9Var3.A = f46;
                                                tc9Var3.f(vu1Var2, canvas3, i15, num3);
                                                canvas3.restore();
                                                z6 = z2;
                                            }
                                        }
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                } else if (!u97Var2.h) {
                                    if (u97Var2.a == 0) {
                                    }
                                    if (u97Var2 != null || (u97Var2.l & td2Var2.B()) != 0) {
                                        arrayList5.add(td2Var2);
                                    }
                                    if (u97Var2 != null) {
                                        int i16 = u97Var2.l;
                                        if ((i16 & 8) != 0) {
                                        }
                                        num = hw1Var.e9;
                                        if (num == null) {
                                        }
                                        f16 = 0.0f;
                                        vu1Var2 = this;
                                        float f442 = f15;
                                        float f452 = f14;
                                        View view72 = view2;
                                        if (num != null) {
                                            ewb ewbVar22 = mm1Var.g1;
                                            tc9 tc9Var22 = mm1Var.E0;
                                            if (hw1Var.V8 == null) {
                                            }
                                            if (f11 < f10) {
                                            }
                                        }
                                        canvas3 = canvas;
                                        z6 = z2;
                                    }
                                    arrayList6.add(td2Var2);
                                    num = hw1Var.e9;
                                    if (num == null) {
                                    }
                                    f16 = 0.0f;
                                    vu1Var2 = this;
                                    float f4422 = f15;
                                    float f4522 = f14;
                                    View view722 = view2;
                                    if (num != null) {
                                    }
                                    canvas3 = canvas;
                                    z6 = z2;
                                }
                                if (u97Var2 != null || u97Var2.h) {
                                    arrayList3.add(td2Var2);
                                }
                                if (u97Var2 != null || (u97Var2.a == 0 && u97Var2.c == 0 && td2Var2.m2())) {
                                    arrayList2.add(td2Var2);
                                }
                                if (u97Var2 != null) {
                                }
                                arrayList5.add(td2Var2);
                                if (u97Var2 != null) {
                                }
                                arrayList6.add(td2Var2);
                                num = hw1Var.e9;
                                if (num == null) {
                                }
                                f16 = 0.0f;
                                vu1Var2 = this;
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
                                td2Var2 = td2Var;
                                arrayList6 = arrayList4;
                                yyVar = yyVar2;
                                z = true;
                                f6 = 1.0f;
                            }
                        }
                        z2 = z6;
                        if (td2Var2 != null) {
                            invalidate();
                        }
                        float left2 = hw1Var.A0.getLeft();
                        float right2 = hw1Var.A0.getRight();
                        float measuredHeight42 = (((getMeasuredHeight() - yyVar.e()) - hw1Var.Bd) - hw1Var.u7(n9c.c)) - am.M(f7);
                        os1Var = hw1Var.X1;
                        if (os1Var == null) {
                        }
                        ws1Var = hw1Var.a0;
                        if (ws1Var != null) {
                            f9 = Math.max(f9, !yy1Var.f ? 0.0f : Math.max(0.0f, yy1Var.getMeasuredHeight() - (yy1Var.c.getTranslationY() + yy1Var.e)));
                        }
                        float f392 = f33 + f8;
                        float f402 = measuredHeight42 - f9;
                        if (td2Var2 != null) {
                        }
                        left2 = Math.max(left2, view.getX() + hw1Var.A0.getLeft());
                        f392 = Math.max(f392, view.getY() + hw1Var.A0.getY());
                        right2 = Math.min(right2, view.getX() + hw1Var.A0.getLeft() + view.getMeasuredWidth());
                        f402 = Math.min(f402, view.getY() + hw1Var.A0.getY() + view.getMeasuredHeight());
                        f10 = f402;
                        f11 = f392;
                        float f412 = right2;
                        float max22 = Math.max(left2, hw1Var.o7());
                        if (f11 >= f10) {
                        }
                        u97Var2 = u97Var;
                        if (u97Var2 != null) {
                        }
                        if (u97Var2 != null) {
                        }
                        arrayList3.add(td2Var2);
                        if (u97Var2 != null) {
                        }
                        arrayList2.add(td2Var2);
                        if (u97Var2 != null) {
                        }
                        arrayList5.add(td2Var2);
                        if (u97Var2 != null) {
                        }
                        arrayList6.add(td2Var2);
                        num = hw1Var.e9;
                        if (num == null) {
                        }
                        f16 = 0.0f;
                        vu1Var2 = this;
                        float f442222 = f15;
                        float f452222 = f14;
                        View view72222 = view2;
                        if (num != null) {
                        }
                        canvas3 = canvas;
                        z6 = z2;
                    } else {
                        f6 = 1.0f;
                        vu1Var2 = this;
                        x97Var2 = currentMessagesGroup;
                        i4 = childCount;
                        i5 = i10;
                        yyVar = yyVar2;
                        f16 = f4;
                    }
                    i10 = i5 + 1;
                    vu1Var3 = vu1Var2;
                    f22 = f32;
                    yyVar2 = yyVar;
                    f = f6;
                    f2 = f16;
                    y = f33;
                    currentMessagesGroup = x97Var2;
                    childCount = i4;
                }
                float f49 = y;
                vu1Var = vu1Var3;
                x97 x97Var3 = currentMessagesGroup;
                f5 = f;
                f3 = f4;
                int size3 = arrayList3.size();
                if (size3 > 0) {
                    for (int i17 = 0; i17 < size3; i17++) {
                        vu1Var.S(canvas3, f49, (td2) arrayList3.get(i17), 0);
                    }
                    i2 = 0;
                    arrayList3.clear();
                } else {
                    i2 = 0;
                }
                int size4 = arrayList2.size();
                if (size4 > 0) {
                    for (int i18 = i2; i18 < size4; i18++) {
                        vu1Var.S(canvas3, f49, (td2) arrayList2.get(i18), 1);
                    }
                    i3 = 1;
                    arrayList2.clear();
                } else {
                    i3 = 1;
                }
                int size5 = arrayList.size();
                if (size5 > 0) {
                    for (int i19 = i2; i19 < size5; i19++) {
                        td2 td2Var6 = (td2) arrayList.get(i19);
                        if (td2Var6.getCurrentPosition() != null || td2Var6.getTransitionParams().x0) {
                            vu1Var.S(canvas3, f49, td2Var6, 2);
                        }
                    }
                    arrayList.clear();
                }
                int size6 = arrayList4.size();
                if (size6 > 0) {
                    for (int i20 = i2; i20 < size6; i20++) {
                        td2 td2Var7 = (td2) arrayList4.get(i20);
                        if (td2Var7.getCurrentPosition() != null || td2Var7.getTransitionParams().x0) {
                            vu1Var.S(canvas3, f49, td2Var7, 3);
                        }
                    }
                }
                if (hw1Var.e9 != null && x97Var3 != null) {
                    if (hw1Var.V8 != null) {
                        hw1Var.W8.reset();
                        float measuredWidth5 = vu1Var.getMeasuredWidth() / hw1Var.T8.getWidth();
                        hw1Var.W8.postScale(measuredWidth5, measuredWidth5);
                        hw1Var.U8.setLocalMatrix(hw1Var.W8);
                        hw1Var.V8.setAlpha((int) (hw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, vu1Var.getMeasuredWidth(), vu1Var.getMeasuredHeight(), hw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        hw1Var.X8.setAlpha((int) (hw1Var.Z8 * 255.0f * hw1Var.c9));
                        canvas.drawRect(0.0f, 0.0f, vu1Var.getMeasuredWidth(), vu1Var.getMeasuredHeight(), hw1Var.X8);
                        canvas3 = canvas;
                    }
                }
                int size7 = arrayList4.size();
                if (size7 > 0) {
                    for (int i21 = i2; i21 < size7; i21++) {
                        td2 td2Var8 = (td2) arrayList4.get(i21);
                        if (td2Var8.getCurrentPosition() != null || td2Var8.getTransitionParams().x0) {
                            vu1Var.S(canvas3, f49, td2Var8, 4);
                        }
                    }
                    arrayList4.clear();
                }
            }
            if (hw1Var.e9 == null) {
                float f50 = hw1Var.c9;
                if (f50 < f5) {
                    if (hw1Var.V8 != null) {
                        hw1Var.W8.reset();
                        float measuredWidth6 = vu1Var.getMeasuredWidth() / hw1Var.T8.getWidth();
                        hw1Var.W8.postScale(measuredWidth6, measuredWidth6);
                        hw1Var.U8.setLocalMatrix(hw1Var.W8);
                        hw1Var.V8.setAlpha((int) (hw1Var.d9 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, vu1Var.getMeasuredWidth(), vu1Var.getMeasuredHeight(), hw1Var.V8);
                        canvas3 = canvas;
                    } else {
                        hw1Var.X8.setAlpha((int) ((f5 - f50) * hw1Var.Z8 * 255.0f));
                        canvas.drawRect(0.0f, 0.0f, vu1Var.getMeasuredWidth(), vu1Var.getMeasuredHeight(), hw1Var.X8);
                        canvas3 = canvas;
                    }
                }
            }
        } else {
            canvas3 = canvas;
            vu1Var = vu1Var3;
            f3 = 0.0f;
            i2 = 0;
            i3 = 1;
        }
        if (hw1Var.b9 != null || hw1Var.pa.a.size() > 0) {
            os1 os1Var4 = hw1Var.X1;
            if (os1Var4 == null || os1Var4.getVisibility() != 0) {
                super.drawChild(canvas3, hw1Var.y1, SystemClock.uptimeMillis());
            }
            ns1 ns1Var = hw1Var.m3;
            if (ns1Var != null && ns1Var.getTag() != null) {
                super.drawChild(canvas3, hw1Var.m3, SystemClock.uptimeMillis());
            }
            ms1 ms1Var = hw1Var.n3;
            if (ms1Var != null && ms1Var.getTag() != null) {
                super.drawChild(canvas3, hw1Var.n3, SystemClock.uptimeMillis());
            }
            an4 an4Var = hw1Var.L9;
            if (an4Var != null) {
                super.drawChild(canvas3, an4Var, SystemClock.uptimeMillis());
            }
            h99 h99Var = hw1Var.Aa;
            if (h99Var != null) {
                super.drawChild(canvas3, h99Var, SystemClock.uptimeMillis());
            }
            xl5 xl5Var3 = hw1Var.t2;
            if (xl5Var3 != null) {
                super.drawChild(canvas3, xl5Var3, SystemClock.uptimeMillis());
            }
            UndoView undoView = hw1Var.N3;
            if (undoView != null && undoView.getVisibility() == 0) {
                super.drawChild(canvas3, hw1Var.N3, SystemClock.uptimeMillis());
            }
            st1 st1Var = hw1Var.O3;
            if (st1Var != null && st1Var.getVisibility() == 0) {
                super.drawChild(canvas3, hw1Var.O3, SystemClock.uptimeMillis());
            }
            xl5 xl5Var4 = hw1Var.M1;
            if (xl5Var4 != null && xl5Var4.getVisibility() == 0) {
                super.drawChild(canvas3, hw1Var.M1, SystemClock.uptimeMillis());
            }
            fu1 fu1Var = hw1Var.Q1;
            if (fu1Var != null && fu1Var.getVisibility() == 0) {
                super.drawChild(canvas3, hw1Var.Q1, SystemClock.uptimeMillis());
            }
            xl5 xl5Var5 = hw1Var.O1;
            if (xl5Var5 != null && xl5Var5.getVisibility() == 0) {
                super.drawChild(canvas3, hw1Var.O1, SystemClock.uptimeMillis());
            }
            ws1 ws1Var2 = hw1Var.a0;
            if (ws1Var2 != null && ws1Var2.M != null) {
                canvas3.save();
                canvas3.translate(hw1Var.a0.M.getX() + hw1Var.a0.getX(), hw1Var.a0.M.getY() + hw1Var.a0.getY());
                hw1Var.a0.M.draw(canvas3);
                canvas3.restore();
            }
        }
        if (hw1Var.Sa > 0 && vu1Var.f < am.M(20.0f)) {
            int themedColor = hw1Var.getThemedColor(jwb.d6);
            Paint paint = vu1Var.d0;
            if (paint == null) {
                paint = new Paint();
                vu1Var.d0 = paint;
            }
            if (vu1Var.e0 != themedColor) {
                vu1Var.e0 = themedColor;
                paint.setColor(themedColor);
            }
            Canvas canvas6 = canvas3;
            canvas6.drawRect(0.0f, vu1Var.getMeasuredHeight() - hw1Var.Sa, vu1Var.getMeasuredWidth(), vu1Var.getMeasuredHeight(), vu1Var.d0);
            canvas3 = canvas6;
        }
        ye2 ye2Var = hw1Var.sa;
        if (ye2Var != null) {
            if (((ye2Var.T <= f3 || ye2Var.S) ? i2 : i3) != 0) {
                int inputBubbleTop = (int) hw1Var.U.getInputBubbleTop();
                int inputBubbleBottom = (int) hw1Var.U.getInputBubbleBottom();
                hw1 hw1Var2 = hw1Var.wa;
                int i22 = inputBubbleTop - ((int) ((hw1Var2 == null ? f3 : hw1Var2.ra) * hw1Var.xa));
                ye2 ye2Var2 = hw1Var.sa;
                vu1Var.getMeasuredWidth();
                ye2Var2.b(canvas3, i22, inputBubbleBottom);
            }
        }
        if (hw1Var.wa != null) {
            canvas.saveLayerAlpha(0.0f, 0.0f, vu1Var.getMeasuredWidth(), vu1Var.getMeasuredHeight(), (int) (hw1Var.xa * 255.0f), 31);
            canvas3 = canvas;
            hw1Var.wa.fragmentView.draw(canvas3);
            canvas3.restore();
        }
        hw1Var.ab.e(canvas3);
        if (i8 >= 0) {
            canvas3.restore();
        }
        if (hw1Var.Na) {
            canvas3.save();
            aVar = ((e) hw1Var).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) hw1Var).actionBar;
            canvas3.translate(x, aVar2.getY());
            aVar3 = ((e) hw1Var).actionBar;
            float width = aVar3.getWidth();
            aVar4 = ((e) hw1Var).actionBar;
            canvas.saveLayerAlpha(0.0f, 0.0f, width, aVar4.getHeight(), (int) (hw1Var.Oa * 255.0f), 31);
            aVar5 = ((e) hw1Var).actionBar;
            aVar5.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        hw1 hw1Var = this.n0;
        if (hw1Var.c4 != null && motionEvent.getActionMasked() == 8) {
            hw1Var.c4.f();
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        rt1 rt1Var;
        hw1 hw1Var = this.n0;
        z02 z02Var = hw1Var.c4;
        if (z02Var != null) {
            z02Var.f();
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (rt1Var = hw1Var.ib) == null || !rt1Var.s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        rt1Var.a(true);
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
        et1 et1Var;
        iq5 iq5Var;
        iq5 iq5Var2;
        boolean z2;
        boolean z3;
        a aVar;
        hw1 hw1Var = this.n0;
        z02 z02Var = hw1Var.c4;
        if (z02Var != null) {
            z02Var.f();
        }
        if (am.E || hw1Var.isInBubbleMode()) {
            y44 emojiView = hw1Var.a0.getEmojiView();
            ws1 ws1Var = hw1Var.a0;
            y = emojiView != null ? ws1Var.getEmojiView().getY() : ws1Var.getY();
        } else {
            y = hw1Var.a0.getY();
        }
        View view = hw1Var.b9;
        if (view != null) {
            aVar = ((e) hw1Var).actionBar;
        }
        ws1 ws1Var2 = hw1Var.a0;
        if (ws1Var2 == null || !ws1Var2.o4 || motionEvent.getY() >= y) {
            hw1Var.I9 = motionEvent.getY();
            wub m = hw1Var.w9.m(getContext());
            motionEvent.offsetLocation(-m.getX(), -m.getY());
            if (!hw1Var.w9.w() || !hw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                motionEvent.offsetLocation(m.getX(), m.getY());
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                rs1 rs1Var = hw1Var.F1;
                if (rs1Var != null) {
                    if (hw1Var.J3 != null) {
                        z = rs1Var.z(motionEvent);
                        if (hw1Var.F1.I) {
                            motionEvent.setAction(3);
                        }
                        if (motionEvent.getAction() == 0 || !hw1Var.w9.w() || (motionEvent.getY() >= hw1Var.A0.getTop() && motionEvent.getY() <= hw1Var.A0.getBottom())) {
                            et1Var = hw1Var.Za;
                            if (!et1Var.n) {
                                return et1Var.h(motionEvent);
                            }
                            hl4 hl4Var = hl4.f;
                            if (hl4Var == null || !hl4Var.a) {
                                if (hw1Var.isInPreviewMode() && hw1Var.ma) {
                                    if (motionEvent.getAction() == 0) {
                                        int i = 2;
                                        int[] iArr = new int[2];
                                        getLocationInWindow(iArr);
                                        int[] iArr2 = new int[2];
                                        if (hw1Var.y1 != null) {
                                            int i2 = 0;
                                            for (int i3 = 3; i2 < i3; i3 = 3) {
                                                x27 x27Var = hw1Var.y1.e[i2 == 0 ? 1 : i2 == 1 ? i : i3];
                                                if (x27Var != null) {
                                                    ((kw1) x27Var.b).getLocationInWindow(iArr2);
                                                    Rect rect = am.Q;
                                                    int i4 = iArr2[0] - iArr[0];
                                                    rect.set(i4, iArr2[1] - iArr[1], am.M(56.0f) + i4, am.M(61.0f) + (iArr2[1] - iArr[1]));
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
                                        as1 as1Var = hw1Var.p1;
                                        if (as1Var != null) {
                                            as1Var.getLocationInWindow(iArr2);
                                            Rect rect2 = am.Q;
                                            int i5 = iArr2[0] - iArr[0];
                                            rect2.set(i5, iArr2[1] - iArr[1], hw1Var.p1.getMeasuredWidth() + i5, hw1Var.p1.getMeasuredHeight() + (iArr2[1] - iArr[1]));
                                            if (rect2.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                                z3 = true;
                                                if (z2) {
                                                    this.i0 = motionEvent.getX();
                                                    this.j0 = motionEvent.getY();
                                                    this.k0 = SystemClock.elapsedRealtime();
                                                    this.l0 = z3;
                                                    as1 as1Var2 = hw1Var.p1;
                                                    if (as1Var2 != null) {
                                                        as1Var2.i0.c(z3);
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
                                        as1 as1Var3 = hw1Var.p1;
                                        if (as1Var3 != null) {
                                            as1Var3.i0.c(false);
                                        }
                                        if (this.l0 || (e2f.a(this.i0, this.j0, motionEvent.getX(), motionEvent.getY()) < am.M(6.0f) && SystemClock.elapsedRealtime() - this.k0 <= ViewConfiguration.getTapTimeout())) {
                                            if (this.l0) {
                                                iq5Var2 = ((e) hw1Var).parentLayout;
                                                hw1Var.removeSelfFromStack(false);
                                                ((ActionBarLayout) iq5Var2).R(ProfileActivity.b3(hw1Var.l6));
                                            } else {
                                                iq5Var = ((e) hw1Var).parentLayout;
                                                ((ActionBarLayout) iq5Var).o();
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
                                bd0 bd0Var = (bd0) hl4.t().d;
                                if (bd0Var != null) {
                                    bd0Var.onTouchEvent(motionEvent);
                                    return true;
                                }
                            }
                        } else {
                            motionEvent.offsetLocation(-m.getX(), -m.getY());
                            if (hw1Var.w9.m(getContext()).onTouchEvent(motionEvent)) {
                                motionEvent.offsetLocation(m.getX(), m.getY());
                                return super.dispatchTouchEvent(motionEvent);
                            }
                        }
                    } else {
                        View[] viewArr = rs1Var.e;
                        if (rs1Var.I) {
                            rs1Var.J = true;
                            rs1Var.I = false;
                            rs1Var.D(viewArr[0], 0.0f);
                            View view2 = viewArr[1];
                            if (view2 != null) {
                                rs1Var.D(view2, rs1Var.E ? viewArr[0].getMeasuredWidth() : -viewArr[0].getMeasuredWidth());
                            }
                            rs1Var.d = 0;
                            rs1Var.c = 1.0f;
                            sqc sqcVar = rs1Var.N;
                            if (sqcVar != null) {
                                sqcVar.g(1.0f, 0, rs1Var.b);
                            }
                            rs1Var.v(false);
                        }
                    }
                }
                z = false;
                if (motionEvent.getAction() == 0) {
                }
                et1Var = hw1Var.Za;
                if (!et1Var.n) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hw1 hw1Var = this.n0;
        s8c s8cVar = hw1Var.n0;
        float progress = (view == s8cVar || (view != null && (view == this.M || view == this.N)) || view == hw1Var.Z || (view instanceof zta) || s8cVar == null) ? 0.0f : s8cVar.getProgress() * hw1Var.n0.getContentWidth();
        if (progress <= 0.0f) {
            return T(canvas, view, j);
        }
        canvas.save();
        canvas.translate(-progress, 0.0f);
        boolean T = T(canvas, view, j);
        canvas.restore();
        return T;
    }

    public hw1 getChatActivity() {
        return this.n0;
    }

    public Drawable getCompactBackground() {
        int themedColor = this.n0.getThemedColor(jwb.ua);
        ColorDrawable colorDrawable = this.m0;
        if (colorDrawable == null || colorDrawable.getColor() != themedColor) {
            this.m0 = new ColorDrawable(themedColor);
        }
        return this.m0;
    }

    @Override // bva
    public int getKeyboardHeight() {
        if (this.n0.sb) {
            return 0;
        }
        return super.getKeyboardHeight();
    }

    @Override // bva
    public Drawable getNewDrawable() {
        hw1 hw1Var = this.n0;
        if (hw1Var.U7()) {
            return getCompactBackground();
        }
        Drawable m = hw1Var.Ha.m();
        return m != null ? m : super.getNewDrawable();
    }

    @Override // bva
    public boolean getNewDrawableMotion() {
        TLRPC.WallPaper wallPaper = this.n0.Ha.g;
        if (wallPaper == null) {
            return super.getNewDrawableMotion();
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return wallPaperSettings != null && wallPaperSettings.motion;
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        iq5 iq5Var;
        iq5 iq5Var2;
        iq5 iq5Var3;
        fs1 fs1Var;
        super.onAttachedToWindow();
        hw1 hw1Var = this.n0;
        if (hw1Var.sb) {
            this.I.b = hw1Var.m1;
        } else {
            iq5Var = ((e) hw1Var).parentLayout;
            if (iq5Var != null) {
                iq5Var2 = ((e) hw1Var).parentLayout;
                if (((ActionBarLayout) iq5Var2).b) {
                    jb jbVar = this.I;
                    iq5Var3 = ((e) hw1Var).parentLayout;
                    jbVar.b = (FrameLayout) iq5Var3.getView().getParent().getParent().getParent().getParent();
                }
            }
        }
        this.I.c();
        hw1Var.a0.setAdjustPanLayoutHelper(this.I);
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ((ca7Var.h4() || ca7.L4(ca7Var.k)) && ca7Var.T == 0 && ca7.B0(ca7Var.k) == hw1Var.l6)) {
            MediaController.y().p0(hw1Var.f6(false), hw1Var.M8, hw1Var.K8, true);
        }
        ye2 ye2Var = hw1Var.sa;
        if (ye2Var != null) {
            ye2Var.G.I();
            pm pmVar = ye2Var.l0;
            if (pmVar != null && (fs1Var = ye2Var.b0) != null) {
                pmVar.b(fs1Var);
            }
            ru7.f(ye2Var.f0).b(ye2Var, 2);
        }
        hw1Var.ab.i();
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        fs1 fs1Var;
        super.onDetachedFromWindow();
        this.I.d();
        hw1 hw1Var = this.n0;
        ye2 ye2Var = hw1Var.sa;
        if (ye2Var != null) {
            ru7.f(ye2Var.f0).n(ye2Var, 2);
            ye2Var.G.K();
            pm pmVar = ye2Var.l0;
            if (pmVar != null && (fs1Var = ye2Var.b0) != null) {
                pmVar.o(fs1Var);
            }
            ye2Var.R = 0.0f;
            ye2Var.Q = 0L;
            hw1Var.sa = null;
        }
        hw1Var.ab.j();
        am.f3(new uc((byte) 17));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hw1 hw1Var;
        k91 k91Var;
        if (getTag(67108867) == null) {
            if (getTag(67108867) != null || (k91Var = (hw1Var = this.n0).N2) == null || !k91Var.a() || hw1Var.N2.getTag() == null) {
                super.onDraw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01bc, code lost:
    
        if (r8 != r3.Od) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        hw1 hw1Var = this.n0;
        yy yyVar = hw1Var.w;
        int i12 = (measuredWidth - hw1Var.Pb) - hw1Var.Qb;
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
                int i15 = i14 & ru7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    g = zr8.g(i12, measuredWidth2, 2, hw1Var.Pb) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i6 = hw1Var.Pb + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i9 = layoutParams.topMargin + getPaddingTop();
                            aVar5 = ((e) hw1Var).actionBar;
                            if (childAt != aVar5) {
                                aVar6 = ((e) hw1Var).actionBar;
                                if (aVar6.getVisibility() == 0) {
                                    aVar7 = ((e) hw1Var).actionBar;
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
                            if (childAt != hw1Var.pa && childAt != hw1Var.Aa && childAt != hw1Var.U && !(childAt instanceof yl5) && childAt != hw1Var.n0) {
                                if (childAt instanceof wub) {
                                    i10 = hw1Var.db;
                                } else if (childAt == hw1Var.f1) {
                                    aVar3 = ((e) hw1Var).actionBar;
                                    if (aVar3.getVisibility() == 0) {
                                        aVar4 = ((e) hw1Var).actionBar;
                                        i11 = aVar4.getMeasuredHeight() / 2;
                                    } else {
                                        i11 = 0;
                                    }
                                    i9 += i11;
                                } else if (hw1Var.a0.U0(childAt)) {
                                    if (!am.E) {
                                        z2 = ((e) hw1Var).inBubbleMode;
                                        if (!z2) {
                                            i9 = hw1Var.a0.getBottom();
                                        }
                                    }
                                    i9 = hw1Var.a0.getTop() - childAt.getMeasuredHeight();
                                    M = am.M(1.0f);
                                    i9 += M;
                                } else {
                                    ws1 ws1Var = hw1Var.a0;
                                    if (ws1Var != null && (childAt == ws1Var.D2 || childAt == ws1Var.C2)) {
                                        i9 = zr8.D(7.0f, yyVar.e(), i9);
                                        i6 -= am.M(3.0f);
                                    } else if (childAt == hw1Var.L2) {
                                        i9 = zr8.D(7.0f, yyVar.e(), i9);
                                    } else if (ws1Var != null && childAt == ws1Var.f1) {
                                        i9 = zr8.D(9.0f, yyVar.e(), i9);
                                    } else if (childAt == hw1Var.A0 || childAt == hw1Var.y0 || childAt == hw1Var.m3 || childAt == hw1Var.n3 || childAt == hw1Var.o3) {
                                        i10 = hw1Var.db;
                                    } else if (childAt != hw1Var.R) {
                                        aVar = ((e) hw1Var).actionBar;
                                        if (childAt == aVar) {
                                            i9 -= getPaddingTop();
                                            if (hw1Var.isInPreviewMode()) {
                                                M = am.M(1.0f);
                                                i9 += M;
                                            }
                                        } else if (childAt == hw1Var.K8) {
                                            aVar2 = ((e) hw1Var).actionBar;
                                            i9 = aVar2.getMeasuredHeight();
                                        } else if (childAt != hw1Var.q3 && childAt != hw1Var.r3 && childAt != hw1Var.x0) {
                                            if (childAt instanceof eb7) {
                                                i9 = am.m;
                                            } else if (childAt != hw1Var.V) {
                                                if (childAt != hw1Var.c4) {
                                                }
                                            }
                                        }
                                    } else if (ws1Var.Z0()) {
                                        i9 -= am.M(48.0f);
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
                    g = (measuredWidth - hw1Var.Qb) - measuredWidth2;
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
        ms1 ms1Var = hw1Var.n3;
        if (ms1Var != null) {
            ms1Var.setBackgroundHeight(getMeasuredHeight());
        }
        hw1Var.O7();
        hw1Var.Q7();
        hw1Var.yd(false, false);
        K();
        hw1Var.G5();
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
        as1 as1Var;
        t7 t7Var;
        a aVar7;
        t7 t7Var2;
        r6 r6Var;
        a aVar8;
        t7 t7Var3;
        TLRPC.User user;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        hw1 hw1Var = this.n0;
        yy yyVar = hw1Var.w;
        int i7 = (size - hw1Var.Pb) - hw1Var.Qb;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
        q45 q45Var = hw1Var.N.a;
        if (q45Var instanceof r45) {
            ((r45) q45Var).c(i7, size2);
        }
        int i8 = 0;
        if (this.V != i7) {
            hw1Var.T4 = false;
            this.V = makeMeasureSpec;
            z4 = ((e) hw1Var).inPreviewMode;
            if (z4 || (user = hw1Var.f) == null || !user.self) {
                hw1Var.na = false;
            } else {
                kua titleTextView = hw1Var.p1.getTitleTextView();
                if (i7 - am.M(152.0f) > am.M(10.0f) + ((int) titleTextView.getPaint().measureText(titleTextView.getText(), 0, titleTextView.getText().length()))) {
                    z5 = !hw1Var.oa;
                    hw1Var.na = z5;
                    if (!z5 || hw1Var.oa || rjc.x(hw1Var.f)) {
                        as1Var = hw1Var.p1;
                        if (as1Var != null && as1Var.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) hw1Var.p1.getLayoutParams()).rightMargin = am.M(hw1Var.g4 != 3 && ((t7Var = hw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
                        }
                    } else {
                        as1 as1Var2 = hw1Var.p1;
                        if (as1Var2 != null && as1Var2.getLayoutParams() != null) {
                            ((ViewGroup.MarginLayoutParams) hw1Var.p1.getLayoutParams()).rightMargin = am.M(52.0f);
                        }
                    }
                    if (hw1Var.na) {
                        t7 t7Var4 = hw1Var.j0;
                        if (t7Var4 != null) {
                            t7Var4.S(40);
                        }
                        t7 t7Var5 = hw1Var.p0;
                        if (t7Var5 != null) {
                            t7Var5.setVisibility(8);
                        }
                    } else {
                        aVar8 = ((e) hw1Var).actionBar;
                        if (!aVar8.o0 && (t7Var3 = hw1Var.p0) != null) {
                            t7Var3.setVisibility(0);
                        }
                        t7 t7Var6 = hw1Var.j0;
                        if (t7Var6 != null) {
                            t7Var6.u(40);
                        }
                    }
                    aVar7 = ((e) hw1Var).actionBar;
                    if (!aVar7.o0 && (r6Var = hw1Var.q0) != null) {
                        r6Var.e((hw1Var.oa || hw1Var.na) ? 8 : 0);
                    }
                    t7Var2 = hw1Var.j0;
                    if (t7Var2 != null) {
                        TLRPC.UserFull userFull = hw1Var.t8;
                        if (hw1Var.oa) {
                            t7Var2.u(32);
                        } else if (userFull != null && userFull.phone_calls_available) {
                            t7Var2.S(32);
                        }
                    }
                    hw1Var.T4 = false;
                } else {
                    hw1Var.na = false;
                }
            }
            z5 = false;
            if (z5) {
            }
            as1Var = hw1Var.p1;
            if (as1Var != null) {
                ((ViewGroup.MarginLayoutParams) hw1Var.p1.getLayoutParams()).rightMargin = am.M(hw1Var.g4 != 3 && ((t7Var = hw1Var.m0) == null || t7Var.getVisibility() != 0) ? 52.0f : 92.0f);
            }
            if (hw1Var.na) {
            }
            aVar7 = ((e) hw1Var).actionBar;
            if (!aVar7.o0) {
                r6Var.e((hw1Var.oa || hw1Var.na) ? 8 : 0);
            }
            t7Var2 = hw1Var.j0;
            if (t7Var2 != null) {
            }
            hw1Var.T4 = false;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) hw1Var).actionBar;
        measureChildWithMargins(aVar, makeMeasureSpec, 0, i2, 0);
        aVar2 = ((e) hw1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) hw1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        boolean z6 = this.f + hw1Var.Ra >= am.M(20.0f);
        if (this.U != size2) {
            J();
        }
        int keyboardHeight = getKeyboardHeight();
        if (hw1Var.Sa > 0 && keyboardHeight <= am.M(20.0f)) {
            i3 = hw1Var.Sa;
            hw1Var.Ra = i3;
        } else if (keyboardHeight <= am.M(20.0f)) {
            i3 = hw1Var.a0.T0() ? hw1Var.a0.getEmojiPadding() : 0;
            hw1Var.Ra = i3;
        } else {
            hw1Var.Ra = 0;
            i3 = 0;
        }
        setEmojiKeyboardHeight(i3);
        boolean z7 = this.f + hw1Var.Ra >= am.M(20.0f);
        if (MediaController.y().v0 != null && MediaController.y().v0.h4() && z6 != z7) {
            for (int i9 = 0; i9 < hw1Var.A0.getChildCount(); i9++) {
                View childAt = hw1Var.A0.getChildAt(i9);
                if (childAt instanceof td2) {
                    ca7 messageObject = ((td2) childAt).getMessageObject();
                    if (messageObject.h4() && MediaController.y().I(messageObject)) {
                        hw1Var.A0.getClass();
                        int S = RecyclerView.S(childAt);
                        if (S >= 0) {
                            hw1Var.C0.h1(S, (int) (((((hw1Var.A0.getMeasuredHeight() - hw1Var.R9) - hw1Var.eb) + ((this.f + hw1Var.Ra) - r1)) - (z7 ? am.u : am.e3(hw1Var.f8(), hw1Var.U7()))) / 2.0f), false);
                            hw1Var.D0.g(S);
                            this.I.g = true;
                            childCount = getChildCount();
                            int i10 = paddingTop;
                            measureChildWithMargins(hw1Var.a0, makeMeasureSpec, 0, i2, 0);
                            z = ((e) hw1Var).inPreviewMode;
                            if (!z || hw1Var.sb) {
                                this.T = 0;
                            } else {
                                this.T = hw1Var.a0.getMeasuredHeight();
                            }
                            hw1Var.db = 0;
                            hw1Var.eb = 0;
                            if (uma.f() && !hw1Var.sb && hw1Var.H != null && Build.VERSION.SDK_INT >= 31) {
                                int i11 = hw1Var.I;
                                hw1Var.db = i11;
                                hw1Var.eb = i11;
                            }
                            i4 = 0;
                            while (true) {
                                int i12 = -1;
                                if (i4 < childCount) {
                                    break;
                                }
                                View childAt2 = getChildAt(i4);
                                if (childAt2 != null && childAt2.getVisibility() != 8 && childAt2 != hw1Var.a0) {
                                    aVar4 = ((e) hw1Var).actionBar;
                                    if (childAt2 != aVar4) {
                                        if (U(childAt2)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                        } else if (childAt2 == hw1Var.A0 || childAt2 == hw1Var.y0 || (childAt2 instanceof wub)) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(am.M(10.0f), hw1Var.db + size2 + hw1Var.eb), TLObject.FLAG_30));
                                        } else if (childAt2 == hw1Var.R) {
                                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int M = am.M(10.0f);
                                            int i13 = i10 - this.T;
                                            z3 = ((e) hw1Var).inPreviewMode;
                                            childAt2.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(M, am.M((hw1Var.a0.Z0() ? 48 : i8) + 2) + (i13 - (z3 ? am.m : i8))), TLObject.FLAG_30));
                                        } else if (childAt2 == hw1Var.q3) {
                                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
                                            hw1Var.q3.setInternalPadding(am.M(12.0f) + yyVar.e() + ((int) hw1Var.Cd));
                                            childAt2.measure(makeMeasureSpec3, makeMeasureSpec4);
                                        } else if (childAt2 == hw1Var.r3) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((size2 - yyVar.e()) - ((int) hw1Var.Cd)) - am.M(12.0f), TLObject.FLAG_30));
                                        } else if (childAt2 == hw1Var.f1) {
                                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                                        } else if (hw1Var.a0.U0(childAt2)) {
                                            qz1 qz1Var = hw1Var.a0.w2;
                                            if (childAt2 == qz1Var && qz1Var != null) {
                                                i12 = qz1Var.getKeyboardHeight();
                                            }
                                            z2 = ((e) hw1Var).inBubbleMode;
                                            if (z2) {
                                                int paddingTop2 = getPaddingTop() + (i10 - this.T) + measuredHeight;
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop2, am.M(350.0f)), paddingTop2 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else if (am.E) {
                                                int paddingTop3 = getPaddingTop() + (((i10 - this.T) + measuredHeight) - am.m);
                                                if (i12 < 0) {
                                                    i12 = Math.max(Math.min(paddingTop3, am.M(350.0f)), paddingTop3 / 2);
                                                }
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
                                            } else {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt2.getLayoutParams().height, TLObject.FLAG_30));
                                            }
                                        } else {
                                            os1 os1Var = hw1Var.X1;
                                            if (childAt2 == os1Var) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) os1Var.getLayoutParams();
                                                y67 adapter = hw1Var.X1.getAdapter();
                                                if (adapter.x0 == null || adapter.i0) {
                                                    hw1Var.X1.setIgnoreLayout(true);
                                                    layoutParams.height = i10;
                                                    layoutParams.topMargin = 0;
                                                    hw1Var.X1.setIgnoreLayout(false);
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                                } else {
                                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_31));
                                                }
                                            } else if (childAt2 == hw1Var.w9.m(getContext())) {
                                                int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30);
                                                int i14 = i10 + hw1Var.db;
                                                if (keyboardHeight <= am.M(20.0f) || getLayoutParams().height >= 0 || hw1Var.sb) {
                                                    wu1 wu1Var = hw1Var.w9;
                                                    wu1Var.d0 = 0;
                                                    wu1Var.v();
                                                } else {
                                                    i14 += keyboardHeight;
                                                    wu1 wu1Var2 = hw1Var.w9;
                                                    wu1Var2.d0 = keyboardHeight;
                                                    wu1Var2.v();
                                                }
                                                childAt2.measure(makeMeasureSpec5, View.MeasureSpec.makeMeasureSpec(i14, TLObject.FLAG_30));
                                            } else if (childAt2 instanceof eb7) {
                                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i7, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - am.m) - am.n, TLObject.FLAG_30));
                                            } else if (childAt2 == hw1Var.g2) {
                                                aVar5 = ((e) hw1Var).actionBar;
                                                if (aVar5.getVisibility() == 0) {
                                                    aVar6 = ((e) hw1Var).actionBar;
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
                            if (hw1Var.S4) {
                                hw1Var.T4 = true;
                                hw1Var.O7();
                                hw1Var.Q7();
                                hw1Var.S4 = false;
                                fs1 fs1Var = hw1Var.A0;
                                fs1Var.measure(View.MeasureSpec.makeMeasureSpec(fs1Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hw1Var.A0.getMeasuredHeight(), TLObject.FLAG_30));
                                hw1Var.T4 = false;
                            }
                            i5 = hw1Var.N4;
                            if (i5 != -1) {
                                am.f3(new ae((Object) this, i5, (byte) 21));
                                hw1Var.N4 = -1;
                            }
                            e41Var = e41.x;
                            if (e41Var != null && hw1Var.fd != null) {
                                e41Var.l();
                            }
                            hw1Var.f5();
                            this.U = size2;
                        }
                    }
                }
            }
        }
        ly1 ly1Var = hw1Var.a0.M4;
        am.r(ly1Var);
        ly1Var.run();
        childCount = getChildCount();
        int i102 = paddingTop;
        measureChildWithMargins(hw1Var.a0, makeMeasureSpec, 0, i2, 0);
        z = ((e) hw1Var).inPreviewMode;
        if (z) {
        }
        this.T = 0;
        hw1Var.db = 0;
        hw1Var.eb = 0;
        if (uma.f()) {
            int i112 = hw1Var.I;
            hw1Var.db = i112;
            hw1Var.eb = i112;
        }
        i4 = 0;
        while (true) {
            int i122 = -1;
            if (i4 < childCount) {
            }
            i4++;
            i8 = 0;
        }
        if (hw1Var.S4) {
        }
        i5 = hw1Var.N4;
        if (i5 != -1) {
        }
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
        }
        hw1Var.f5();
        this.U = size2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        hw1 hw1Var = this.n0;
        em0.d(hw1Var.R8, hw1Var.fragmentView);
        hw1Var.S8.d();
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
        hw1 hw1Var = this.n0;
        hw1Var.U9 = i2;
        hw1Var.O7();
        hw1Var.Q7();
    }
}
