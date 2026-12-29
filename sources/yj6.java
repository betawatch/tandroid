// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk6 b;

    public /* synthetic */ yj6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                kk6Var.getClass();
                final byte b2 = 1;
                nm.h3(new Runnable() { // from class: sj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        psb psbVar = psb.a;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kk6 kk6Var2 = kk6Var;
                        switch (b3) {
                            case 0:
                                kk6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!mob.d(psbVar, tLObject2)) {
                                        kk6Var2.finishFragment();
                                        break;
                                    } else {
                                        mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                        break;
                                    }
                                } else {
                                    v41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!mob.d(psbVar, tLObject2)) {
                                        kk6Var2.finishFragment();
                                        break;
                                    } else {
                                        kk6Var2.b.b(false);
                                        mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                        break;
                                    }
                                } else {
                                    kk6Var2.b.b(false);
                                    v41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: sj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        psb psbVar = psb.a;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        kk6 kk6Var2 = kk6Var;
                        switch (b32) {
                            case 0:
                                kk6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!mob.d(psbVar, tLObject2)) {
                                        kk6Var2.finishFragment();
                                        break;
                                    } else {
                                        mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                        break;
                                    }
                                } else {
                                    v41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!mob.d(psbVar, tLObject2)) {
                                        kk6Var2.finishFragment();
                                        break;
                                    } else {
                                        kk6Var2.b.b(false);
                                        mob.w(null, 2131743294, v41.b0(kk6Var2), null);
                                        break;
                                    }
                                } else {
                                    kk6Var2.b.b(false);
                                    v41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
