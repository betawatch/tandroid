// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip0 b;

    public /* synthetic */ zo0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                bm.w1(ip0Var.j1);
                break;
            case 1:
                dv7.f(njc.t0).k(dv7.Y2, ip0Var.S1, Boolean.TRUE);
                break;
            case 2:
                dv7.f(njc.t0).k(dv7.Y2, ip0Var.S1, Boolean.FALSE);
                break;
            case 3:
                lt8 lt8Var = new lt8(ip0Var.n1, ip0Var.a, null, ip0Var.H0);
                lt8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ip0 ip0Var2 = ip0Var;
                        switch (b4) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                lt8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        ip0 ip0Var2 = ip0Var;
                        switch (b4) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                lt8Var.show();
                break;
            default:
                lt8 lt8Var2 = new lt8(ip0Var.n1, ip0Var.a, null, ip0Var.H0);
                lt8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ip0 ip0Var2 = ip0Var;
                        switch (b4) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                lt8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: dp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        ip0 ip0Var2 = ip0Var;
                        switch (b4) {
                            case 0:
                                yk5 yk5Var = ip0Var2.X1.r;
                                if (yk5Var != null) {
                                    yk5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                yk5 yk5Var2 = ip0Var2.X1.r;
                                if (yk5Var2 != null) {
                                    yk5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                lt8Var2.show();
                break;
        }
    }
}
