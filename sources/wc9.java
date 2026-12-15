// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wc9 extends dg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc9(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override // dg9
    public final boolean N0(View view, float f, float f2) {
        switch (this.g3) {
            case 6:
                return true;
            case 9:
                if (!((ctc) this.h3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((atc) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.N0(view, f, f2);
        }
    }

    @Override // dg9
    public final boolean Y0() {
        switch (this.g3) {
            case 8:
                return getAdapter() != null && ((emc) this.h3).x1 && getAdapter().b() <= 2;
            default:
                return super.Y0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.g3) {
            case 9:
                super.addView(view, i, layoutParams);
                if (!((ctc) this.h3).W) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                    break;
                } else {
                    view.setScaleX(0.3f);
                    view.setScaleY(0.3f);
                    view.setAlpha(0.0f);
                    break;
                }
            default:
                super.addView(view, i, layoutParams);
                break;
        }
    }

    @Override // dg9
    public final Integer c1(int i) {
        int i2;
        switch (this.g3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.c1(i);
            case 4:
                i2 = ((SessionsActivity) this.h3).terminateAllSessionsRow;
                yxb yxbVar = this.o2;
                return i == i2 ? Integer.valueOf(cyb.p1(0.1f, cyb.u0(cyb.j7, yxbVar))) : Integer.valueOf(cyb.u0(cyb.c6, yxbVar));
        }
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 3:
                vl3 vl3Var = (vl3) this.h3;
                nb6 nb6Var = vl3Var.f0;
                ve3 ve3Var = vl3Var.d0;
                c6a c6aVar = vl3Var.e0;
                if (c6aVar != null && ve3Var != null && nb6Var != null && c6aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = c6aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.T(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (c6aVar != null && ve3Var != null && nb6Var != null && c6aVar.n0) {
                    canvas.restore();
                }
                if (c6aVar != null && c6aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(c6aVar.p0.getLeft(), c6aVar.p0.getTranslationY() + c6aVar.p0.getTop());
                    c6aVar.p0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                jd9 jd9Var = (jd9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && jd9Var.getPullingLeftProgress() > 0.95f) {
                        jd9Var.o();
                    } else if (jd9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = jd9Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(jd9Var.C0, 0.0f);
                        jd9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new e29(jd9Var, (byte) 8));
                        jd9Var.z0.setDuration(150L);
                        jd9Var.z0.start();
                    }
                }
                break;
            case 2:
                LinearLayout linearLayout = ((l5a) obj).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                xd9 xd9Var = ((jd9) obj).m0;
                if (xd9Var == null || !(view instanceof hd9) || !((hd9) view).e.equals(xd9Var)) {
                    break;
                }
                break;
            case 7:
                peb pebVar = (peb) obj;
                eq eqVar = pebVar.b2;
                if (!(view instanceof ucb) || !pebVar.H1) {
                    break;
                } else {
                    int b2 = pebVar.i1.V(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) eqVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b2 - ((b2 / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) eqVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b2 - ((b2 / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) eqVar.f;
                    canvas.translate(floatValue, arrayList3.isEmpty() ? 0.0f : ((Float) arrayList3.get(b2 - ((b2 / 6) * 6))).floatValue());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        yxb yxbVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 5:
                return super.onInterceptTouchEvent(motionEvent) || iz2.e().h(motionEvent, ((nta) obj).h1, null, yxbVar);
            case 6:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 7:
                peb pebVar = (peb) obj;
                if (pebVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || iz2.e().h(motionEvent, pebVar.i1, pebVar.c2, yxbVar);
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((x4a) obj).a();
                break;
            case 6:
                ((x0b) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 5:
                if (!((nta) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 6:
            default:
                super.requestLayout();
                break;
            case 7:
                if (!((peb) obj).W1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 9:
                super.setAlpha(f);
                ((ctc) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // dg9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g3) {
            case 8:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc9(KeyEvent.Callback callback, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
