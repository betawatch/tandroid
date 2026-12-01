// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
