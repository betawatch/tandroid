// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj6 b;

    public /* synthetic */ xi6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: ri6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kj6 kj6Var2 = kj6Var;
                        switch (b3) {
                            case 0:
                                kj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kj6Var2.finishFragment();
                                        break;
                                    } else {
                                        c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kj6Var2.finishFragment();
                                        break;
                                    } else {
                                        kj6Var2.b.b(false);
                                        c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                        break;
                                    }
                                } else {
                                    kj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: ri6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kj6 kj6Var2 = kj6Var;
                        switch (b32) {
                            case 0:
                                kj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kj6Var2.finishFragment();
                                        break;
                                    } else {
                                        c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kj6Var2.finishFragment();
                                        break;
                                    } else {
                                        kj6Var2.b.b(false);
                                        c4c.x(null, 2131743437, m41.b0(kj6Var2), null);
                                        break;
                                    }
                                } else {
                                    kj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
