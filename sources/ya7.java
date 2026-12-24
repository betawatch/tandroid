// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ya7 extends bn {
    public final /* synthetic */ ab7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya7(ab7 ab7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = ab7Var;
    }

    @Override // bn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        ab7 ab7Var = this.a;
        int i6 = ab7Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        ab7Var.c.set((int) f, vu8.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
