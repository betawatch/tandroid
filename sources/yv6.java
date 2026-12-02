// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yv6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ og0 d;

    public /* synthetic */ yv6(og0 og0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = og0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        og0 og0Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new h71(og0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                ol.d3(new h71(og0Var, (Object) tLObject, this.b, this.c, (byte) 5));
                break;
        }
    }
}
