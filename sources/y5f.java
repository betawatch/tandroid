// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y5f implements q6f {
    public final k13 a;
    public final String b;
    public final m6f c;
    public final bqd d;
    public final Paint e = new Paint(1);
    private final Path f = new Path();
    public r6f h;
    public int n;
    public boolean r;

    public y5f(k13 k13Var, int i, TLRPC.BotInlineResult botInlineResult, bqd bqdVar) {
        this.a = k13Var;
        this.d = bqdVar;
        String w = g6f.w(i, botInlineResult);
        this.b = w;
        this.c = g6f.h(w);
    }

    public final void a(Canvas canvas, float f, float f2) {
        int i;
        m6f m6fVar = this.c;
        if (m6fVar == null || (i = this.n) <= 0) {
            return;
        }
        int min = Math.min(g6f.c(this.b, m6fVar, i), an.M(320.0f));
        float M = an.M(pwa.U0);
        canvas.save();
        canvas.translate(f, f2);
        this.f.rewind();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, this.n, min);
        this.f.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.f);
        int u0 = fqd.u0(fqd.lb, this.d) | (-16777216);
        Paint paint = this.e;
        paint.setColor(u0);
        canvas.drawRect(rectF, paint);
        r6f r6fVar = this.h;
        if (r6fVar != null && r6fVar.c(canvas, this.n)) {
            this.a.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    public final void c(int i) {
        m6f m6fVar = this.c;
        if (m6fVar == null || i <= 0) {
            return;
        }
        this.n = i;
        m6fVar.m(i);
        if (this.r) {
            return;
        }
        this.r = true;
        m6fVar.k(x6f.a(this.d, true));
        r6f r6fVar = this.h;
        if (r6fVar == null) {
            r6fVar = new r6f(this, an.p);
            this.h = r6fVar;
        }
        r6fVar.b(m6fVar);
        this.h.q(true);
        g6f.u(m6fVar);
    }

    @Override // q6f
    public final void h() {
        this.a.invalidate();
    }

    @Override // q6f
    public final void k() {
        k13 k13Var = this.a;
        k13Var.requestLayout();
        k13Var.invalidate();
    }

    @Override // q6f
    public final void d() {
    }

    @Override // q6f
    public final void b(boolean z) {
    }

    @Override // q6f
    public final void setCursor(String str) {
    }
}
