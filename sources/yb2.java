// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc2 b;
    public final /* synthetic */ ce[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ yb2(kc2 kc2Var, ce[] ceVarArr, int i, byte b) {
        this.a = b;
        this.b = kc2Var;
        this.c = ceVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ce[] ceVarArr = this.c;
        final kc2 kc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    final byte b3 = 1;
                    ceVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            kc2 kc2Var2 = kc2Var;
                            switch (b4) {
                                case 0:
                                    kc2Var2.d0(i2);
                                    break;
                                default:
                                    kc2Var2.b0(i2);
                                    break;
                            }
                        }
                    });
                    kc2Var.showDialog(ceVarArr[0]);
                    break;
                }
                break;
            default:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            kc2 kc2Var2 = kc2Var;
                            switch (b4) {
                                case 0:
                                    kc2Var2.d0(i2);
                                    break;
                                default:
                                    kc2Var2.b0(i2);
                                    break;
                            }
                        }
                    });
                    kc2Var.showDialog(ceVarArr[0]);
                    break;
                }
                break;
        }
    }
}
