// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xnb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ nob c;

    public xnb(nob nobVar, long j, ege egeVar) {
        this.c = nobVar;
        this.a = j;
        this.b = egeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new oh9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
