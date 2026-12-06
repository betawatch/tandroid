// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ xg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.getClass();
                final byte b2 = 1;
                ul.e3(new Runnable() { // from class: rg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kh6 kh6Var2 = kh6Var;
                        switch (b3) {
                            case 0:
                                kh6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kh6Var2.finishFragment();
                                        break;
                                    } else {
                                        pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                        break;
                                    }
                                } else {
                                    h41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kh6Var2.finishFragment();
                                        break;
                                    } else {
                                        kh6Var2.b.b(false);
                                        pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                        break;
                                    }
                                } else {
                                    kh6Var2.b.b(false);
                                    h41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ul.e3(new Runnable() { // from class: rg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kh6 kh6Var2 = kh6Var;
                        switch (b32) {
                            case 0:
                                kh6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kh6Var2.finishFragment();
                                        break;
                                    } else {
                                        pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                        break;
                                    }
                                } else {
                                    h41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        kh6Var2.finishFragment();
                                        break;
                                    } else {
                                        kh6Var2.b.b(false);
                                        pvb.x(null, 2131743476, h41.b0(kh6Var2), null);
                                        break;
                                    }
                                } else {
                                    kh6Var2.b.b(false);
                                    h41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
