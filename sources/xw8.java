// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xw8 extends nw8 {
    public final TLRPC.Document b;
    public final Object c;

    public xw8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        ug7.M2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = ug7.y4(document) || ug7.S4(document);
        ug7.P2(document, true);
        imageReceiver.b0(qy5.b(document), "38_38", av3.f(document, j6c.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // nw8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
