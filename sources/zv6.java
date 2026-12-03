// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class zv6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ pg0 d;

    public /* synthetic */ zv6(pg0 pg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = pg0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pg0 pg0Var = this.d;
        switch (b) {
            case 0:
                pl.e3(new i71(pg0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                pl.e3(new i71(pg0Var, (Object) tLObject, this.b, this.c, (byte) 5));
                break;
        }
    }
}
