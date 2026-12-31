// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zk3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ uh2 b;
    public final /* synthetic */ mf7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ zk3(uh2 uh2Var, mf7 mf7Var, boolean z) {
        this.b = uh2Var;
        this.c = mf7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        mf7 mf7Var = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                ((jl3) uh2Var.c).presentFragment(z ? new FiltersSetupActivity() : new yh4(mf7Var, null));
                break;
            default:
                ((jl3) uh2Var.c).getMessagesController().b5(mf7Var, !z);
                break;
        }
    }

    public /* synthetic */ zk3(uh2 uh2Var, boolean z, mf7 mf7Var) {
        this.b = uh2Var;
        this.d = z;
        this.c = mf7Var;
    }
}
