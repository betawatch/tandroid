// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class woa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ xoa b;

    public woa(xoa xoaVar, Runnable runnable) {
        this.b = xoaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ig9(this, tLObject, this.a, (byte) 26));
    }
}
