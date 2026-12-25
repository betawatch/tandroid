// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vm3 extends un9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ to3 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm3(to3 to3Var, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.j3 = to3Var;
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.i3) {
            case 1:
                to3 to3Var = this.j3;
                ArrayList arrayList = to3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    bn3 bn3Var = (bn3) getChildAt(i2);
                    int U = RecyclerView.U(bn3Var);
                    bn3Var.b = U;
                    boolean z = true;
                    bn3Var.a = true;
                    bn3Var.d = U == 0;
                    if (U != to3Var.H.size() - 1) {
                        z = false;
                    }
                    bn3Var.c = z;
                    arrayList.add(bn3Var);
                }
                Collections.sort(arrayList, to3Var.A0);
                while (i < arrayList.size()) {
                    bn3 bn3Var2 = (bn3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(bn3Var2.getX(), bn3Var2.getY());
                    if (bn3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-cn.M(4.0f), -cn.M(4.0f), cn.M(50.0f), cn.M(50.0f), (int) (bn3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(bn3Var2.getScaleX(), bn3Var2.getScaleY(), cn.M(14.0f), bn3Var2.getCy());
                    bn3Var2.draw(canvas2);
                    canvas2.restoreToCount(save);
                    i++;
                    canvas = canvas2;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    to3 to3Var = this.j3;
                    if (to3Var.g0 > 0.2f || to3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 0:
                if (!this.j3.T.contains(view)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 0:
                ArrayList arrayList = this.j3.f0;
                super.onLayout(z, i, i2, i3, i4);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((Runnable) arrayList.get(i5)).run();
                }
                arrayList.clear();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        switch (this.i3) {
            case 1:
                ss5 ss5Var = this.j3.N;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    break;
                }
                break;
        }
    }
}
