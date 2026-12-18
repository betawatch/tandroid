// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y7c implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9c b;

    public /* synthetic */ y7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final f9c f9cVar = this.b;
        switch (b) {
            case 0:
                f9cVar.getClass();
                final byte b2 = 1;
                cm.f3(new Runnable() { // from class: x7c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        f9c f9cVar2 = f9cVar;
                        switch (b3) {
                            case 0:
                                f9cVar2.i1(tLObject2);
                                break;
                            default:
                                f9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        f9cVar2.b1 = tL_wallPaper;
                                        f9cVar2.o1(false);
                                        f9cVar2.w1();
                                        f9cVar2.Z0.add(0, f9cVar2.b1);
                                        d9c d9cVar = f9cVar2.V0;
                                        if (d9cVar != null) {
                                            d9cVar.f();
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
                cm.f3(new Runnable() { // from class: x7c
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        f9c f9cVar2 = f9cVar;
                        switch (b32) {
                            case 0:
                                f9cVar2.i1(tLObject2);
                                break;
                            default:
                                f9cVar2.getClass();
                                if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject2;
                                    if (tL_wallPaper.pattern) {
                                        f9cVar2.b1 = tL_wallPaper;
                                        f9cVar2.o1(false);
                                        f9cVar2.w1();
                                        f9cVar2.Z0.add(0, f9cVar2.b1);
                                        d9c d9cVar = f9cVar2.V0;
                                        if (d9cVar != null) {
                                            d9cVar.f();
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
