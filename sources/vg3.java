// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vg3 extends ra9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ ui3 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vg3(ui3 ui3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = ui3Var;
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.f3) {
            case 1:
                ui3 ui3Var = this.g3;
                ArrayList arrayList = ui3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    ah3 ah3Var = (ah3) getChildAt(i2);
                    int S = RecyclerView.S(ah3Var);
                    ah3Var.b = S;
                    boolean z = true;
                    ah3Var.a = true;
                    ah3Var.d = S == 0;
                    if (S != ui3Var.E.size() - 1) {
                        z = false;
                    }
                    ah3Var.c = z;
                    arrayList.add(ah3Var);
                }
                Collections.sort(arrayList, ui3Var.x0);
                while (i < arrayList.size()) {
                    ah3 ah3Var2 = (ah3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(ah3Var2.getX(), ah3Var2.getY());
                    if (ah3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-hl.M(4.0f), -hl.M(4.0f), hl.M(50.0f), hl.M(50.0f), (int) (ah3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(ah3Var2.getScaleX(), ah3Var2.getScaleY(), hl.M(14.0f), ah3Var2.getCy());
                    ah3Var2.draw(canvas2);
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

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    ui3 ui3Var = this.g3;
                    if (ui3Var.d0 > 0.2f || ui3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 0:
                if (!this.g3.Q.contains(view)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        switch (this.f3) {
            case 1:
                ni5 ni5Var = this.g3.K;
                if (ni5Var != null) {
                    ni5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 0:
                ArrayList arrayList = this.g3.c0;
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

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
