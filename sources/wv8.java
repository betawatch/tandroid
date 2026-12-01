// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wv8 extends vra implements oo7 {
    public final c59 m0;
    public final /* synthetic */ ProfileActivity n0;
    public boolean o0;
    public final Paint p0;
    public boolean q0;
    public final ArrayList r0;
    public final yp7 s0;
    public final /* synthetic */ ProfileActivity t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv8(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.t0 = profileActivity;
        this.n0 = profileActivity;
        this.m0 = new c59((byte) 3);
        this.p0 = new Paint();
        this.r0 = new ArrayList();
        this.s0 = new yp7((byte) 9);
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.t0;
        zu8 zu8Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        float f = profileActivity.G5;
        Paint paint3 = this.p0;
        if (f > 0.0f) {
            paint3.setColor(ctb.v0(ctb.a7, profileActivity.A0));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), profileActivity.b2(), paint3);
        }
        int i = ctb.a7;
        paint.setColor(ctb.v0(i, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(ctb.v0(i, profileActivity.A0));
            if (profileActivity.H1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.H1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.r0;
            arrayList.clear();
            boolean z = false;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = profileActivity.a.getChildAt(i2);
                profileActivity.a.getClass();
                if (RecyclerView.S(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i2));
                } else {
                    z = true;
                }
            }
            Collections.sort(arrayList, this.s0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.G1 && size > 0 && !z) {
                ((View) arrayList.get(0)).getY();
            }
            boolean z2 = false;
            for (int i3 = 0; i3 < size; i3++) {
                View view = (View) arrayList.get(i3);
                boolean z3 = view.getBackground() != null;
                profileActivity.a.getY();
                view.getY();
                if (z2 == z3) {
                    view.getAlpha();
                } else {
                    view.getAlpha();
                    z2 = z3;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (zu8Var.getAlpha() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.y0);
        } else {
            canvas2 = canvas;
        }
        if (profileActivity.x0 != null) {
            int save = canvas.save();
            canvas.translate(profileActivity.x0.getLeft(), profileActivity.x0.getTop());
            View view2 = profileActivity.x0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int max = Math.max(profileActivity.x0.getMeasuredWidth(), profileActivity.x0.getMeasuredHeight()) / 2;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((zu8Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f2 = max;
                canvas.drawCircle(f2, f2, 0.7f * f2, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas);
            canvas.restoreToCount(save);
        }
        hv8 hv8Var = profileActivity.U;
        if (hv8Var != null && hv8Var.getVisibility() == 0) {
            float alpha2 = profileActivity.U.getAlpha();
            hv8 hv8Var2 = profileActivity.U;
            if (alpha2 == 1.0f) {
                hv8Var2.draw(canvas);
            } else if (hv8Var2.getAlpha() != 0.0f) {
                canvas2.saveLayerAlpha(profileActivity.U.getLeft(), profileActivity.U.getTop(), profileActivity.U.getRight(), profileActivity.U.getBottom(), (int) (profileActivity.U.getAlpha() * 255.0f), 31);
                canvas.translate(profileActivity.U.getLeft(), profileActivity.U.getTop());
                profileActivity.U.draw(canvas);
                canvas.restore();
            }
        }
        if (profileActivity.J0) {
            return;
        }
        canvas.save();
        ru8 ru8Var = profileActivity.a;
        canvas.translate(ru8Var != null ? ru8Var.getTranslationX() : 0.0f, 0.0f);
        int v0 = ctb.v0(ctb.d6, profileActivity.A0);
        int i4 = profileActivity.P6;
        ru8 ru8Var2 = profileActivity.a;
        gl.P(canvas, this, v0, i4, ru8Var2 != null ? ru8Var2.getAlpha() : 0.0f);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zma[] zmaVarArr;
        zma zmaVar;
        ProfileActivity profileActivity = this.t0;
        fv8 fv8Var = profileActivity.Z4;
        if (fv8Var.n) {
            return fv8Var.h(motionEvent);
        }
        yv8 yv8Var = profileActivity.O;
        if (yv8Var != null && (zmaVar = (zmaVarArr = yv8Var.n0)[0]) != null && zmaVar.h.getFastScroll() != null && zmaVarArr[0].h.getFastScroll().n) {
            yv8 yv8Var2 = profileActivity.O;
            if (yv8Var2.d) {
                return yv8Var2.I(motionEvent);
            }
        }
        yv8 yv8Var3 = profileActivity.O;
        if (yv8Var3 == null || !yv8Var3.A(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.t0;
        if (profileActivity.Z4.n) {
            if (view == profileActivity.Z) {
                return true;
            }
            aVar = ((e) profileActivity).actionBar;
            if (view == aVar || view == profileActivity.s) {
                return true;
            }
        }
        if (view == profileActivity.U) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // no7
    public final void k(int i, View view) {
        this.m0.b = 0;
    }

    @Override // oo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.n0;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                tb9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            ae4.g(th, true);
            gl.d3(new vv8(this, b));
        }
    }

    @Override // no7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.n0.N4 != -1 && i == 2;
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.t0;
        profileActivity.H0 = true;
        tl tlVar = profileActivity.G;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = profileActivity.H;
        if (tlVar2 != null) {
            tlVar2.a();
        }
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.t0;
        profileActivity.H0 = false;
        tl tlVar = profileActivity.G;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = profileActivity.H;
        if (tlVar2 != null) {
            tlVar2.b();
        }
    }

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.t0;
        profileActivity.r6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.F1();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03af  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        a aVar;
        boolean z;
        int measuredWidth;
        int max;
        int i3;
        View view;
        a aVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        char c;
        int measuredWidth2;
        int max2;
        a aVar3;
        a aVar4;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        ProfileActivity profileActivity = this.t0;
        HashMap hashMap = profileActivity.Z1;
        aVar = ((e) profileActivity).actionBar;
        int i8 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? gl.m : 0);
        ru8 ru8Var = profileActivity.a;
        if (ru8Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ru8Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        tb9 tb9Var = profileActivity.b;
        if (tb9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tb9Var.getLayoutParams();
            if (layoutParams2.topMargin != i8) {
                layoutParams2.topMargin = i8;
            }
        }
        int size = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        if (profileActivity.D0 == getMeasuredWidth() && profileActivity.E0 == getMeasuredHeight()) {
            z = false;
        } else {
            int i9 = profileActivity.D0;
            z = (i9 == 0 || i9 == getMeasuredWidth()) ? false : true;
            profileActivity.F0 = 0;
            int i10 = profileActivity.d.e.O2;
            profileActivity.D0 = getMeasuredWidth();
            profileActivity.E0 = getMeasuredHeight();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(profileActivity.a.getMeasuredHeight(), 0);
            hashMap.clear();
            for (int i11 = 0; i11 < i10; i11++) {
                int d = profileActivity.d.d(i11);
                hashMap.put(Integer.valueOf(i11), Integer.valueOf(profileActivity.F0));
                if (d == 13) {
                    profileActivity.F0 = profileActivity.a.getMeasuredHeight() + profileActivity.F0;
                } else {
                    yc9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.F0 = view2.getMeasuredHeight() + profileActivity.F0;
                }
            }
            z7b z7bVar = profileActivity.P;
            if (z7bVar != null) {
                ((FrameLayout.LayoutParams) z7bVar.getLayoutParams()).topMargin = profileActivity.c2() + gl.m;
            }
        }
        boolean z3 = profileActivity.r5;
        if (!z3 && ((z2 = profileActivity.n1) || (profileActivity.G1 && profileActivity.J1 == 2))) {
            this.o0 = true;
            if (z2) {
                rqa rqaVar = profileActivity.U0;
                if (rqaVar != null) {
                    rqaVar.setAlpha(0.0f);
                    profileActivity.U0.setEnabled(false);
                    profileActivity.U0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                ry9 ry9Var = profileActivity.L;
                if (ry9Var != null) {
                    ry9Var.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                k53 k53Var = profileActivity.J;
                if (k53Var != null) {
                    k53Var.a(1.0f);
                }
                k53 k53Var2 = profileActivity.K;
                if (k53Var2 != null) {
                    k53Var2.a(1.0f);
                }
                profileActivity.M3(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.K(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.L(-1, false);
                pw8 pw8Var = profileActivity.N;
                pw8Var.F = true;
                pw8Var.setVisibility(0);
                profileActivity.N.e(false, 1.0f);
                profileActivity.f0.setForegroundAlpha(1.0f);
                profileActivity.Y.setVisibility(4);
                profileActivity.o0.L();
                profileActivity.o0.setVisibility(0);
                yw8 yw8Var = profileActivity.F6;
                if (yw8Var != null) {
                    yw8Var.a(603979775);
                }
                dv8 dv8Var = profileActivity.v0;
                if (dv8Var != null) {
                    dv8Var.setExpandProgress(1.0f);
                }
                yy8 yy8Var = profileActivity.w0;
                if (yy8Var != null) {
                    yy8Var.setExpandProgress(1.0f);
                }
                st8 st8Var = profileActivity.a0;
                if (st8Var != null) {
                    st8Var.setParentExpanded(1.0f);
                }
                profileActivity.p3(1.0f);
                lz8 lz8Var = profileActivity.c0;
                if (lz8Var != null) {
                    lz8Var.setParentExpanded(1.0f);
                }
                i0b i0bVar = profileActivity.T;
                if (i0bVar != null) {
                    i0bVar.setParentExpanded(1.0f);
                }
                c = 0;
                profileActivity.n1 = false;
                profileActivity.J3();
            } else {
                c = 0;
            }
            profileActivity.D1();
            profileActivity.p2 = true;
            profileActivity.q2 = true;
            nr7 e = nr7.e();
            Object[] objArr = new Object[1];
            objArr[c] = Boolean.TRUE;
            e.k(nr7.u4, objArr);
            if (profileActivity.T0 != null) {
                boolean p2 = profileActivity.p2();
                rqa rqaVar2 = profileActivity.T0;
                if (p2) {
                    rqaVar2.u(21);
                } else {
                    rqaVar2.S(21);
                }
                if (profileActivity.r0 != null) {
                    profileActivity.T0.S(34);
                    profileActivity.T0.S(35);
                    profileActivity.T0.u(31);
                }
            }
            profileActivity.m2 = 1.0f;
            if (profileActivity.o2) {
                measuredWidth2 = profileActivity.c2() + i8;
                max2 = 0;
            } else {
                measuredWidth2 = profileActivity.a.getMeasuredWidth() + profileActivity.W1();
                max2 = Math.max(0, getMeasuredHeight() - ((profileActivity.c2() + profileActivity.F0) + i8));
            }
            if (profileActivity.E1 != 0) {
                max2 += gl.M(48.0f) + gl.n;
                profileActivity.a.setBottomGlowOffset(gl.M(48.0f) + gl.n);
            } else {
                profileActivity.a.setBottomGlowOffset(0);
            }
            float f = measuredWidth2 - i8;
            profileActivity.S1 = f;
            if (profileActivity.J1 == 0) {
                profileActivity.Q1 = f;
            }
            profileActivity.c.g1(0, -i8);
            profileActivity.a.setPadding(0, measuredWidth2, 0, max2);
            measureChildWithMargins(profileActivity.a, i, 0, i2, 0);
            ru8 ru8Var2 = profileActivity.a;
            ru8Var2.layout(0, i8, ru8Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.o0 = false;
        } else if (z3 && !profileActivity.G1 && !profileActivity.X4) {
            this.o0 = true;
            if (profileActivity.J0 || !(profileActivity.o2 || gl.P1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.W1();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.c2() + profileActivity.F0) + i8));
            } else {
                measuredWidth = profileActivity.c2();
                max = 0;
            }
            if (profileActivity.E1 != 0) {
                max += gl.M(48.0f) + gl.n;
                profileActivity.a.setBottomGlowOffset(gl.M(48.0f) + gl.n);
            } else {
                profileActivity.a.setBottomGlowOffset(0);
            }
            int paddingTop = profileActivity.a.getPaddingTop();
            int i12 = 0;
            while (true) {
                if (i12 >= profileActivity.a.getChildCount()) {
                    i3 = -1;
                    view = null;
                    break;
                } else {
                    i3 = RecyclerView.S(profileActivity.a.getChildAt(i12));
                    if (i3 != -1) {
                        view = profileActivity.a.getChildAt(i12);
                        break;
                    }
                    i12++;
                }
            }
            if (view == null && (view = profileActivity.a.getChildAt(0)) != null) {
                ru8 ru8Var3 = profileActivity.a;
                View G = ru8Var3.G(view);
                yc9 U = G != null ? ru8Var3.U(G) : null;
                i3 = U.b();
                if (i3 == -1 && (i3 = U.g) == -1) {
                    i3 = U.c;
                }
            }
            int top = view != null ? view.getTop() : measuredWidth;
            aVar2 = ((e) profileActivity).actionBar;
            if ((aVar2.o0 || profileActivity.r1) && (i4 = profileActivity.N4) >= 0) {
                profileActivity.c.g1(i4, -measuredWidth);
            } else {
                if (profileActivity.Y4 || paddingTop != measuredWidth) {
                    int i13 = profileActivity.r6;
                    if (i13 >= 0) {
                        profileActivity.c.g1(i13, profileActivity.s6 - measuredWidth);
                    } else if ((z && profileActivity.p2) || view == null) {
                        i6 = 0;
                        profileActivity.c.g1(0, profileActivity.c2() - measuredWidth);
                        i5 = i6;
                        if (paddingTop == measuredWidth || profileActivity.a.getPaddingBottom() != max) {
                            profileActivity.a.setPadding(i6, measuredWidth, i6, max);
                            i7 = 1;
                        } else {
                            i7 = i5;
                        }
                        if (i7 != 0) {
                            measureChildWithMargins(profileActivity.a, i, 0, i2, 0);
                            try {
                                ru8 ru8Var4 = profileActivity.a;
                                ru8Var4.layout(0, i8, ru8Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                ae4.g(e2, true);
                            }
                        }
                        this.o0 = false;
                    } else {
                        if (i3 == 0 && !profileActivity.p2 && top > profileActivity.c2()) {
                            top = profileActivity.c2();
                        }
                        profileActivity.c.g1(i3, top - measuredWidth);
                    }
                }
                i6 = 0;
                i5 = i6;
                if (paddingTop == measuredWidth) {
                }
                profileActivity.a.setPadding(i6, measuredWidth, i6, max);
                i7 = 1;
                if (i7 != 0) {
                }
                this.o0 = false;
            }
            i5 = 1;
            i6 = 0;
            if (paddingTop == measuredWidth) {
            }
            profileActivity.a.setPadding(i6, measuredWidth, i6, max);
            i7 = 1;
            if (i7 != 0) {
            }
            this.o0 = false;
        }
        boolean z4 = size > View.MeasureSpec.getSize(i);
        if (z4 != this.q0) {
            post(new vv8(this, (byte) 0));
            this.q0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.t0;
        fl0.d(profileActivity.Q6, profileActivity.fragmentView);
        profileActivity.R6.d();
    }

    @Override // no7
    public final void q(View view, View view2, int i, int i2) {
        this.m0.b = i;
    }

    @Override // no7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        tb9 currentListView;
        int K0;
        ProfileActivity profileActivity = this.n0;
        if (view == profileActivity.a) {
            if (profileActivity.N4 == -1 || !profileActivity.Q) {
                return;
            }
            aVar = ((e) profileActivity).actionBar;
            boolean z = aVar.o0;
            int top = profileActivity.O.getTop();
            boolean z2 = false;
            if (i2 >= 0) {
                if (z) {
                    tb9 currentListView2 = profileActivity.O.getCurrentListView();
                    iArr[1] = i2;
                    if (top > 0) {
                        iArr[1] = 0;
                    }
                    if (currentListView2 == null || (i4 = iArr[1]) <= 0) {
                        return;
                    }
                    currentListView2.scrollBy(0, i4);
                    return;
                }
                return;
            }
            if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((b86) currentListView.getLayoutManager()).K0()) != -1) {
                yc9 L = currentListView.L(K0);
                int top2 = L != null ? L.a.getTop() : -1;
                int paddingTop = currentListView.getPaddingTop();
                if (top2 != paddingTop || K0 != 0) {
                    iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
                    currentListView.scrollBy(0, i2);
                    z2 = true;
                }
            }
            if (z) {
                if (z2 || top >= 0) {
                    iArr[1] = i2;
                } else {
                    iArr[1] = i2 - Math.max(top, i2);
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.o0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // no7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
