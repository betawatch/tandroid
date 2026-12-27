// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wnb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ mc6 b;
    public final /* synthetic */ nob c;

    public wnb(nob nobVar, long j, mc6 mc6Var) {
        this.c = nobVar;
        this.a = j;
        this.b = mc6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new oh9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
