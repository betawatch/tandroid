// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zt2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu2 b;

    public /* synthetic */ zt2(wu2 wu2Var, byte b) {
        this.a = b;
        this.b = wu2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final wu2 wu2Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: bu2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        wu2 wu2Var2 = wu2Var;
                        switch (b3) {
                            case 0:
                                if (bvbVar2 == null) {
                                    wu2Var2.L = ((zeb) tLObject2).days;
                                    wu2Var2.K = (byte) 2;
                                } else {
                                    wu2Var2.K = (byte) 0;
                                }
                                wu2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (bvbVar2 == null) {
                                    wu2Var2.b0 = (iwb) tLObject2;
                                    wu2Var2.J = (byte) 2;
                                } else {
                                    wu2Var2.J = (byte) 0;
                                }
                                wu2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    zjd zjdVar = (zjd) tLObject;
                    if (zjdVar.message.length() != 0) {
                        pm.h3(new he2(wu2Var, zjdVar, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: bu2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        wu2 wu2Var2 = wu2Var;
                        switch (b32) {
                            case 0:
                                if (bvbVar2 == null) {
                                    wu2Var2.L = ((zeb) tLObject2).days;
                                    wu2Var2.K = (byte) 2;
                                } else {
                                    wu2Var2.K = (byte) 0;
                                }
                                wu2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (bvbVar2 == null) {
                                    wu2Var2.b0 = (iwb) tLObject2;
                                    wu2Var2.J = (byte) 2;
                                } else {
                                    wu2Var2.J = (byte) 0;
                                }
                                wu2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
