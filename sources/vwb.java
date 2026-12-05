// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vwb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cyb b;

    public /* synthetic */ vwb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cyb cybVar = this.b;
        switch (b) {
            case 0:
                cybVar.getClass();
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: uwb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        cyb cybVar2 = cybVar;
                        switch (b3) {
                            case 0:
                                cybVar2.a1(tLObject2);
                                break;
                            default:
                                cybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        cybVar2.Y0 = tL_wallPaper;
                                        cybVar2.g1(false);
                                        cybVar2.o1();
                                        cybVar2.W0.add(0, cybVar2.Y0);
                                        ayb aybVar = cybVar2.S0;
                                        if (aybVar != null) {
                                            aybVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: uwb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        cyb cybVar2 = cybVar;
                        switch (b32) {
                            case 0:
                                cybVar2.a1(tLObject2);
                                break;
                            default:
                                cybVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        cybVar2.Y0 = tL_wallPaper;
                                        cybVar2.g1(false);
                                        cybVar2.o1();
                                        cybVar2.W0.add(0, cybVar2.Y0);
                                        ayb aybVar = cybVar2.S0;
                                        if (aybVar != null) {
                                            aybVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
