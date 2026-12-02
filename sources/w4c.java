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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class w4c extends dm0 {
    public static final /* synthetic */ int o3 = 0;
    public boolean k3;
    public boolean l3;
    public float m3;
    public final /* synthetic */ y4c n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4c(y4c y4cVar, Context context) {
        super(context, null);
        this.n3 = y4cVar;
        this.k3 = true;
        this.g1 = true;
        this.i3 = gl.M(200.0f);
    }

    public final void H1(boolean z, tg3 tg3Var) {
        byte b;
        y4c y4cVar = this.n3;
        y4cVar.F = z;
        if (z) {
            y4cVar.G.g1(0, 0);
            b = y4cVar.F ? (byte) 0 : (byte) 2;
            y4cVar.E = b;
            cj3 cj3Var = y4cVar.x;
            if (cj3Var != null) {
                cj3Var.X = b != 0;
            }
            if (tg3Var != null) {
                tg3Var.c0();
                tg3Var.invalidate();
            }
        } else if (tg3Var != null) {
            y4cVar.G.g1(1, 0);
            b = y4cVar.F ? (byte) 0 : (byte) 2;
            y4cVar.E = b;
            cj3 cj3Var2 = y4cVar.x;
            if (cj3Var2 != null) {
                cj3Var2.X = b != 0;
            }
        }
        o4c o4cVar = y4cVar.F0;
        if (o4cVar != null) {
            o4cVar.forceLayout();
        }
    }

    @Override // ub9
    public final boolean J0(View view) {
        return !(view instanceof li5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.m3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // dm0, ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        y4c y4cVar = this.n3;
        if (y4cVar.d1 != null) {
            canvas.save();
            canvas.translate(y4cVar.d1.getLeft(), y4cVar.d1.getY());
            y4cVar.d1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // dm0, ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
        if (this.n3.d1 == view) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        y4c y4cVar = this.n3;
        if (y4cVar.x != null && this.m3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            y4cVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = y4c.s1;
            y4c y4cVar = this.n3;
            if (y4cVar.getParentLayout() == null || !((ActionBarLayout) y4cVar.getParentLayout()).w()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) y4cVar).actionBar;
                    aVar.getClass();
                    cc9 adapter = getAdapter();
                    if (y4cVar.c != adapter.b()) {
                        this.l3 = true;
                        adapter.f();
                        this.l3 = false;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // dm0, ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.k3) {
            y4c y4cVar = this.n3;
            if (y4cVar.getMessagesController().R1) {
                if (y4cVar.y > 0) {
                    this.l3 = true;
                    a86 a86Var = (a86) getLayoutManager();
                    aVar = ((e) y4cVar).actionBar;
                    a86Var.g1(1, (int) aVar.getTranslationY());
                    this.l3 = false;
                }
                this.k3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a86 a86Var;
        int K0;
        if (!this.W1) {
            HashSet hashSet = y4c.s1;
            y4c y4cVar = this.n3;
            if (y4cVar.getParentLayout() == null || !((ActionBarLayout) y4cVar.getParentLayout()).w()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                byte b = 4;
                if (action == 1 || action == 3) {
                    d4c d4cVar = y4cVar.P;
                    if (d4cVar.E != 0 && y4cVar.Q.e && d4cVar.i(null, 4) != 0) {
                        y4cVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && y4cVar.E == 2 && y4cVar.y > 0 && (K0 = (a86Var = (a86) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = a86Var.m(K0);
                    int M = (int) (gl.M(wja.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - y4cVar.Z;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        A0(0, measuredHeight, q53.h);
                        y4cVar.E = (byte) 2;
                    } else if (y4cVar.E != 1) {
                        if (this.m3 == 0.0f) {
                            A0(0, m.getTop() - paddingTop, q53.h);
                        }
                        if (!y4cVar.a0) {
                            y4cVar.a0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            cj3 cj3Var = y4cVar.x;
                            if (cj3Var != null) {
                                cj3Var.a(true);
                            }
                        }
                        ((tg3) m).i0();
                        y4cVar.E = (byte) 1;
                    }
                    float f = this.m3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new a2c(this, b));
                        ofFloat.setDuration(Math.max(100L, (long) nm9.x(this.m3, gl.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(q53.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new reb(this, (byte) 7));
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

    @Override // dm0, ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(cc9 cc9Var) {
        super.setAdapter(cc9Var);
        this.k3 = true;
    }

    public final void setViewsOffset(float f) {
        View m;
        this.m3 = f;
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
