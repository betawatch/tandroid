// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wr8 extends mr8 {
    public final TLRPC.Document b;
    public final Object c;

    public wr8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        fc7.N2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = fc7.D4(document) || fc7.X4(document);
        fc7.Q2(document, true);
        imageReceiver.a0(gu5.b(document), "38_38", os3.f(document, p0c.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // mr8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
