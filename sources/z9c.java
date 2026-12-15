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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class z9c extends bn0 {
    public static final /* synthetic */ int p3 = 0;
    public boolean l3;
    public boolean m3;
    public float n3;
    public final /* synthetic */ bac o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9c(bac bacVar, Context context) {
        super(context, null);
        this.o3 = bacVar;
        this.l3 = true;
        this.g1 = true;
        this.j3 = bm.M(200.0f);
    }

    public final void I1(boolean z, ki3 ki3Var) {
        byte b;
        bac bacVar = this.o3;
        bacVar.F = z;
        if (z) {
            bacVar.G.g1(0, 0);
            b = bacVar.F ? (byte) 0 : (byte) 2;
            bacVar.E = b;
            sk3 sk3Var = bacVar.x;
            if (sk3Var != null) {
                sk3Var.X = b != 0;
            }
            if (ki3Var != null) {
                ki3Var.b0();
                ki3Var.invalidate();
            }
        } else if (ki3Var != null) {
            bacVar.G.g1(1, 0);
            b = bacVar.F ? (byte) 0 : (byte) 2;
            bacVar.E = b;
            sk3 sk3Var2 = bacVar.x;
            if (sk3Var2 != null) {
                sk3Var2.X = b != 0;
            }
        }
        s9c s9cVar = bacVar.F0;
        if (s9cVar != null) {
            s9cVar.forceLayout();
        }
    }

    @Override // eg9
    public final boolean L0(View view) {
        return !(view instanceof wl5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(this.n3);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // bn0, eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bac bacVar = this.o3;
        if (bacVar.d1 != null) {
            canvas.save();
            canvas.translate(bacVar.d1.getLeft(), bacVar.d1.getY());
            bacVar.d1.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (getItemAnimator() != null) {
            getItemAnimator().k();
        }
    }

    @Override // bn0, eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
        bac bacVar = this.o3;
        if (bacVar.x != null && this.n3 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            bacVar.x.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.W1) {
            HashSet hashSet = bac.s1;
            bac bacVar = this.o3;
            if (bacVar.getParentLayout() == null || !((ActionBarLayout) bacVar.getParentLayout()).v()) {
                if (motionEvent.getAction() == 0) {
                    aVar = ((e) bacVar).actionBar;
                    aVar.getClass();
                    jg9 adapter = getAdapter();
                    if (bacVar.c != adapter.b()) {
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

    @Override // bn0, eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        if (this.l3) {
            bac bacVar = this.o3;
            if (bacVar.getMessagesController().T1) {
                if (bacVar.y > 0) {
                    this.m3 = true;
                    ob6 ob6Var = (ob6) getLayoutManager();
                    aVar = ((e) bacVar).actionBar;
                    ob6Var.g1(1, (int) aVar.getTranslationY());
                    this.m3 = false;
                }
                this.l3 = false;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ob6 ob6Var;
        int K0;
        if (!this.W1) {
            HashSet hashSet = bac.s1;
            bac bacVar = this.o3;
            if (bacVar.getParentLayout() == null || !((ActionBarLayout) bacVar.getParentLayout()).v()) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                if (action == 1 || action == 3) {
                    h9c h9cVar = bacVar.P;
                    if (h9cVar.E != 0 && bacVar.Q.e && h9cVar.i(null, 4) != 0) {
                        bacVar.Q.getClass();
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if ((action == 1 || action == 3) && bacVar.E == 2 && bacVar.y > 0 && (K0 = (ob6Var = (ob6) getLayoutManager()).K0()) == 0) {
                    int paddingTop = getPaddingTop();
                    View m = ob6Var.m(K0);
                    int M = (int) (bm.M(hoa.l1 ? 78.0f : 72.0f) * 0.85f);
                    int measuredHeight = m.getMeasuredHeight() + (m.getTop() - paddingTop);
                    long currentTimeMillis = System.currentTimeMillis() - bacVar.Z;
                    if (measuredHeight < M || currentTimeMillis < 200) {
                        B0(0, measuredHeight, f73.h);
                        bacVar.E = (byte) 2;
                    } else if (bacVar.E != 1) {
                        if (this.n3 == 0.0f) {
                            B0(0, m.getTop() - paddingTop, f73.h);
                        }
                        if (!bacVar.a0) {
                            bacVar.a0 = true;
                            try {
                                performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            sk3 sk3Var = bacVar.x;
                            if (sk3Var != null) {
                                sk3Var.a(true);
                            }
                        }
                        ((ki3) m).h0();
                        bacVar.E = (byte) 1;
                    }
                    float f = this.n3;
                    if (f != 0.0f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                        ofFloat.addUpdateListener(new wjb(this, (byte) 12));
                        ofFloat.setDuration(Math.max(100L, (long) qs9.w(this.n3, bm.M(72.0f), 120.0f, 350.0f)));
                        ofFloat.setInterpolator(f73.h);
                        setScrollEnabled(false);
                        ofFloat.addListener(new icb(this, (byte) 15));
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

    @Override // bn0, eg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView
    public final void setAdapter(jg9 jg9Var) {
        super.setAdapter(jg9Var);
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
