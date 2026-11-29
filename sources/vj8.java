// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vj8 extends lj8 {
    public final TLRPC.Document b;
    public final Object c;

    public vj8(Object obj, TLRPC.Document document) {
        this.b = document;
        this.c = obj;
        s67.H2(document);
        ImageReceiver imageReceiver = this.a;
        boolean z = s67.t4(document) || s67.M4(document);
        s67.K2(document, true);
        imageReceiver.c0(ep5.b(document), "38_38", sq3.f(document, brb.cd, 1.0f, null), document.size, z ? "webp" : null, obj, 0);
    }

    @Override // lj8
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
