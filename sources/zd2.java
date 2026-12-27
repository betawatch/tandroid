// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le2 b;
    public final /* synthetic */ df[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ zd2(le2 le2Var, df[] dfVarArr, int i, byte b) {
        this.a = b;
        this.b = le2Var;
        this.c = dfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        df[] dfVarArr = this.c;
        final le2 le2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    final byte b3 = 1;
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ae2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            le2 le2Var2 = le2Var;
                            switch (b4) {
                                case 0:
                                    le2Var2.k0(i2);
                                    break;
                                default:
                                    le2Var2.i0(i2);
                                    break;
                            }
                        }
                    });
                    le2Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            default:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ae2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            le2 le2Var2 = le2Var;
                            switch (b4) {
                                case 0:
                                    le2Var2.k0(i2);
                                    break;
                                default:
                                    le2Var2.i0(i2);
                                    break;
                            }
                        }
                    });
                    le2Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
