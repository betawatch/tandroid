// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zg3 extends a89 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ xi3 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zg3(xi3 xi3Var, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.j3 = xi3Var;
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.i3) {
            case 1:
                xi3 xi3Var = this.j3;
                ArrayList arrayList = xi3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    fh3 fh3Var = (fh3) getChildAt(i2);
                    int U = RecyclerView.U(fh3Var);
                    fh3Var.b = U;
                    boolean z = true;
                    fh3Var.a = true;
                    fh3Var.d = U == 0;
                    if (U != xi3Var.H.size() - 1) {
                        z = false;
                    }
                    fh3Var.c = z;
                    arrayList.add(fh3Var);
                }
                Collections.sort(arrayList, xi3Var.A0);
                while (i < arrayList.size()) {
                    fh3 fh3Var2 = (fh3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(fh3Var2.getX(), fh3Var2.getY());
                    if (fh3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-pm.M(4.0f), -pm.M(4.0f), pm.M(50.0f), pm.M(50.0f), (int) (fh3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(fh3Var2.getScaleX(), fh3Var2.getScaleY(), pm.M(14.0f), fh3Var2.getCy());
                    fh3Var2.draw(canvas2);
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

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    xi3 xi3Var = this.j3;
                    if (xi3Var.g0 > 0.2f || xi3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                yh5 yh5Var = this.j3.N;
                if (yh5Var != null) {
                    yh5Var.f(true);
                    break;
                }
                break;
        }
    }
}
