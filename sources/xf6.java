// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xf6 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Paint c;
    public final tub d;

    public xf6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new tub(hi6.M0(2131748543, null), 9.0f, bm.o());
                break;
            default:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new tub(hi6.M0(2131748543, null), 8.0f, bm.o());
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        tub tubVar = this.d;
        Object obj = this.b;
        Paint paint2 = this.c;
        switch (b) {
            case 0:
                float M = ((i3 + i5) / 2.0f) + bm.M(0.0f);
                RectF rectF = (RectF) obj;
                rectF.set(f, M - bm.M(6.0f), tubVar.j() + f + bm.M(8.0f), bm.M(6.0f) + M);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                this.d.c(bm.M(4.0f) + f, M, 1.0f, -1, canvas);
                break;
            case 1:
                float M2 = ((i3 + i5) / 2.0f) + bm.M(1.33f);
                RectF rectF2 = (RectF) obj;
                rectF2.set(f, M2 - bm.M(7.0f), tubVar.j() + f + bm.M(12.0f), bm.M(7.0f) + M2);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                this.d.c(bm.M(6.0f) + f, M2, 1.0f, -1, canvas);
                break;
            default:
                float M3 = ((i3 + i5) / 2.0f) + bm.M(1.0f);
                paint2.setColor(cyb.u0(cyb.xi, (yxb) obj));
                RectF rectF3 = bm.P;
                rectF3.set(f, M3 - bm.M(9.0f), bm.M(16.0f) + f + tubVar.c, bm.M(9.0f) + M3);
                canvas.drawRoundRect(rectF3, bm.M(9.0f), bm.M(9.0f), paint2);
                this.d.c(f + bm.M(8.0f), M3, 1.0f, -1, canvas);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return (int) (this.d.j() + bm.M(8.0f));
            case 1:
                return (int) (this.d.j() + bm.M(12.0f));
            default:
                return (int) (bm.M(16.0f) + this.d.c);
        }
    }

    public xf6(yxb yxbVar) {
        this.a = (byte) 2;
        this.b = yxbVar;
        this.d = new tub(hi6.M0(2131744797, null), 12.0f, bm.o());
        this.c = new Paint(1);
    }
}
