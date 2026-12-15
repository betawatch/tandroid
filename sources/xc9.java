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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xc9 extends eg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc9(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override // eg9
    public final boolean N0(View view, float f, float f2) {
        switch (this.g3) {
            case 6:
                return true;
            case 9:
                if (!((etc) this.h3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((ctc) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.N0(view, f, f2);
        }
    }

    @Override // eg9
    public final boolean Y0() {
        switch (this.g3) {
            case 8:
                return getAdapter() != null && ((gmc) this.h3).x1 && getAdapter().b() <= 2;
            default:
                return super.Y0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.g3) {
            case 9:
                super.addView(view, i, layoutParams);
                if (!((etc) this.h3).W) {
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

    @Override // eg9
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
                ayb aybVar = this.o2;
                return i == i2 ? Integer.valueOf(eyb.p1(0.1f, eyb.u0(eyb.j7, aybVar))) : Integer.valueOf(eyb.u0(eyb.c6, aybVar));
        }
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 3:
                vl3 vl3Var = (vl3) this.h3;
                ob6 ob6Var = vl3Var.f0;
                ve3 ve3Var = vl3Var.d0;
                d6a d6aVar = vl3Var.e0;
                if (d6aVar != null && ve3Var != null && ob6Var != null && d6aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = d6aVar.b() - 1;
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
                if (d6aVar != null && ve3Var != null && ob6Var != null && d6aVar.n0) {
                    canvas.restore();
                }
                if (d6aVar != null && d6aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(d6aVar.p0.getLeft(), d6aVar.p0.getTranslationY() + d6aVar.p0.getTop());
                    d6aVar.p0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                kd9 kd9Var = (kd9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && kd9Var.getPullingLeftProgress() > 0.95f) {
                        kd9Var.o();
                    } else if (kd9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = kd9Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(kd9Var.C0, 0.0f);
                        kd9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new f29(kd9Var, (byte) 8));
                        kd9Var.z0.setDuration(150L);
                        kd9Var.z0.start();
                    }
                }
                break;
            case 2:
                LinearLayout linearLayout = ((m5a) obj).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                yd9 yd9Var = ((kd9) obj).m0;
                if (yd9Var == null || !(view instanceof id9) || !((id9) view).e.equals(yd9Var)) {
                    break;
                }
                break;
            case 7:
                qeb qebVar = (qeb) obj;
                eq eqVar = qebVar.b2;
                if (!(view instanceof vcb) || !qebVar.H1) {
                    break;
                } else {
                    int b2 = qebVar.i1.V(view).b();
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

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        ayb aybVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 5:
                return super.onInterceptTouchEvent(motionEvent) || iz2.e().h(motionEvent, ((ota) obj).h1, null, aybVar);
            case 6:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 7:
                qeb qebVar = (qeb) obj;
                if (qebVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || iz2.e().h(motionEvent, qebVar.i1, qebVar.c2, aybVar);
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((y4a) obj).a();
                break;
            case 6:
                ((y0b) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 5:
                if (!((ota) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 6:
            default:
                super.requestLayout();
                break;
            case 7:
                if (!((qeb) obj).W1) {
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
                ((etc) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // eg9, android.view.View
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
    public /* synthetic */ xc9(KeyEvent.Callback callback, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
