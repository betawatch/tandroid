// default package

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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yz9 extends ra9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz9(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }

    @Override // ra9
    public final boolean K0(View view, float f, float f2) {
        switch (this.f3) {
            case 4:
                return true;
            case 7:
                if (!((tmc) this.g3).n) {
                    return true;
                }
                int M = hl.M(6.0f);
                RectF rectF = ((rmc) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.K0(view, f, f2);
        }
    }

    @Override // ra9
    public final boolean V0() {
        switch (this.f3) {
            case 6:
                return getAdapter() != null && ((vfc) this.g3).B1 && getAdapter().b() <= 2;
            default:
                return super.V0();
        }
    }

    @Override // ra9
    public final Integer Z0(int i) {
        int i2;
        switch (this.f3) {
            case 0:
                return 0;
            case 1:
            default:
                return super.Z0(i);
            case 2:
                i2 = ((SessionsActivity) this.g3).terminateAllSessionsRow;
                trb trbVar = this.o2;
                return i == i2 ? Integer.valueOf(xrb.p1(0.1f, xrb.v0(xrb.p7, trbVar))) : Integer.valueOf(xrb.v0(xrb.i6, trbVar));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.f3) {
            case 7:
                super.addView(view, i, layoutParams);
                if (!((tmc) this.g3).W) {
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

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 1:
                mj3 mj3Var = (mj3) this.g3;
                e76 e76Var = mj3Var.f0;
                lc3 lc3Var = mj3Var.d0;
                z0a z0aVar = mj3Var.e0;
                if (z0aVar != null && lc3Var != null && e76Var != null && z0aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = z0aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.S(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (z0aVar != null && lc3Var != null && e76Var != null && z0aVar.n0) {
                    canvas.restore();
                }
                if (z0aVar != null && z0aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(z0aVar.p0.getLeft(), z0aVar.p0.getTranslationY() + z0aVar.p0.getTop());
                    z0aVar.p0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                LinearLayout linearLayout = ((g0a) this.g3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 5:
                p8b p8bVar = (p8b) this.g3;
                ep epVar = p8bVar.f2;
                if (!(view instanceof s6b) || !p8bVar.L1) {
                    break;
                } else {
                    int b = p8bVar.m1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) epVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) epVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) epVar.f;
                    canvas.translate(floatValue, arrayList3.isEmpty() ? 0.0f : ((Float) arrayList3.get(b - ((b / 6) * 6))).floatValue());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        trb trbVar = this.o2;
        Object obj = this.g3;
        switch (b) {
            case 3:
                return super.onInterceptTouchEvent(motionEvent) || cx2.e().h(motionEvent, ((wna) obj).l1, null, trbVar);
            case 4:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 5:
                p8b p8bVar = (p8b) obj;
                if (p8bVar.L1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || cx2.e().h(motionEvent, p8bVar.m1, p8bVar.g2, trbVar);
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 4:
                ((ava) this.g3).E0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (!((wna) obj).q1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 4:
            default:
                super.requestLayout();
                break;
            case 5:
                if (!((p8b) obj).a2) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.f3) {
            case 7:
                super.setAlpha(f);
                ((tmc) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // ra9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.f3) {
            case 6:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz9(KeyEvent.Callback callback, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.f3 = b;
        this.g3 = callback;
    }
}
