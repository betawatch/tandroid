// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zp3 extends View implements ypd {
    public final bp0 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    public final ag3 f;

    public zp3(Context context) {
        super(context);
        this.a = new bp0(380L, this, c93.h);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new ag3((Object) this, (byte) 15);
        updateColors();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an.i3(this.f, 3000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.a.e;
        RectF rectF = this.d;
        RectF rectF2 = this.c;
        RectF rectF3 = this.e;
        an.Z1(f, rectF, rectF2, rectF3);
        float Y1 = an.Y1(f, an.M(15.0f), 0);
        canvas.drawRoundRect(rectF3, Y1, Y1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int paddingTop = getPaddingTop();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(paddingTop + currentActionBarHeight, TLObject.FLAG_30));
        this.c.set(0.0f, 0.0f, getMeasuredWidth(), paddingTop);
        this.d.set(an.M(12.0f), ((currentActionBarHeight / 2) + paddingTop) - an.M(15.0f), an.M(30.0f) + an.M(12.0f), an.M(30.0f) + r6);
    }

    @Override // ypd
    public final void updateColors() {
        this.b.setColor(fqd.v0(null, fqd.Ql, false));
        invalidate();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
