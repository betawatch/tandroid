// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zl8 extends pl8 {
    public final TLRPC.Document b;
    public final Object c;

    public zl8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        z77.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = z77.t4(document) || z77.M4(document);
        z77.K2(document, true);
        imageReceiver.c0(iq5.b(document), "38_38", rq3.f(document, etb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // pl8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
