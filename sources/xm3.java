// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xm3 extends uo9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ vo3 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xm3(vo3 vo3Var, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.j3 = vo3Var;
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.i3) {
            case 1:
                vo3 vo3Var = this.j3;
                ArrayList arrayList = vo3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    dn3 dn3Var = (dn3) getChildAt(i2);
                    int U = RecyclerView.U(dn3Var);
                    dn3Var.b = U;
                    boolean z = true;
                    dn3Var.a = true;
                    dn3Var.d = U == 0;
                    if (U != vo3Var.H.size() - 1) {
                        z = false;
                    }
                    dn3Var.c = z;
                    arrayList.add(dn3Var);
                }
                Collections.sort(arrayList, vo3Var.A0);
                while (i < arrayList.size()) {
                    dn3 dn3Var2 = (dn3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(dn3Var2.getX(), dn3Var2.getY());
                    if (dn3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-cn.M(4.0f), -cn.M(4.0f), cn.M(50.0f), cn.M(50.0f), (int) (dn3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(dn3Var2.getScaleX(), dn3Var2.getScaleY(), cn.M(14.0f), dn3Var2.getCy());
                    dn3Var2.draw(canvas2);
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

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    vo3 vo3Var = this.j3;
                    if (vo3Var.g0 > 0.2f || vo3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                ws5 ws5Var = this.j3.N;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    break;
                }
                break;
        }
    }
}
