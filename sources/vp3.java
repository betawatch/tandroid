// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xp3 b;
    public final /* synthetic */ vp7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ vp3(xp3 xp3Var, vp7 vp7Var, boolean z) {
        this.b = xp3Var;
        this.c = vp7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        vp7 vp7Var = this.c;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                xp3Var.b.presentFragment(z ? new FiltersSetupActivity() : new go4(vp7Var, null));
                break;
            default:
                xp3Var.b.getMessagesController().b5(vp7Var, !z);
                break;
        }
    }

    public /* synthetic */ vp3(xp3 xp3Var, boolean z, vp7 vp7Var) {
        this.b = xp3Var;
        this.d = z;
        this.c = vp7Var;
    }
}
