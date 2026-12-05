// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wn8 extends mn8 {
    public final TLRPC.Document b;
    public final Object c;

    public wn8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        e97.I2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = e97.u4(document) || e97.N4(document);
        e97.L2(document, true);
        imageReceiver.c0(lr5.b(document), "38_38", nr3.f(document, lvb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // mn8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
