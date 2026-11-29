// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ ie[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ zn1(zv1 zv1Var, ie[] ieVarArr, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = ieVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ie[] ieVarArr = this.c;
        final zv1 zv1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: xo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b3 = b2;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b3) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    zv1Var.showDialog(ieVarArr[0]);
                    break;
                }
                break;
            case 1:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    final byte b3 = 1;
                    ieVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: xo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b3;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b32) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    zv1Var.showDialog(ieVarArr[0]);
                    break;
                }
                break;
            default:
                ie ieVar3 = ieVarArr[0];
                if (ieVar3 != null) {
                    final byte b4 = 2;
                    ieVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: xo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b4;
                            int i2 = i;
                            zv1 zv1Var2 = zv1Var;
                            switch (b32) {
                                case 0:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    zv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    zv1Var.showDialog(ieVarArr[0]);
                    break;
                }
                break;
        }
    }
}
