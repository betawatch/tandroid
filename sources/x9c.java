// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class x9c extends bn0 {
    public static final /* synthetic */ int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final /* synthetic */ z9c o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9c(z9c z9cVar, Context context) {
        super(context, null);
        this.o3 = z9cVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = bm.M(200.0f);
    }

    public final void I1(boolean z, ki3 ki3Var) {
        byte b;
        z9c z9cVar = this.o3;
        z9cVar.F = z;
        if (z) {
            z9cVar.G.g1(0, 0);
            b = z9cVar.F ? (byte) 0 : (byte) 2;
            z9cVar.E = b;
            sk3 sk3Var = z9cVar.x;
            if (sk3Var != null) {
                sk3Var.X = b != 0;
            }
            if (ki3Var != null) {
                ki3Var.b0();
                ki3Var.invalidate();
            }
        } else if (ki3Var != null) {
            z9cVar.G.g1(1, 0);
            b = z9cVar.F ? (byte) 0 : (byte) 2;
            z9cVar.E = b;
            sk3 sk3Var2 = z9cVar.x;
            if (sk3Var2 != null) {
                sk3Var2.X = b != 0;
            }
        }
        q9c q9cVar = z9cVar.F0;
        if (q9cVar != null) {
            q9cVar.forceLayout();
        }
    }

    @Override // dg9
    public final boolean L0(View view) {
        return !(view instanceof vl5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.n3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // bn0, dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z9c z9cVar = this.o3;
        if (z9cVar.d1 != null) {
            canvas.save();
            canvas.translate(z9cVar.d1.getLeft(), z9cVar.d1.getY());
            z9cVar.d1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // bn0, dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.o3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        z9c z9cVar = this.o3;
        if (z9cVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            z9cVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = z9c.s1;
            z9c z9cVar = this.o3;
            if (z9cVar.getParentLayout() == null || !((ActionBarLayout) z9cVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) z9cVar).actionBar;
                    aVar.getClass();
                    ig9 adapter = getAdapter();
                    if (z9cVar.c != adapter.b()) {
                        this.m3 = true;
                        adapter.f();
                        this.m3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // bn0, dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.l3) {
            z9c z9cVar = this.o3;
            if (z9cVar.getMessagesController().T1) {
                if (z9cVar.y > 0) {
                    this.m3 = true;
                    nb6 nb6Var = (nb6) getLayoutManager();
                    aVar = ((e) z9cVar).actionBar;
                    nb6Var.g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nb6 nb6Var;
        int K0;
        if (!this.W1) {
            HashSet hashSet = z9c.s1;
            z9c z9cVar = this.o3;
            if (z9cVar.getParentLayout() == null || !((ActionBarLayout) z9cVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    f9c f9cVar = z9cVar.P;
                    if (f9cVar.E != 0 && z9cVar.Q.e && f9cVar.i(null, 4) != 0) {
                        z9cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && z9cVar.E == 2 && z9cVar.y > 0 && (K0 = (nb6Var = (nb6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = nb6Var.m(K0);
                    int M = (int) (bm.M(goa.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - z9cVar.Z;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        B0(0, measuredHeight, f73.h);
                        z9cVar.E = (byte) 2;
                    } else if (z9cVar.E != 1) {
                        if (this.n3 == 0.0f) {
                            B0(0, m.getTop() - paddingTop, f73.h);
                        }
                        if (!z9cVar.a0) {
                            z9cVar.a0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            sk3 sk3Var = z9cVar.x;
                            if (sk3Var != null) {
                                sk3Var.a(true);
                            }
                        }
                        ((ki3) m).h0();
                        z9cVar.E = (byte) 1;
                    }
                    float f = this.n3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new tjb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, (long) ps9.w(this.n3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(f73.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new hcb(this, (byte) 15));
                        ofFloat.start();
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // bn0, dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(ig9 ig9Var) {
        super.setAdapter(ig9Var);
        this.l3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.n3 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }
}
