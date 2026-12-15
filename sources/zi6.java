// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj6 b;

    public /* synthetic */ zi6(mj6 mj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                mj6Var.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: ti6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b3) {
                            case 0:
                                mj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        mj6Var2.finishFragment();
                                        break;
                                    } else {
                                        j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        mj6Var2.finishFragment();
                                        break;
                                    } else {
                                        mj6Var2.b.b(false);
                                        j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                        break;
                                    }
                                } else {
                                    mj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: ti6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b32) {
                            case 0:
                                mj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        mj6Var2.finishFragment();
                                        break;
                                    } else {
                                        j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        mj6Var2.finishFragment();
                                        break;
                                    } else {
                                        mj6Var2.b.b(false);
                                        j4c.x(null, 2131743437, m41.b0(mj6Var2), null);
                                        break;
                                    }
                                } else {
                                    mj6Var2.b.b(false);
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
