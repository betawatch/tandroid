// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x08 extends yuc implements th4, eh4 {
    public static final /* synthetic */ int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final /* synthetic */ c18 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final r18 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x08(c18 c18Var, Context context, int i, e eVar, xg xgVar, ri riVar) {
        super(context, r2, r3, false, eVar, xgVar, riVar, r8);
        int i2;
        int i3;
        h8c h8cVar;
        h8c h8cVar2;
        this.F3 = c18Var;
        i2 = ((e) c18Var).currentAccount;
        i3 = ((e) c18Var).classGuid;
        h8cVar = ((e) c18Var).resourceProvider;
        this.t3 = -1.0f;
        h8cVar2 = ((e) c18Var).resourceProvider;
        this.u3 = new r18(c18Var, h8cVar2, new xs6(this, (byte) 22));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        w08 w08Var = new w08(this, i);
        this.i3 = w08Var;
        setLayoutManager(w08Var);
    }

    public static float Z1(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                f += motionEvent.getY(i3);
                i2++;
            }
        }
        if (i2 > 0) {
            return f / i2;
        }
        return 0.0f;
    }

    public static float a2(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        float f2 = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                if (i2 != 0) {
                    return (float) Math.hypot(motionEvent.getX(i3) - f, motionEvent.getY(i3) - f2);
                }
                f = motionEvent.getX(i3);
                f2 = motionEvent.getY(i3);
                i2++;
            }
        }
        return 0.0f;
    }

    @Override // uo9
    public final boolean O0(View view, float f, float f2) {
        if (!(view instanceof xh4)) {
            return true;
        }
        xh4 xh4Var = (xh4) view;
        oh4 oh4Var = xh4Var.O;
        return xh4Var.h0 <= 0.0f || oh4Var.getVisibility() != 0 || f2 < ((float) oh4Var.getTop()) || f2 > ((float) oh4Var.getBottom());
    }

    public final void T1() {
        int childCount;
        float top;
        c18 c18Var = this.F3;
        boolean c1 = c18Var.c1();
        if ((c1 || this.w3) && (childCount = getChildCount()) != 0) {
            if (!c1) {
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).setTranslationY(0.0f);
                }
                this.w3 = false;
                return;
            }
            u08 u08Var = c18Var.b0[this.q3];
            View m = (u08Var == null || !u08Var.c) ? null : this.i3.m(u08Var.e);
            if (m != null) {
                top = (u08Var.a - Math.round(r0)) + m.getTop();
            } else {
                m = getChildAt(0);
                top = m.getTop();
            }
            int indexOfChild = indexOfChild(m);
            float f = top;
            for (int i2 = indexOfChild; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                childAt.setTranslationY(f - childAt.getTop());
                f += c18.Z0(childAt, -1.0f);
            }
            for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
                View childAt2 = getChildAt(i3);
                top -= c18.Z0(childAt2, -1.0f);
                childAt2.setTranslationY(top - childAt2.getTop());
            }
            this.w3 = true;
        }
    }

    public final boolean U1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.z3 = false;
            this.y3 = false;
            this.x3 = false;
            return false;
        }
        int i = this.q3;
        c18 c18Var = this.F3;
        if (actionMasked != 5 || this.x3 || motionEvent.getPointerCount() != 2 || this.r3 || c18Var.b1(i)) {
            if (this.x3) {
                VelocityTracker velocityTracker = this.E3;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (actionMasked == 5) {
                    if (motionEvent.getPointerCount() == 2 && !this.z3) {
                        W1(motionEvent, -1, true);
                        return true;
                    }
                    if (this.z3) {
                        W1(motionEvent, -1, false);
                        return true;
                    }
                } else if (actionMasked != 2 || motionEvent.getPointerCount() < 2) {
                    if (actionMasked == 6) {
                        if (motionEvent.getPointerCount() == 2) {
                            X1(motionEvent);
                            return true;
                        }
                        if (this.z3) {
                            W1(motionEvent, motionEvent.getActionIndex(), false);
                            return true;
                        }
                    } else if (actionMasked == 1 || actionMasked == 3) {
                        X1(motionEvent);
                        this.x3 = false;
                        VelocityTracker velocityTracker2 = this.E3;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.E3 = null;
                        }
                    }
                } else if (this.z3) {
                    if (a2(-1, motionEvent) > 0.0f) {
                        float y = xyb.y(this.B3, (float) (Math.log(r0 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Z1 = Z1(-1, motionEvent) + this.C3;
                        u08 u08Var = c18Var.b0[i];
                        if (u08Var != null && u08Var.h && u08Var.i != Z1) {
                            z = true;
                        }
                        if (z) {
                            u08Var.i = Z1;
                        }
                        z08 z08Var = c18Var.Y;
                        if (z08Var.a != y) {
                            z08Var.c(y);
                            return true;
                        }
                        if (z) {
                            c18Var.t0(i);
                            return true;
                        }
                    }
                }
                return true;
            }
        } else if (a2(-1, motionEvent) >= cn.M(16.0f)) {
            this.x3 = true;
            I0();
            P0(true);
            getParent().requestDisallowInterceptTouchEvent(true);
            W1(motionEvent, -1, true);
            return true;
        }
        return false;
    }

    public final void V1(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float f = xo6.a0 ? -1.0f : 1.0f;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z = xo6.a0;
            motionEvent.getX();
            if (z) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
            return;
        }
        if (actionMasked != 2) {
            if ((actionMasked == 1 || actionMasked == 3) && this.r3) {
                this.r3 = false;
                throw null;
            }
            return;
        }
        float x = (motionEvent.getX() - 0.0f) * f;
        motionEvent.getY();
        if (this.r3) {
            float M = cn.M(88.0f);
            float max = Math.max(0.0f, x);
            if (max > M) {
                max = rl4.z(max, M, 0.3f, M);
            }
            boolean z2 = max >= M;
            if (z2 == this.s3) {
                throw null;
            }
            this.s3 = z2;
            if (!z2) {
                throw null;
            }
            this.F3.V0();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(MotionEvent motionEvent, int i, boolean z) {
        y08[] y08VarArr;
        u08 u08Var;
        VelocityTracker velocityTracker;
        float f;
        float Z1 = Z1(i, motionEvent);
        c18 c18Var = this.F3;
        z08 z08Var = c18Var.Y;
        u08[] u08VarArr = c18Var.b0;
        int i2 = this.q3;
        if (z) {
            z08Var.c(z08Var.a);
            int i3 = 0;
            while (true) {
                y08VarArr = c18Var.b;
                if (i3 >= y08VarArr.length) {
                    break;
                }
                if (i3 != i2) {
                    u08VarArr[i3] = c18Var.A0(i3);
                }
                i3++;
            }
            x08 x08Var = y08VarArr[i2].h;
            if (x08Var != null) {
                float f2 = Float.MAX_VALUE;
                View view = null;
                for (int i4 = 0; i4 < x08Var.getChildCount(); i4++) {
                    View childAt = x08Var.getChildAt(i4);
                    if (RecyclerView.U(childAt) != -1) {
                        float translationY = childAt.getTranslationY() + childAt.getTop();
                        float Z0 = c18.Z0(childAt, -1.0f) + translationY;
                        float f3 = Z1 < translationY ? translationY - Z1 : Z1 > Z0 ? Z1 - Z0 : 0.0f;
                        if (f3 < f2) {
                            f2 = f3;
                            view = childAt;
                        }
                    }
                }
                if (view != null) {
                    float translationY2 = view.getTranslationY() + view.getTop();
                    float Z02 = c18.Z0(view, -1.0f);
                    u08Var = new u08();
                    u08Var.h = true;
                    u08Var.e = RecyclerView.U(view);
                    u08Var.i = Z1;
                    u08Var.j = Z02 > 0.0f ? ax2.j(Z1, translationY2, Z02, 1.0f, 0.0f) : 0.0f;
                    u08Var.k = z08Var.a;
                    u08Var.l = translationY2;
                    u08Var.m = translationY2 + Z02;
                    y08 y08Var = y08VarArr[i2];
                    int[] iArr = new int[2];
                    y08Var.h.getLocationInWindow(iArr);
                    float f4 = iArr[1];
                    float R0 = c18Var.R0();
                    View view2 = c18Var.fragmentView;
                    if (view2 != null) {
                        view2.getLocationInWindow(iArr);
                        f = (iArr[1] - f4) + R0;
                    } else {
                        f = R0 - f4;
                    }
                    a18 a18Var = y08Var.l;
                    LinearLayout linearLayout = y08Var.m;
                    if (a18Var != null && linearLayout != null && Boolean.TRUE.equals(y08Var.p) && linearLayout.isAttachedToWindow()) {
                        a18Var.getLocationInWindow(iArr);
                        f = Math.max(f, ((((((a18Var.getScaleY() - 1.0f) * a18Var.getHeight()) / 2.0f) + (iArr[1] - a18Var.getTranslationY())) + linearLayout.getTop()) + linearLayout.getHeight()) - f4);
                    }
                    u08Var.n = f + cn.M(6.0f);
                    u08Var.o = x08Var.getHeight() - x08Var.getPaddingBottom();
                    if (u08Var == null) {
                        u08Var = c18Var.A0(i2);
                    }
                    u08VarArr[i2] = u08Var;
                    this.C3 = 0.0f;
                    velocityTracker = this.E3;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.E3 = velocityTracker;
                    }
                    velocityTracker.clear();
                    this.E3.addMovement(motionEvent);
                    this.D3 = a2(i, motionEvent);
                }
            }
            u08Var = null;
            if (u08Var == null) {
            }
            u08VarArr[i2] = u08Var;
            this.C3 = 0.0f;
            velocityTracker = this.E3;
            if (velocityTracker == null) {
            }
            velocityTracker.clear();
            this.E3.addMovement(motionEvent);
            this.D3 = a2(i, motionEvent);
        } else {
            u08 u08Var2 = u08VarArr[i2];
            this.C3 = (u08Var2 == null || !u08Var2.h) ? 0.0f : u08Var2.i - Z1;
        }
        this.z3 = true;
        this.A3 = Math.max(cn.M(16.0f), a2(i, motionEvent));
        this.B3 = z08Var.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c7, code lost:
    
        if (r7 > 0.5f) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c9, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
    
        if (r7 < 0.5f) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        boolean z2;
        c18 c18Var = this.F3;
        z08 z08Var = c18Var.Y;
        if (!this.z3) {
            return;
        }
        this.z3 = false;
        if (this.E3 != null && motionEvent.getPointerCount() >= 2) {
            this.E3.computeCurrentVelocity(1000);
            int pointerId = motionEvent.getPointerId(0);
            int pointerId2 = motionEvent.getPointerId(1);
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            float hypot = (float) Math.hypot(x, y);
            if (hypot > 0.0f) {
                f = y50.A(this.E3.getYVelocity(pointerId2) - this.E3.getYVelocity(pointerId), y, (this.E3.getXVelocity(pointerId2) - this.E3.getXVelocity(pointerId)) * x, hypot);
                float max = Math.max(cn.M(16.0f), a2(-1, motionEvent));
                float f3 = (float) ((f / max) / 0.7884573820386862d);
                float f4 = z08Var.b;
                float f5 = f4 <= 0.5f ? -1.0f : 1.0f;
                float f6 = (z08Var.a - f4) * f5;
                f2 = f * f5;
                float f7 = (max - this.D3) * f5;
                if (f2 >= cn.M(300.0f) ? f2 <= (-cn.M(300.0f)) || f6 < 0.35f : f7 < cn.M(12.0f) && f6 < 0.35f) {
                }
                z2 = z == c18Var.X;
                float f8 = z ? 1.0f : 0.0f;
                if (!z2) {
                    f8 = z08Var.b;
                }
                if (z08Var.f) {
                    z08Var.a(f8);
                } else {
                    z08Var.f = false;
                    if (z08Var.a == f8) {
                        z08Var.b = f8;
                        z08Var.g.C1();
                    } else {
                        z08Var.a(f8);
                        g9b g9bVar = z08Var.c;
                        if (g9bVar.f) {
                            g9bVar.a = f3;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                c18Var.O0();
                c18Var.W1(z, true);
                return;
            }
        }
        f = 0.0f;
        float max2 = Math.max(cn.M(16.0f), a2(-1, motionEvent));
        float f32 = (float) ((f / max2) / 0.7884573820386862d);
        float f42 = z08Var.b;
        if (f42 <= 0.5f) {
        }
        float f62 = (z08Var.a - f42) * f5;
        f2 = f * f5;
        float f72 = (max2 - this.D3) * f5;
        if (f2 >= cn.M(300.0f)) {
        }
        if (z == c18Var.X) {
        }
        if (z) {
        }
        if (!z2) {
        }
        if (z08Var.f) {
        }
        if (z2) {
        }
    }

    public final boolean Y1(fi7 fi7Var, ClickableSpan clickableSpan) {
        String url;
        String str;
        c18 c18Var = this.F3;
        ej4 ej4Var = c18Var.e0;
        boolean z = clickableSpan instanceof otc;
        TLRPC.User a2 = z ? c18Var.getMessagesController().a2(Utilities.A(((otc) clickableSpan).getURL())) : null;
        if (z) {
            if (a2 != null) {
                url = "@";
            }
            return true;
        }
        url = (!(clickableSpan instanceof URLSpan) || (clickableSpan instanceof lx4)) ? null : ((URLSpan) clickableSpan).getURL();
        String b = naf.b(url, url != null && m31.h(url));
        boolean z2 = b != null && ej4Var.b != null && url.equals(c18Var.f0) && SystemClock.uptimeMillis() - ej4Var.c < 1000;
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str = "open_iv";
                b = null;
            } else {
                str = "open_link";
            }
            c18Var.x0(c18Var.M0(this.q3, fi7Var, str, b), false, equals ? m31.C(Uri.parse(url)).toString() : null);
            c18Var.f0 = url;
        }
        if (!z) {
            return false;
        }
        if (!z2) {
            c18Var.getMessagesController().N3(a2, null, c18Var, 0);
        }
        return true;
    }

    @Override // yuc, uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c18 c18Var;
        gu1 gu1Var;
        int i = this.q3;
        if (i != 2 && (gu1Var = (c18Var = this.F3).x) != null && i == gu1Var.getCurrentPosition()) {
            float U1 = c18Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                c18Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (!z && (view instanceof xh4) && ((xh4) view).U0) {
            return false;
        }
        if (!z && (view instanceof gh4) && ((gh4) view).S) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView
    public final void k0(View view) {
        super.k0(view);
        if (!(view instanceof xh4)) {
            if (view instanceof gh4) {
                ((gh4) view).p();
                return;
            }
            return;
        }
        xh4 xh4Var = (xh4) view;
        if (xh4Var.J0 != yxa.S0) {
            fi7 fi7Var = xh4Var.U;
            if (fi7Var != null) {
                xh4Var.x(fi7Var, xh4Var.V);
            } else {
                xh4Var.a();
            }
        }
        xh4Var.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void l0(View view) {
        if (this.w3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o(Canvas canvas, View view, long j) {
        this.v3 = true;
        drawChild(canvas, view, j);
        this.v3 = false;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (U1(motionEvent)) {
            return true;
        }
        V1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        T1();
        Rect rect = this.I1;
        if (rect.isEmpty() || (view = this.H1) == null || view.getParent() != this) {
            return;
        }
        rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
        l4a l4aVar = this.F1;
        if (l4aVar != null) {
            l4aVar.setBounds(rect);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!U1(motionEvent)) {
            if (this.r3) {
                V1(motionEvent);
                return true;
            }
            if (motionEvent.getActionMasked() != 0) {
                V1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
        if (!this.y3) {
            this.y3 = true;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        return true;
    }
}
