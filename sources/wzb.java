// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wzb extends gg9 {
    public boolean g3;
    public float h3;
    public final /* synthetic */ a1c i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wzb(a1c a1cVar, Context context) {
        super(context, null);
        this.i3 = a1cVar;
    }

    @Override // gg9
    public final boolean L0(View view) {
        wzb wzbVar = this.i3.w0;
        View H = wzbVar.H(view);
        hh9 V = H == null ? null : wzbVar.V(H);
        if (V == null) {
            return true;
        }
        int i = V.f;
        bc2 bc2Var = bc2.a;
        return i != 10;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hh9 V;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            ImageReceiver avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean L2 = yd2Var.L2();
                a1c a1cVar = this.i3;
                if (L2 && (V = a1cVar.w0.V(view)) != null) {
                    if (a1cVar.w0.M(V.b() - 1) != null) {
                        avatarImage.M0 = -bm.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = yd2Var.getTranslationX();
                int layoutHeight = yd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = a1cVar.w0.getMeasuredHeight() - a1cVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (yd2Var.M2() && (r11 = a1cVar.w0.V(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        hh9 V2 = a1cVar.w0.M(V2.b() + 1);
                        if (V2 == null) {
                            break;
                        }
                        View view2 = V2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - bm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof yd2) || !((yd2) view2).M2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - bm.M(48.0f) < top) {
                    layoutHeight = bm.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - bm.M(44.0f);
                avatarImage.h(canvas, null);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i3.Y0();
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        a1c a1cVar = this.i3;
        if (action == 1) {
            if (!a1cVar.t0 && (a1cVar.D1 instanceof d7d) && a1cVar.N0[0].getVisibility() == 0) {
                a1cVar.l1(0, false, true);
            }
            a1cVar.t0 = false;
        }
        if (a1cVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.h3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.g3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.g3 && Math.abs(this.h3 - motionEvent.getX()) > bm.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.g3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.g3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            a1cVar.U1.a(motionEvent);
        }
        return this.g3 || super.onTouchEvent(motionEvent);
    }

    @Override // gg9
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof yd2) && !((yd2) view).E2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override // gg9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a1c a1cVar = this.i3;
        int i = 0;
        if (a1cVar.L0 != null) {
            int i2 = 0;
            while (true) {
                g6d[] g6dVarArr = a1cVar.L0;
                if (i2 >= g6dVarArr.length) {
                    break;
                }
                g6dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (a1cVar.M0 != null) {
            while (true) {
                g6d[] g6dVarArr2 = a1cVar.M0;
                if (i >= g6dVarArr2.length) {
                    break;
                }
                g6dVarArr2[i].invalidate();
                i++;
            }
        }
        a0c a0cVar = a1cVar.F0;
        if (a0cVar != null) {
            a0cVar.invalidate();
        }
        a0c a0cVar2 = a1cVar.G0;
        if (a0cVar2 != null) {
            a0cVar2.invalidate();
        }
    }
}
