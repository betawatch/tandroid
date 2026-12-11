// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v87 extends an {
    public final /* synthetic */ x87 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v87(x87 x87Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = x87Var;
    }

    @Override // an, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        x87 x87Var = this.a;
        int i6 = x87Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        x87Var.c.set((int) f, zr8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
