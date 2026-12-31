// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xu2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv2 b;

    public /* synthetic */ xu2(uv2 uv2Var, byte b) {
        this.a = b;
        this.b = uv2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final uv2 uv2Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: zu2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        uv2 uv2Var2 = uv2Var;
                        switch (b3) {
                            case 0:
                                if (jxbVar2 == null) {
                                    uv2Var2.L = ((hkb) tLObject2).days;
                                    uv2Var2.K = (byte) 2;
                                } else {
                                    uv2Var2.K = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (jxbVar2 == null) {
                                    uv2Var2.b0 = (qyb) tLObject2;
                                    uv2Var2.J = (byte) 2;
                                } else {
                                    uv2Var2.J = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    vjd vjdVar = (vjd) tLObject;
                    if (vjdVar.message.length() != 0) {
                        pm.h3(new cf2(uv2Var, vjdVar, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: zu2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        uv2 uv2Var2 = uv2Var;
                        switch (b32) {
                            case 0:
                                if (jxbVar2 == null) {
                                    uv2Var2.L = ((hkb) tLObject2).days;
                                    uv2Var2.K = (byte) 2;
                                } else {
                                    uv2Var2.K = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (jxbVar2 == null) {
                                    uv2Var2.b0 = (qyb) tLObject2;
                                    uv2Var2.J = (byte) 2;
                                } else {
                                    uv2Var2.J = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
