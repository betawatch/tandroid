// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y76 implements Runnable {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ k2d d;
    public final /* synthetic */ cdd e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ y76(LaunchActivity launchActivity, e eVar, int i, k2d k2dVar, cdd cddVar, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = k2dVar;
        this.e = cddVar;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wrb wrbVar;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.K1) {
            return;
        }
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed()) {
            return;
        }
        k2d k2dVar = this.d;
        long j = k2dVar.id;
        cdd cddVar = this.e;
        qsb qsbVar = cddVar.app;
        boolean z = this.f.get();
        int i = this.c;
        String str2 = this.h;
        boolean z2 = this.n;
        boolean z3 = this.r;
        t0g b = t0g.b(i, j, j, null, null, 3, 0, 0L, qsbVar, z, str2, k2dVar, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
            f1i.c(launchActivity.S, k2dVar.id);
            ny0 ny0Var = new ny0(launchActivity, eVar.getResourceProvider());
            fy0 fy0Var = ny0Var.H;
            if (fy0Var != null) {
                fy0Var.setWasOpenedByLinkIntent(this.s);
            }
            ny0Var.B(!z2);
            if (z3) {
                ny0Var.C(true, false, ny0Var.j0);
            }
            ny0Var.F0 = false;
            ny0Var.p0 = launchActivity;
            ny0Var.x(eVar, b);
            ny0Var.show();
            if (cddVar.inactive || this.w) {
                k2d b2 = mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
                ArrayList<wrb> arrayList = zz6.e0(ny0Var.L).b.bots;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        wrbVar = null;
                        break;
                    }
                    wrb wrbVar2 = arrayList.get(i2);
                    i2++;
                    wrbVar = wrbVar2;
                    if (wrbVar.bot_id == ny0Var.M) {
                        break;
                    }
                }
                if (wrbVar != null) {
                    nm.i3(new j20(ny0Var, wrbVar.show_in_side_menu ? wrbVar.show_in_attach_menu ? fj6.a0(null, null, 2131753093, b2.first_name) : fj6.a0(null, null, 2131753092, b2.first_name) : fj6.a0(null, null, 2131753094, b2.first_name), (byte) 25), 200L);
                }
            }
        }
    }
}
