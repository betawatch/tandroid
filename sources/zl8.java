// default package

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
