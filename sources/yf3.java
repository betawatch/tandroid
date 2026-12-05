// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ p35 d;

    public /* synthetic */ yf3(ag3 ag3Var, Runnable runnable, p35 p35Var, byte b) {
        this.a = b;
        this.b = ag3Var;
        this.c = runnable;
        this.d = p35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final p35 p35Var = this.d;
        final Runnable runnable = this.c;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ag3Var.a.execute(new Runnable() { // from class: wf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        p35 p35Var2 = p35Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((cg3) p35Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((cg3) p35Var2.a).l(e2);
                                    return;
                                }
                            default:
                                cg3 cg3Var = (cg3) p35Var2.a;
                                try {
                                    runnable2.run();
                                    cg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    cg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                ag3Var.a.execute(new Runnable() { // from class: wf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        p35 p35Var2 = p35Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((cg3) p35Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((cg3) p35Var2.a).l(e2);
                                    return;
                                }
                            default:
                                cg3 cg3Var = (cg3) p35Var2.a;
                                try {
                                    runnable2.run();
                                    cg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    cg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                ag3Var.a.execute(new Runnable() { // from class: wf3
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        p35 p35Var2 = p35Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((cg3) p35Var2.a).l(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((cg3) p35Var2.a).l(e2);
                                    return;
                                }
                            default:
                                cg3 cg3Var = (cg3) p35Var2.a;
                                try {
                                    runnable2.run();
                                    cg3Var.k(null);
                                    return;
                                } catch (Exception e3) {
                                    cg3Var.l(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
