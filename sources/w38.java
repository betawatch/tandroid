// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w38 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z38 b;

    public /* synthetic */ w38(z38 z38Var, byte b) {
        this.a = b;
        this.b = z38Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final z38 z38Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: y38
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b2) {
                            case 0:
                                z38 z38Var2 = z38Var;
                                bvb bvbVar2 = bvbVar;
                                if (bvbVar2 != null && "SRP_ID_INVALID".equals(bvbVar2.text)) {
                                    ywd ywdVar = new ywd();
                                    i = ((e) z38Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new w38(z38Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new uv7((Object) z38Var2, (Object) z38Var2.b, (Object) z38Var2.d, (byte) 6));
                                    break;
                                }
                                break;
                            default:
                                z38 z38Var3 = z38Var;
                                bvb bvbVar3 = bvbVar;
                                i48 i48Var = z38Var3.e;
                                if (bvbVar3 != null && "SRP_ID_INVALID".equals(bvbVar3.text)) {
                                    ywd ywdVar2 = new ywd();
                                    i2 = ((e) i48Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(ywdVar2, new w38(z38Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (i48Var.H == null) {
                                        i48Var.H = new wdd();
                                    }
                                    z38Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 1:
                pm.h3(new x38(z38Var, tLObject, bvbVar));
                break;
            case 2:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: y38
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        switch (b3) {
                            case 0:
                                z38 z38Var2 = z38Var;
                                bvb bvbVar2 = bvbVar;
                                if (bvbVar2 != null && "SRP_ID_INVALID".equals(bvbVar2.text)) {
                                    ywd ywdVar = new ywd();
                                    i = ((e) z38Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new w38(z38Var2, (byte) 3), 8);
                                    break;
                                } else {
                                    Utilities.e.b(new uv7((Object) z38Var2, (Object) z38Var2.b, (Object) z38Var2.d, (byte) 6));
                                    break;
                                }
                                break;
                            default:
                                z38 z38Var3 = z38Var;
                                bvb bvbVar3 = bvbVar;
                                i48 i48Var = z38Var3.e;
                                if (bvbVar3 != null && "SRP_ID_INVALID".equals(bvbVar3.text)) {
                                    ywd ywdVar2 = new ywd();
                                    i2 = ((e) i48Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(ywdVar2, new w38(z38Var3, (byte) 4), 8);
                                    break;
                                } else {
                                    if (i48Var.H == null) {
                                        i48Var.H = new wdd();
                                    }
                                    z38Var3.a();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 3:
                pm.h3(new x38(z38Var, bvbVar, tLObject, b2));
                break;
            default:
                pm.h3(new x38(z38Var, bvbVar, tLObject, (byte) 2));
                break;
        }
    }
}
