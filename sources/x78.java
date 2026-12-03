// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x78 extends FrameLayout {
    public final Paint a;
    public float b;
    public nva c;
    public final /* synthetic */ p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        nva nvaVar = this.c;
        if (nvaVar != null) {
            nvaVar.d();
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
        nva nvaVar2 = new nva(new qn4(f2 * 100.0f));
        ova ovaVar = new ova(f * 100.0f);
        ovaVar.b(z ? 500.0f : 650.0f);
        ovaVar.a(1.0f);
        nvaVar2.m = ovaVar;
        this.c = nvaVar2;
        nvaVar2.b(new g20(this, (byte) 10));
        this.c.a(new gx0(this, (byte) 7));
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
        canvas.drawCircle(qf6.a0 ? getWidth() - pl.M(28.0f) : pl.M(28.0f), -pl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
