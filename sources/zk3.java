// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zk3 extends View implements vsb {
    public final qm0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final ie3 f;

    public zk3(Context context) {
        super(context);
        this.a = new qm0(380L, this, q53.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new ie3(this, (byte) 11);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.e3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        gl.W1(f, rectF, rectF2, rectF3);
        float V1 = gl.V1(f, gl.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, V1, V1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(gl.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - gl.M(15.0f), gl.M(30.0f) + gl.M(12.0f), gl.M(30.0f) + r6);
    }

    @Override // vsb
    public final void updateColors() {
        this.b.setColor(ctb.w0(null, ctb.Yl, false));
        invalidate();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
