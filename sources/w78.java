// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w78 extends FrameLayout {
    public final Paint a;
    public float b;
    public mva c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        mva mvaVar = this.c;
        if (mvaVar != null) {
            mvaVar.d();
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2) {
            this.b = f;
            TextView textView = this.d.V;
            if (textView != null) {
                textView.setAlpha((f * 0.2f) + 0.8f);
            }
            invalidate();
            return;
        }
        float f2 = this.b;
        if (f2 == f) {
            return;
        }
        mva mvaVar2 = new mva(new on4(f2 * 100.0f));
        nva nvaVar = new nva(f * 100.0f);
        nvaVar.b(z ? 500.0f : 650.0f);
        nvaVar.a(1.0f);
        mvaVar2.m = nvaVar;
        this.c = mvaVar2;
        mvaVar2.b(new f20(this, (byte) 10));
        this.c.a(new fx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = wtb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(wtb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(of6.a0 ? getWidth() - ol.M(28.0f) : ol.M(28.0f), -ol.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
