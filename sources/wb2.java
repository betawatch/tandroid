// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;
    public final /* synthetic */ ze[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ wb2(ec2 ec2Var, ze[] zeVarArr, int i, byte b) {
        this.a = b;
        this.b = ec2Var;
        this.c = zeVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ze[] zeVarArr = this.c;
        final ec2 ec2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    final byte b3 = 1;
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: xb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            ec2 ec2Var2 = ec2Var;
                            switch (b4) {
                                case 0:
                                    ec2Var2.k0(i2);
                                    break;
                                default:
                                    ec2Var2.i0(i2);
                                    break;
                            }
                        }
                    });
                    ec2Var.showDialog(zeVarArr[0]);
                    break;
                }
                break;
            default:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: xb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            ec2 ec2Var2 = ec2Var;
                            switch (b4) {
                                case 0:
                                    ec2Var2.k0(i2);
                                    break;
                                default:
                                    ec2Var2.i0(i2);
                                    break;
                            }
                        }
                    });
                    ec2Var.showDialog(zeVarArr[0]);
                    break;
                }
                break;
        }
    }
}
