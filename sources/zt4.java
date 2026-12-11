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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class zt4 extends FrameLayout implements za4, bwb {
    public Runnable E;
    public long F;
    public final po G;
    public final ArrayList H;
    public final xwb I;
    public yt4 J;
    public int K;
    public final on0 a;
    public final on0 b;
    public final ab4 c;
    public final ewb d;
    public final ImageView e;
    public final ImageView f;
    public final LinearLayout h;
    public boolean n;
    public final n7 r;
    public rm0 s;
    public Drawable w;
    public boolean x;
    public boolean y;

    public zt4(Context context, ewb ewbVar) {
        super(context);
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, false);
        this.b = new on0(1, this, r63Var, 380L, true);
        this.c = new ab4(2, this, uo.a, 280L);
        this.F = -1L;
        this.G = new po((int[]) null);
        this.H = new ArrayList();
        this.d = ewbVar;
        n7 n7Var = new n7((byte) 3, context, this);
        this.r = n7Var;
        n7Var.setTextSize(1, 15.0f);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | ru7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackground(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setPadding(am.M(48.0f), 0, am.M(48.0f), 0);
        n7Var.setClipToPadding(true);
        n7Var.setImeOptions(268435459);
        n7Var.setGravity((jh6.a0 ? 5 : 3) | 16);
        n7Var.addTextChangedListener(new d7(this, (byte) 23));
        if (Build.VERSION.SDK_INT >= 35) {
            n7Var.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        addView(n7Var, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 16, 32.0f, 0.0f, 32.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new jh3(this, (byte) 21));
        addView(imageView2, b1f.d(24, 24.0f, (jh6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        xwb xwbVar = new xwb((byte) 7, getContext(), this);
        this.I = xwbVar;
        xwbVar.setOrientation(0);
        xwbVar.setVisibility(0);
        addView(xwbVar, b1f.d(-2, 32.0f, (jh6.a0 ? (byte) 5 : (byte) 3) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        setWillNotDraw(false);
        c();
        updateColors();
    }

    public final void a(t7 t7Var) {
        this.h.addView(t7Var);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.Ni));
    }

    public final void b() {
        boolean z = this.n || this.r.length() > 0;
        long j = this.F;
        on0 on0Var = this.a;
        if (j > 0 && z != on0Var.f) {
            if (z) {
                j = 380;
            }
            on0Var.d = j;
            ab4 ab4Var = on0Var.h;
            if (ab4Var != null) {
                ab4Var.d = j;
            }
            r63 r63Var = z ? r63.h : r63.g;
            on0Var.c = r63Var;
            if (ab4Var != null) {
                ab4Var.c = r63Var;
            }
        }
        on0Var.a(z, true);
    }

    public final void c() {
        int max = Math.max(am.M(6.0f) + ((int) this.c.f), am.M(48.0f));
        int measuredWidth = this.h.getMeasuredWidth() + am.M(48.0f);
        if (!jh6.a0) {
            measuredWidth = max;
            max = measuredWidth;
        }
        Rect rect = am.Q;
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
            if (((bl4) arrayList.get(i)).h) {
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
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.setBounds(getPaddingLeft() - am.M(4.0f), getPaddingTop() - am.M(4.0f), am.M(4.0f) + (getWidth() - getPaddingRight()), am.M(4.0f) + (getHeight() - getPaddingBottom()));
            this.s.draw(canvas);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean e() {
        ArrayList arrayList = this.H;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((bl4) arrayList.get(i)).h) {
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
        transitionSet.setInterpolator((TimeInterpolator) r63.g);
        transitionSet.addListener((Transition.TransitionListener) new k7(this, b));
        xwb xwbVar = this.I;
        TransitionManager.beginDelayedTransition(xwbVar, transitionSet);
        int i = 0;
        while (i < xwbVar.getChildCount()) {
            if (!arrayList2.remove(((s7) xwbVar.getChildAt(i)).getFilter())) {
                xwbVar.removeViewAt(i);
                i--;
            }
            i++;
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            bl4 bl4Var = (bl4) arrayList2.get(i2);
            bl4Var.getClass();
            s7 s7Var = new s7(getContext(), this.d);
            s7Var.r = true;
            s7Var.updateColors();
            s7Var.setData(bl4Var);
            s7Var.setOnClickListener(new sg3(this, s7Var, (byte) 15));
            boolean z = jh6.a0;
            xwbVar.addView(s7Var, b1f.t(-2, -1, 0, z ? 6 : 0, 0, z ? 0 : 6, 0));
        }
        int i3 = 0;
        while (i3 < xwbVar.getChildCount()) {
            ((s7) xwbVar.getChildAt(i3)).setExpanded(i3 == this.K);
            i3++;
        }
        xwbVar.setTag(!isEmpty ? 1 : null);
    }

    public final void g(bl4 bl4Var) {
        hl3 hl3Var;
        if (bl4Var.h) {
            this.H.remove(bl4Var);
            int i = this.K;
            if (i < 0 || i > r0.size() - 1) {
                this.K = r0.size() - 1;
            }
            f();
            yt4 yt4Var = this.J;
            if (yt4Var == null || (hl3Var = ((el3) yt4Var).a.D0) == null) {
                return;
            }
            hl3Var.Q(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c();
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            ImageView imageView = this.f;
            gt4.d(imageView, f);
            imageView.setRotation((1.0f - f) * 90.0f);
        } else if (i == 1) {
            gt4.d(this.e, f);
        } else if (i == 2) {
            c();
        }
    }

    public void setBlurredBackgroundVisibility(float f) {
        boolean z;
        int i;
        int i2 = (int) (f * 255.0f);
        rm0 rm0Var = this.s;
        boolean z2 = true;
        if (rm0Var == null || rm0Var.c == i2) {
            z = false;
        } else {
            rm0Var.setAlpha(i2);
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

    public void setSearchFiltersListener(yt4 yt4Var) {
        this.J = yt4Var;
    }

    public void setupBlurredBackground(rm0 rm0Var) {
        zr8.r(rm0Var, am.M(20.0f), 4.0f);
        this.s = rm0Var;
    }

    @Override // bwb
    public final void updateColors() {
        int r1;
        Drawable b0;
        ewb ewbVar = this.d;
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        if (this.x) {
            b0 = jwb.d0(am.M(20.0f), jwb.w0(jwb.d6, ewbVar));
        } else {
            int M = am.M(20.0f);
            if (this.y) {
                r1 = jwb.w0(jwb.d6, ewbVar);
            } else {
                r1 = jwb.r1(b ? 0.07f : 0.05f, jwb.w0(jwb.G6, ewbVar));
            }
            b0 = jwb.b0(M, r1);
        }
        this.w = b0;
        int i = jwb.G6;
        int r12 = jwb.r1(0.6f, jwb.w0(i, ewbVar));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.e.setColorFilter(r12, mode);
        int r13 = jwb.r1(0.6f, jwb.w0(i, ewbVar));
        ImageView imageView = this.f;
        imageView.setColorFilter(r13, mode);
        imageView.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, am.M(17.0f)));
        int r14 = jwb.r1(0.5f, jwb.w0(i, ewbVar));
        n7 n7Var = this.r;
        n7Var.setHintTextColor(r14);
        n7Var.setTextColor(jwb.w0(i, ewbVar));
        n7Var.setCursorColor(jwb.w0(jwb.Ni, ewbVar));
        rm0 rm0Var = this.s;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        LinearLayout linearLayout = this.h;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.getIconView() != null) {
                    t7Var.getIconView().setColorFilter(jwb.r1(0.6f, jwb.w0(jwb.G6, ewbVar)), PorterDuff.Mode.MULTIPLY);
                }
                childAt.setBackground(jwb.f0(jwb.w0(jwb.i6, ewbVar), 1, am.M(17.0f)));
            }
        }
        xwb xwbVar = this.I;
        int childCount2 = xwbVar.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            if (xwbVar.getChildAt(i3) instanceof s7) {
                ((s7) xwbVar.getChildAt(i3)).updateColors();
            }
        }
        invalidate();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
