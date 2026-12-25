// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ ef[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ xp1(wx1 wx1Var, ef[] efVarArr, int i, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = efVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ef[] efVarArr = this.c;
        final wx1 wx1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    final byte b3 = 1;
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: gq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            wx1 wx1Var2 = wx1Var;
                            switch (b4) {
                                case 0:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    wx1Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
            case 1:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: gq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            wx1 wx1Var2 = wx1Var;
                            switch (b4) {
                                case 0:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    wx1Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
            default:
                ef efVar3 = efVarArr[0];
                if (efVar3 != null) {
                    final byte b4 = 2;
                    efVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: gq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            wx1 wx1Var2 = wx1Var;
                            switch (b42) {
                                case 0:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    wx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    wx1Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
        }
    }
}
