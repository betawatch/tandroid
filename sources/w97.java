// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w97 extends bn {
    public final /* synthetic */ y97 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w97(y97 y97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = y97Var;
    }

    @Override // bn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        y97 y97Var = this.a;
        int i6 = y97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        y97Var.c.set((int) f, ft8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
