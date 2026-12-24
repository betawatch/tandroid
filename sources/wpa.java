// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wpa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ xpa b;

    public wpa(xpa xpaVar, Runnable runnable) {
        this.b = xpaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new dd9(this, tLObject, this.a, (byte) 27));
    }
}
