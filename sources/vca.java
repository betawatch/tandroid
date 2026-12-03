// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vca implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ wca b;

    public vca(wca wcaVar, Runnable runnable) {
        this.b = wcaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new is9((Object) this, (Object) tLObject, (Object) this.a, (byte) 15));
    }
}
