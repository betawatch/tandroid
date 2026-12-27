// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zma extends b6b {
    public int a0;
    public final /* synthetic */ fna b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zma(fna fnaVar, Context context) {
        super(context, null);
        this.b0 = fnaVar;
        this.a0 = -1;
    }

    @Override // b6b
    public final boolean H() {
        return false;
    }

    @Override // b6b
    public final boolean I() {
        return false;
    }

    @Override // b6b
    public final void L() {
        this.b0.m1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        fna fnaVar = this.b0;
        LinearLayout linearLayout = fnaVar.c2;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        rd2 rd2Var = fnaVar.e2;
        rd2Var.g0(rd2Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.a0 != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.a0;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.a0;
        if (i4 == -1) {
            this.a0 = Math.max(i4, getMeasuredHeight());
        }
    }
}
