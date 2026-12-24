// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ ef[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ zp1(yx1 yx1Var, ef[] efVarArr, int i, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = efVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ef[] efVarArr = this.c;
        final yx1 yx1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    final byte b3 = 1;
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: iq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            yx1 yx1Var2 = yx1Var;
                            switch (b4) {
                                case 0:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    yx1Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
            case 1:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: iq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            yx1 yx1Var2 = yx1Var;
                            switch (b4) {
                                case 0:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    yx1Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
            default:
                ef efVar3 = efVarArr[0];
                if (efVar3 != null) {
                    final byte b4 = 2;
                    efVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: iq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            yx1 yx1Var2 = yx1Var;
                            switch (b42) {
                                case 0:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    yx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    yx1Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
        }
    }
}
