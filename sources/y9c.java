// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y9c implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;

    public /* synthetic */ y9c(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final gac gacVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: aac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gac gacVar2 = gacVar;
                        switch (b4) {
                            case 0:
                                gacVar2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                gacVar2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new bac(gacVar, tL_error, b2));
                break;
            case 2:
                gl.d3(new bac(gacVar, tL_error, b3));
                break;
            case 3:
                gl.d3(new bac(gacVar, tL_error, (byte) 2));
                break;
            default:
                gacVar.getClass();
                gl.d3(new Runnable() { // from class: aac
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gac gacVar2 = gacVar;
                        switch (b4) {
                            case 0:
                                gacVar2.n0(tLObject2, tL_error2);
                                break;
                            default:
                                gacVar2.o0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
