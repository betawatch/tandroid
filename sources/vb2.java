// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc2 b;
    public final /* synthetic */ wd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ vb2(hc2 hc2Var, wd[] wdVarArr, int i, byte b) {
        this.a = b;
        this.b = hc2Var;
        this.c = wdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        wd[] wdVarArr = this.c;
        final hc2 hc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    final byte b3 = 1;
                    wdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: wb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            hc2 hc2Var2 = hc2Var;
                            switch (b4) {
                                case 0:
                                    hc2Var2.c0(i2);
                                    break;
                                default:
                                    hc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    hc2Var.showDialog(wdVarArr[0]);
                    break;
                }
                break;
            default:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: wb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            hc2 hc2Var2 = hc2Var;
                            switch (b4) {
                                case 0:
                                    hc2Var2.c0(i2);
                                    break;
                                default:
                                    hc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    hc2Var.showDialog(wdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
