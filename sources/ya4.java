// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ya4 extends FrameLayout implements qrb {
    public int E;
    public final trb a;
    public int b;
    public final ap7 c;
    public final FrameLayout d;
    public final ni2 e;
    public final yg7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ya4(Context context, ap7 ap7Var, trb trbVar, yg7 yg7Var) {
        super(context);
        int i;
        this.E = -1;
        this.c = ap7Var;
        this.f = yg7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(ap7Var, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = hl.M(20.0f);
        int i2 = xrb.d6;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i2, trbVar));
        rsb M2 = vsb.M(i2);
        frameLayout.setBackground(b0);
        vsb.j(frameLayout, b0, M2, null, trbVar);
        frameLayout.setElevation(hl.M(4.0f));
        addView(frameLayout, rwe.e(40, 40, 49));
        ni2 ni2Var = new ni2(context);
        this.e = ni2Var;
        float f = ni2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        li2 li2Var = ni2Var.a;
        li2Var.h = f2;
        li2Var.b.setStrokeWidth(f2);
        li2Var.q = 7.5f * f;
        li2Var.a(0);
        li2Var.r = (int) (10.0f * f);
        li2Var.s = (int) (5.0f * f);
        ni2Var.invalidateSelf();
        float M3 = hl.M(2.25f);
        li2Var.h = M3;
        li2Var.b.setStrokeWidth(M3);
        ni2Var.invalidateSelf();
        this.a = trbVar;
        int v0 = xrb.v0(xrb.Fi, trbVar);
        this.b = v0;
        li2Var.i = new int[]{v0};
        li2Var.a(0);
        li2Var.a(0);
        ni2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ni2Var);
        frameLayout.addView(imageView, rwe.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = xd6.M0(2131746059, null);
        g44 g44Var = new g44(this, yg7Var, (byte) 1);
        ArrayList f3 = hlc.f(ap7Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = hlc.d;
                    if (i5 >= 32 || i4 != -1) {
                        break;
                    }
                    int i6 = iArr[i5];
                    boolean z = true;
                    for (int i7 = 0; i7 < f3.size(); i7++) {
                        z &= ((s4) f3.get(i7)).a() != i6;
                    }
                    if (z) {
                        i4 = i6;
                    }
                    i5++;
                }
                i = i4;
            } else {
                if (TextUtils.equals(M0, ((AccessibilityNodeInfo.AccessibilityAction) ((s4) f3.get(i3)).a).getLabel())) {
                    i = ((s4) f3.get(i3)).a();
                    break;
                }
                i3++;
            }
        }
        if (i != -1) {
            s4 s4Var = new s4(null, i, M0, g44Var, null);
            View.AccessibilityDelegate e = hlc.e(ap7Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            hlc.l(ap7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = hlc.f(ap7Var);
            int i8 = 0;
            while (true) {
                if (i8 >= f4.size()) {
                    break;
                }
                if (((s4) f4.get(i8)).a() == a) {
                    f4.remove(i8);
                    break;
                }
                i8++;
            }
            hlc.f(ap7Var).add(s4Var);
            hlc.h(0, ap7Var);
        }
        b();
    }

    public final void a(boolean z) {
        this.w = false;
        this.x = false;
        this.E = -1;
        getParent().requestDisallowInterceptTouchEvent(false);
        if (!z) {
            setRefreshing(false);
        } else {
            setRefreshing(true);
            this.f.run();
        }
    }

    public final void b() {
        FrameLayout frameLayout = this.d;
        frameLayout.setVisibility(4);
        frameLayout.setTranslationY(-hl.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            ni2 ni2Var = this.e;
            if (ni2Var.d.isRunning()) {
                return;
            }
            ni2Var.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.e.stop();
        this.d.animate().cancel();
        this.c.animate().cancel();
        this.w = false;
        this.x = false;
        this.E = -1;
        if (!this.y) {
            b();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r0 != 3) goto L35;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        ap7 ap7Var = this.c;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.E);
                    if (this.w && findPointerIndex >= 0) {
                        float x = motionEvent.getX(findPointerIndex) - this.n;
                        float y = motionEvent.getY(findPointerIndex) - this.r;
                        float abs = Math.abs(x);
                        float f = this.h;
                        if ((abs > f && Math.abs(x) > Math.abs(y)) || y < (-r6)) {
                            this.w = false;
                        } else if (y > f && y > Math.abs(x) && !ap7Var.canScrollVertically(-1)) {
                            this.x = true;
                            getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    }
                }
            }
            this.w = false;
            this.E = -1;
        } else {
            this.E = motionEvent.getPointerId(0);
            this.n = motionEvent.getX();
            this.r = motionEvent.getY();
            this.w = (this.y || ap7Var.canScrollVertically(-1)) ? false : true;
            this.x = false;
        }
        return this.x;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x) {
            return super.onTouchEvent(motionEvent);
        }
        int findPointerIndex = motionEvent.findPointerIndex(this.E);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            a(this.s >= ((float) hl.M(72.0f)));
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3 && actionMasked != 5 && actionMasked != 6) {
                return true;
            }
            a(false);
            return true;
        }
        if (findPointerIndex < 0) {
            a(false);
            return true;
        }
        this.s = Math.min(hl.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / hl.M(48.0f)));
        frameLayout.setTranslationY((this.s - hl.M(40.0f)) / 2.0f);
        ap7 ap7Var = this.c;
        ap7Var.animate().cancel();
        ap7Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / hl.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        ni2 ni2Var = this.e;
        li2 li2Var = ni2Var.a;
        li2 li2Var2 = ni2Var.a;
        if (!li2Var.n) {
            li2Var.n = true;
        }
        ni2Var.invalidateSelf();
        if (max != li2Var2.p) {
            li2Var2.p = max;
        }
        ni2Var.invalidateSelf();
        li2Var2.e = 0.0f;
        li2Var2.f = 0.8f * max;
        ni2Var.invalidateSelf();
        li2Var2.g = dp1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - hl.M(72.0f)) / hl.M(80.0f));
        ni2Var.invalidateSelf();
        return true;
    }

    public void setIndicatorTop(int i) {
        FrameLayout frameLayout = this.d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.topMargin == i) {
            return;
        }
        layoutParams.topMargin = i;
        frameLayout.requestLayout();
    }

    public void setRefreshing(boolean z) {
        boolean z2 = this.y;
        this.y = z;
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        ap7 ap7Var = this.c;
        ap7Var.animate().cancel();
        if (!z) {
            ap7Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-hl.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new xw3((Object) this, (byte) 13)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(hl.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        ap7Var.animate().translationY(hl.M(72.0f)).setDuration(180L).start();
    }

    @Override // qrb
    public final void updateColors() {
        ni2 ni2Var = this.e;
        if (ni2Var != null) {
            try {
                int v0 = xrb.v0(xrb.Fi, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    int[] iArr = {v0};
                    li2 li2Var = ni2Var.a;
                    li2Var.i = iArr;
                    li2Var.a(0);
                    li2Var.a(0);
                    ni2Var.invalidateSelf();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
