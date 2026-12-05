// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xcb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ mdb c;

    public xcb(mdb mdbVar, long j, fkc fkcVar) {
        this.c = mdbVar;
        this.a = j;
        this.b = fkcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new s79((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
