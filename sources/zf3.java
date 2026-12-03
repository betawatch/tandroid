// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class zf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ vu2 d;

    public /* synthetic */ zf3(bg3 bg3Var, Runnable runnable, vu2 vu2Var, byte b) {
        this.a = b;
        this.b = bg3Var;
        this.c = runnable;
        this.d = vu2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final vu2 vu2Var = this.d;
        final Runnable runnable = this.c;
        bg3 bg3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bg3Var.a.execute(new Runnable() { // from class: xf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        vu2 vu2Var2 = vu2Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((dg3) vu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((dg3) vu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                dg3 dg3Var = (dg3) vu2Var2.a;
                                try {
                                    runnable2.run();
                                    dg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    dg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                bg3Var.a.execute(new Runnable() { // from class: xf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        vu2 vu2Var2 = vu2Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((dg3) vu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((dg3) vu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                dg3 dg3Var = (dg3) vu2Var2.a;
                                try {
                                    runnable2.run();
                                    dg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    dg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                bg3Var.a.execute(new Runnable() { // from class: xf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        vu2 vu2Var2 = vu2Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((dg3) vu2Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((dg3) vu2Var2.a).l(e2);
                                    return;
                                }
                            default:
                                dg3 dg3Var = (dg3) vu2Var2.a;
                                try {
                                    runnable2.run();
                                    dg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    dg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
