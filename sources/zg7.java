// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zg7 extends co {
    public final /* synthetic */ bh7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg7(bh7 bh7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = bh7Var;
    }

    @Override // co, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        bh7 bh7Var = this.a;
        int i6 = bh7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        bh7Var.c.set((int) f, j19.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
