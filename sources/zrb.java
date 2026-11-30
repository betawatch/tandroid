// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zrb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftb b;

    public /* synthetic */ zrb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ftb ftbVar = this.b;
        switch (b) {
            case 0:
                ftbVar.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: yrb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ftb ftbVar2 = ftbVar;
                        switch (b3) {
                            case 0:
                                ftbVar2.Z0(tLObject2);
                                break;
                            default:
                                ftbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        ftbVar2.Y0 = tL_wallPaper;
                                        ftbVar2.f1(false);
                                        ftbVar2.n1();
                                        ftbVar2.W0.add(0, ftbVar2.Y0);
                                        dtb dtbVar = ftbVar2.S0;
                                        if (dtbVar != null) {
                                            dtbVar.f();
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
                gl.d3(new Runnable() { // from class: yrb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ftb ftbVar2 = ftbVar;
                        switch (b32) {
                            case 0:
                                ftbVar2.Z0(tLObject2);
                                break;
                            default:
                                ftbVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        ftbVar2.Y0 = tL_wallPaper;
                                        ftbVar2.f1(false);
                                        ftbVar2.n1();
                                        ftbVar2.W0.add(0, ftbVar2.Y0);
                                        dtb dtbVar = ftbVar2.S0;
                                        if (dtbVar != null) {
                                            dtbVar.f();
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
