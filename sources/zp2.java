// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zp2 extends ScrollView {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ jq2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp2(jq2 jq2Var, Context context, LinearLayout linearLayout) {
        super(context);
        this.b = jq2Var;
        this.a = linearLayout;
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float y = this.a.getY() + cm.M(1.0f);
        int M = cm.M(36.0f);
        RectF rectF = cm.P;
        rectF.set((getMeasuredWidth() - M) / 2.0f, y, (getMeasuredWidth() + M) / 2.0f, cm.M(4.0f) + y);
        j6c.q0.setColor(-10790053);
        canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((LinearLayout.LayoutParams) this.b.k1.getLayoutParams()).height = (int) (((View.MeasureSpec.getSize(i) - cm.M(24.0f)) * 0.8333333f) + cm.M(88.0f));
    }
}
