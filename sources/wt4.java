// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class wt4 extends FrameLayout implements wa4, kvb {
    public Runnable E;
    public long F;
    public final io G;
    public final ArrayList H;
    public final gwb I;
    public vt4 J;
    public int K;
    public final in0 a;
    public final in0 b;
    public final xa4 c;
    public final nvb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public lm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public wt4(Context context, nvb nvbVar) {
        super(context);
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, false);
        this.b = new in0(1, this, n63Var, 380L, true);
        this.c = new xa4(2, this, no.a, 280L);
        this.F = -1L;
        this.G = new io((int[]) null);
        this.H = new ArrayList();
        this.d = nvbVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | yt7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(ul.M(48.0f), 0, ul.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((fg6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new qj3(this, (byte) 20));
        addView(imageView2, n0f.d(24, 24.0f, (fg6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        gwb gwbVar = new gwb((byte) 7, getContext(), this);
        this.I = gwbVar;
        gwbVar.setOrientation(0);
        gwbVar.setVisibility(0);
        addView(gwbVar, n0f.d(-2, 32.0f, (fg6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.Ni));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        in0 in0Var = this.a;
        if (j > 0 && z != in0Var.f) {
            if (z) {
                j = 380;
            }
            in0Var.d = j;
            xa4 xa4Var = in0Var.h;
            if (xa4Var != null) {
                xa4Var.d = j;
            }
            n63 n63Var = z ? n63.h : n63.g;
            in0Var.c = n63Var;
            if (xa4Var != null) {
                xa4Var.c = n63Var;
            }
        }
        in0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(ul.M(6.0f) + ((int) this.c.f), ul.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + ul.M(48.0f);
        if (!fg6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = ul.Q;
        n7 n7Var = this.r;
        rect.set(measuredWidth, 0, n7Var.getMeasuredWidth() - max, n7Var.getMeasuredHeight());
        n7Var.setClipBounds(rect);
        n7Var.setPadding(measuredWidth, 0, max, 0);
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                f();
                return;
            }
            if (((xk4) arrayList.get(i)).h) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.w;
        if (drawable != null) {
            drawable.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.w.draw(canvas);
        }
        lm0 lm0Var = this.s;
        if (lm0Var != null) {
            lm0Var.setBounds(getPaddingLeft() - ul.M(4.0f), getPaddingTop() - ul.M(4.0f), ul.M(4.0f) + (getWidth() - getPaddingRight()), ul.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((xk4) arrayList.get(i)).h) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f() {
        ArrayList arrayList = this.H;
        boolean isEmpty = arrayList.isEmpty();
        byte b = 1;
        this.b.a(isEmpty, true);
        ArrayList arrayList2 = new ArrayList(arrayList);
        TransitionSet transitionSet = new TransitionSet();
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(150L);
        transitionSet.addTransition(new j7(b).setDuration(150L)).addTransition(changeBounds);
        transitionSet.setOrdering(0);
        transitionSet.setInterpolator((TimeInterpolator) n63.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        gwb gwbVar = this.I;
        TransitionManager.beginDelayedTransition(gwbVar, transitionSet);
        int i = 0;
        while (i < gwbVar.getChildCount()) {
            if (!arrayList2.remove(((s7) gwbVar.getChildAt(i)).getFilter())) {
                gwbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            xk4 xk4Var = (xk4) arrayList2.get(i2);
            xk4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(xk4Var);
            s7Var.setOnClickListener(new og3(this, s7Var, (byte) 15));
            boolean z = fg6.a0;
            gwbVar.addView(s7Var, n0f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < gwbVar.getChildCount()) {
            ((s7) gwbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        gwbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(xk4 xk4Var) {
        el3 el3Var;
        if (xk4Var.h) {
            this.H.remove(xk4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            vt4 vt4Var = this.J;
            if (vt4Var == null || (el3Var = ((bl3) vt4Var).a.D0) == null) {
                return;
            }
            el3Var.R(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            ct4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            ct4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public void setBlurredBackgroundVisibility(float f) {
        boolean z;
        int i;
        int i2 = (int) (f * 255.0f);
        lm0 lm0Var = this.s;
        boolean z2 = true;
        if (lm0Var == null || lm0Var.c == i2) {
            z = false;
        } else {
            lm0Var.setAlpha(i2);
            z = true;
        }
        Drawable drawable = this.w;
        if (drawable == null || drawable.getAlpha() == (i = 255 - i2)) {
            z2 = z;
        } else {
            this.w.setAlpha(i);
        }
        if (z2) {
            invalidate();
        }
    }

    public void setCloseButtonHideDuration(long j) {
        this.F = j;
    }

    public void setCloseButtonOnClickListener(Runnable runnable) {
        this.E = runnable;
    }

    public void setCloseButtonVisible(boolean z) {
        this.n = z;
        b();
    }

    public void setSearchFiltersListener(vt4 vt4Var) {
        this.J = vt4Var;
    }

    public void setupBlurredBackground(lm0 lm0Var) {
        er8.r(lm0Var, ul.M(20.0f), 4.0f);
        this.s = lm0Var;
    }

    @Override // kvb
    public final void updateColors() {
        int r1;
        Drawable b0;
        nvb nvbVar = this.d;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        if (this.x) {
            b0 = svb.d0(ul.M(20.0f), svb.w0(svb.d6, nvbVar));
        } else {
            int M = ul.M(20.0f);
            if (this.y) {
                r1 = svb.w0(svb.d6, nvbVar);
            } else {
                r1 = svb.r1(b ? 0.07f : 0.05f, svb.w0(svb.G6, nvbVar));
            }
            b0 = svb.b0(M, r1);
        }
        this.w = b0;
        int i = svb.G6;
        int r12 = svb.r1(0.6f, svb.w0(i, nvbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(r12, mode);
        int r13 = svb.r1(0.6f, svb.w0(i, nvbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(r13, mode);
        imageView.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, ul.M(17.0f)));
        int r14 = svb.r1(0.5f, svb.w0(i, nvbVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(r14);
        n7Var.setTextColor(svb.w0(i, nvbVar));
        n7Var.setCursorColor(svb.w0(svb.Ni, nvbVar));
        lm0 lm0Var = this.s;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(svb.r1(0.6f, svb.w0(svb.G6, nvbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, ul.M(17.0f)));
            }
        }
        gwb gwbVar = this.I;
        int childCount2 = gwbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (gwbVar.getChildAt(i3) instanceof s7) {
                ((s7) gwbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
