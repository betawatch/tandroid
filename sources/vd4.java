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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class vd4 extends FrameLayout implements vxb {
    public int E;
    public final yxb a;
    public int b;
    public final ht7 c;
    public final FrameLayout d;
    public final ok2 e;
    public final ji7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public vd4(Context context, ht7 ht7Var, yxb yxbVar, ji7 ji7Var) {
        super(context);
        int i;
        this.E = -1;
        this.c = ht7Var;
        this.f = ji7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(ht7Var, h3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = bm.M(20.0f);
        int i2 = cyb.X5;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        frameLayout.setBackground(Y);
        ezb.j(frameLayout, Y, M2, null, yxbVar);
        frameLayout.setElevation(bm.M(4.0f));
        addView(frameLayout, h3f.e(40, 40, 49));
        ok2 ok2Var = new ok2(context);
        this.e = ok2Var;
        float f = ok2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        mk2 mk2Var = ok2Var.a;
        mk2Var.h = f2;
        mk2Var.b.setStrokeWidth(f2);
        mk2Var.q = 7.5f * f;
        mk2Var.a(0);
        mk2Var.r = (int) (10.0f * f);
        mk2Var.s = (int) (5.0f * f);
        ok2Var.invalidateSelf();
        float M3 = bm.M(2.25f);
        mk2Var.h = M3;
        mk2Var.b.setStrokeWidth(M3);
        ok2Var.invalidateSelf();
        this.a = yxbVar;
        int u0 = cyb.u0(cyb.xi, yxbVar);
        this.b = u0;
        mk2Var.i = new int[]{u0};
        mk2Var.a(0);
        mk2Var.a(0);
        ok2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ok2Var);
        frameLayout.addView(imageView, h3f.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = hi6.M0(2131745982, null);
        u64 u64Var = new u64((bt7) this, ji7Var, (byte) 1);
        ArrayList f3 = rrc.f(ht7Var);
        int i3 = 0;
        while (true) {
            if (i3 >= f3.size()) {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = rrc.d;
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
            s4 s4Var = new s4(null, i, M0, u64Var, null);
            View.AccessibilityDelegate e = rrc.e(ht7Var);
            r4 r4Var = e != null ? e instanceof q4 ? ((q4) e).a : new r4(e) : null;
            rrc.l(ht7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = rrc.f(ht7Var);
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
            rrc.f(ht7Var).add(s4Var);
            rrc.h(0, ht7Var);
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
        frameLayout.setTranslationY(-bm.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            ok2 ok2Var = this.e;
            if (ok2Var.d.isRunning()) {
                return;
            }
            ok2Var.start();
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
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        ht7 ht7Var = this.c;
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
                        } else if (y > f && y > Math.abs(x) && !ht7Var.canScrollVertically(-1)) {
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
            this.w = (this.y || ht7Var.canScrollVertically(-1)) ? false : true;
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
            a(this.s >= ((float) bm.M(72.0f)));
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
        this.s = Math.min(bm.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(Math.min(1.0f, this.s / bm.M(48.0f)));
        frameLayout.setTranslationY((this.s - bm.M(40.0f)) / 2.0f);
        ht7 ht7Var = this.c;
        ht7Var.animate().cancel();
        ht7Var.setTranslationY(this.s);
        float max = (Math.max(Math.min(1.0f, this.s / bm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
        ok2 ok2Var = this.e;
        mk2 mk2Var = ok2Var.a;
        mk2 mk2Var2 = ok2Var.a;
        if (!mk2Var.n) {
            mk2Var.n = true;
        }
        ok2Var.invalidateSelf();
        if (max != mk2Var2.p) {
            mk2Var2.p = max;
        }
        ok2Var.invalidateSelf();
        mk2Var2.e = 0.0f;
        mk2Var2.f = 0.8f * max;
        ok2Var.invalidateSelf();
        mk2Var2.g = ds1.j(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - bm.M(72.0f)) / bm.M(80.0f));
        ok2Var.invalidateSelf();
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
        ht7 ht7Var = this.c;
        ht7Var.animate().cancel();
        if (!z) {
            ht7Var.animate().translationY(0.0f).setDuration(180L).start();
            frameLayout.animate().translationY(-bm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new vy3((Object) this, (byte) 16)).start();
            return;
        }
        frameLayout.setVisibility(0);
        if (!z2) {
            this.e.start();
        }
        frameLayout.animate().translationY(bm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
        ht7Var.animate().translationY(bm.M(72.0f)).setDuration(180L).start();
    }

    @Override // vxb
    public final void updateColors() {
        ok2 ok2Var = this.e;
        if (ok2Var != null) {
            try {
                int u0 = cyb.u0(cyb.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    mk2 mk2Var = ok2Var.a;
                    mk2Var.i = iArr;
                    mk2Var.a(0);
                    mk2Var.a(0);
                    ok2Var.invalidateSelf();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
