// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp0 b;

    public /* synthetic */ yo0(hp0 hp0Var, byte b) {
        this.a = b;
        this.b = hp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                bm.x1(hp0Var.j1);
                break;
            case 1:
                xw7.f(znc.t0).k(xw7.Y2, hp0Var.S1, Boolean.TRUE);
                break;
            case 2:
                xw7.f(znc.t0).k(xw7.Y2, hp0Var.S1, Boolean.FALSE);
                break;
            case 3:
                yv8 yv8Var = new yv8(hp0Var.n1, hp0Var.a, null, hp0Var.H0);
                yv8Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: bp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        hp0 hp0Var2 = hp0Var;
                        switch (b4) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                yv8Var.setOnShowListener(new DialogInterface.OnShowListener() { // from class: cp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b2;
                        hp0 hp0Var2 = hp0Var;
                        switch (b4) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                yv8Var.show();
                break;
            default:
                yv8 yv8Var2 = new yv8(hp0Var.n1, hp0Var.a, null, hp0Var.H0);
                yv8Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: bp0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        hp0 hp0Var2 = hp0Var;
                        switch (b4) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(false);
                                    break;
                                }
                                break;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
                yv8Var2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: cp0
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        byte b4 = b3;
                        hp0 hp0Var2 = hp0Var;
                        switch (b4) {
                            case 0:
                                im5 im5Var = hp0Var2.X1.r;
                                if (im5Var != null) {
                                    im5Var.setPaused(true);
                                    break;
                                }
                                break;
                            default:
                                im5 im5Var2 = hp0Var2.X1.r;
                                if (im5Var2 != null) {
                                    im5Var2.setPaused(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                yv8Var2.show();
                break;
        }
    }
}
