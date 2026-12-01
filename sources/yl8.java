// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yl8 extends ol8 {
    public final TLRPC.Document b;
    public final Object c;

    public yl8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        a87.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = a87.t4(document) || a87.M4(document);
        a87.K2(document, true);
        imageReceiver.c0(jq5.b(document), "38_38", sq3.f(document, ctb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // ol8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
