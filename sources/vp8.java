// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vp8 extends lp8 {
    public final TLRPC.Document b;
    public final Object c;

    public vp8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        xa7.S2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = xa7.G4(document) || xa7.a5(document);
        xa7.V2(document, true);
        imageReceiver.a0(yt5.b(document), "38_38", at3.f(document, aje.Wc, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // lp8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
