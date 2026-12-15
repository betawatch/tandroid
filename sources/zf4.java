// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zf4 {
    public final int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public zf4(View view) {
        this.h = new Paint(1);
        this.d = new gn(350L, view, f73.h);
        this.f = new ta9(view);
        this.g = new e61(view);
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.r(true, true);
        ioVar.setCallback(view);
        ioVar.N = (int) (bm.q.x * 0.3f);
        this.b = false;
        ioVar.t(ki6.M0(2131746081, null), false, true);
        String M0 = ki6.M0(2131746080, null);
        TextPaint textPaint = ioVar.a;
        this.a = (int) Math.ceil(Math.max(textPaint.measureText(M0), textPaint.measureText(ki6.M0(2131746081, null))));
    }

    public final void a(hf4 hf4Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == hf4Var) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (hf4Var.W0 > ((hf4) arrayList.get(i)).W0) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.add(i, hf4Var);
        } else {
            arrayList.add(hf4Var);
        }
    }

    public final void b(boolean z) {
        tr3 tr3Var = (tr3) this.f;
        yf4 yf4Var = (yf4) this.h;
        if (z) {
            tr3Var.a(yf4Var);
            yf4Var.run();
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            tr3Var.a(yf4Var);
            tr3Var.c(yf4Var, 20L);
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f, float f2, int i, boolean z, boolean z2) {
        Paint paint = (Paint) this.h;
        ta9 ta9Var = (ta9) this.f;
        io ioVar = (io) this.e;
        if (z != this.b) {
            this.b = z;
            ioVar.t(ki6.M0(z ? 2131746080 : 2131746081, null), true, true);
        }
        int c = (int) (ioVar.c() + bm.M(23.66f));
        float M = bm.M(17.66f);
        rectF.set(f - c, f2 - M, f, f2);
        float a = ((e61) this.g).a(0.02f) * ((gn) this.d).d(z2);
        if (a > 0.0f) {
            paint.setColor(hp2.o(i, 30));
            canvas.save();
            canvas.scale(a, a, f, f2);
            float f3 = M / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
            ioVar.setBounds((int) (rectF.left + bm.M(6.0f)), (int) rectF.top, (int) (rectF.right - bm.M(17.66f)), (int) rectF.bottom);
            ioVar.u(i);
            ioVar.draw(canvas);
            float M2 = bm.M(14.0f);
            int M3 = (int) ((rectF.right - bm.M(3.33f)) - M2);
            float f4 = M2 / 2.0f;
            ta9Var.setBounds(M3, (int) ((rectF.centerY() - f4) + bm.M(0.33f)), (int) (rectF.right - bm.M(3.33f)), (int) (rectF.centerY() + f4 + bm.M(0.33f)));
            Paint paint2 = ta9Var.b;
            paint2.setColor(i);
            paint2.setAlpha(ta9Var.d);
            boolean z3 = !z;
            if (ta9Var.e != z3) {
                ta9Var.e = z3;
                ta9Var.a.invalidate();
            }
            ta9Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void d(boolean z) {
        this.c = z;
        ((e61) this.g).c(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zf4(int i, int i2, tr3 tr3Var) {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.c = false;
        this.g = new yf4(this, (byte) 0);
        this.h = new yf4(this, (byte) 1);
        this.a = i;
        this.b = i2;
        this.f = tr3Var;
    }
}
