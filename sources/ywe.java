// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywe implements d6, yj7, t02, t18, tg9 {
    public final /* synthetic */ xxe a;

    public /* synthetic */ ywe(xxe xxeVar) {
        this.a = xxeVar;
    }

    @Override // yj7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override // t02
    public final void c(boolean z, boolean z2) {
        xxe xxeVar = this.a;
        xxeVar.Y0.j(xxeVar.V0.f(), z, z2);
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override // d6
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        if (apa.f()) {
            xxe xxeVar = this.a;
            if (xxeVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                xxeVar.m1.n(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(ex7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        int i = b4gVar.a.f(519).d;
        xxe xxeVar = this.a;
        xxeVar.k1 = i;
        txe txeVar = xxeVar.v0;
        if (txeVar != null) {
            txeVar.setPadding(0, 0, 0, i);
        }
        awe aweVar = xxeVar.n;
        if (aweVar != null) {
            ((TextView) aweVar.d).setTranslationY((-xxeVar.k1) - xxeVar.j1);
        }
        xxeVar.h.setTranslationY(((-xxeVar.b1) - xxeVar.k1) - xxeVar.j1);
        xxeVar.K0();
        return b4g.b;
    }

    @Override // tg9
    public final void j() {
    }

    @Override // tg9
    public final void p(float f) {
    }
}
