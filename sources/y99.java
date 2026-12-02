// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class y99 extends FrameLayout implements xsb {
    public final ne0 a;
    public final jv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final bc0 e;

    public y99(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new bc0((atb) null);
        ne0 ne0Var = new ne0(getContext());
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(30.0f));
        jv jvVar = new jv(context);
        Paint paint2 = new Paint(1);
        jvVar.b = paint2;
        jvVar.c = jvVar.getContext().getDrawable(R.drawable.mini_boost_remove);
        int i = etb.h5;
        paint2.setColor(etb.w0(null, i, false));
        this.b = jvVar;
        jvVar.setAlpha(0.0f);
        addView(ne0Var, vxe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(jvVar, vxe.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(etb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override // xsb
    public final void updateColors() {
        this.c.setColor(etb.w0(null, etb.h5, false));
        invalidate();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
