// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vrd extends pn9 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ atd k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vrd(atd atdVar, Context context) {
        super(context, null);
        this.k3 = atdVar;
    }

    @Override // pn9
    public final boolean M0(View view) {
        vrd vrdVar = this.k3.z0;
        View I = vrdVar.I(view);
        qo9 W = I == null ? null : vrdVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        wd2 wd2Var = wd2.a;
        return i != 10;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qo9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof vf2) {
            vf2 vf2Var = (vf2) view;
            vf2Var.getMessageObject();
            ImageReceiver avatarImage = vf2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean V2 = vf2Var.V2();
                atd atdVar = this.k3;
                if (V2 && (W = atdVar.z0.W(view)) != null) {
                    if (atdVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -an.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = vf2Var.getTranslationX();
                int layoutHeight = vf2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = atdVar.z0.getMeasuredHeight() - atdVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (vf2Var.W2() && (r10 = atdVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        qo9 W2 = atdVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - an.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof vf2) || !((vf2) view2).W2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - an.M(48.0f) < top) {
                    layoutHeight = an.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - an.M(44.0f);
                avatarImage.g(canvas);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        atd atdVar = this.k3;
        if (action == 1) {
            if (!atdVar.w0 && (atdVar.G1 instanceof r1f) && atdVar.Q0[0].getVisibility() == 0) {
                atdVar.s1(0, false, true);
            }
            atdVar.w0 = false;
        }
        if (atdVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.j3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.i3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.i3 && Math.abs(this.j3 - motionEvent.getX()) > an.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.i3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.i3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            atdVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // pn9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof vf2) && !((vf2) view).O2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // pn9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        atd atdVar = this.k3;
        int i = 0;
        if (atdVar.O0 != null) {
            int i2 = 0;
            while (true) {
                v0f[] v0fVarArr = atdVar.O0;
                if (i2 >= v0fVarArr.length) {
                    break;
                }
                v0fVarArr[i2].invalidate();
                i2++;
            }
        }
        if (atdVar.P0 != null) {
            while (true) {
                v0f[] v0fVarArr2 = atdVar.P0;
                if (i >= v0fVarArr2.length) {
                    break;
                }
                v0fVarArr2[i].invalidate();
                i++;
            }
        }
        zrd zrdVar = atdVar.I0;
        if (zrdVar != null) {
            zrdVar.invalidate();
        }
        zrd zrdVar2 = atdVar.J0;
        if (zrdVar2 != null) {
            zrdVar2.invalidate();
        }
    }
}
