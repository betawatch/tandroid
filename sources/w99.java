// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w99 extends FrameLayout implements vsb {
    public final ne0 a;
    public final jv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final bc0 e;

    public w99(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new bc0((ysb) null);
        ne0 ne0Var = new ne0(getContext());
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(30.0f));
        jv jvVar = new jv(context);
        Paint paint2 = new Paint(1);
        jvVar.b = paint2;
        jvVar.c = jvVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = ctb.h5;
        paint2.setColor(ctb.w0(null, i, false));
        this.b = jvVar;
        jvVar.setAlpha(0.0f);
        addView(ne0Var, uxe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(jvVar, uxe.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(ctb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // vsb
    public final void updateColors() {
        this.c.setColor(ctb.w0(null, ctb.h5, false));
        invalidate();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
