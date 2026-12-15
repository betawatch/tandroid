// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vo2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ fp2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo2(fp2 fp2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = fp2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + bm.M(1.0f);
        int M = bm.M(36.0f);
        RectF rectF = bm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, bm.M(4.0f) + y);
        eyb.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), eyb.q0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.h1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - bm.M(24.0f)) * 0.8333333f) + bm.M(88.0f));
    }
}
