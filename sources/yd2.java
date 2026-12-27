// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke2 b;
    public final /* synthetic */ df[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ yd2(ke2 ke2Var, df[] dfVarArr, int i, byte b) {
        this.a = b;
        this.b = ke2Var;
        this.c = dfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        df[] dfVarArr = this.c;
        final ke2 ke2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    final byte b3 = 1;
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zd2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            ke2 ke2Var2 = ke2Var;
                            switch (b4) {
                                case 0:
                                    ke2Var2.k0(i2);
                                    break;
                                default:
                                    ke2Var2.i0(i2);
                                    break;
                            }
                        }
                    });
                    ke2Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            default:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zd2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            ke2 ke2Var2 = ke2Var;
                            switch (b4) {
                                case 0:
                                    ke2Var2.k0(i2);
                                    break;
                                default:
                                    ke2Var2.i0(i2);
                                    break;
                            }
                        }
                    });
                    ke2Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
