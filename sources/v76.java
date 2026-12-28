// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v76 implements Runnable {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qzc d;
    public final /* synthetic */ iad e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ v76(LaunchActivity launchActivity, e eVar, int i, qzc qzcVar, iad iadVar, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = qzcVar;
        this.e = iadVar;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ppb ppbVar;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.K1) {
            return;
        }
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed()) {
            return;
        }
        qzc qzcVar = this.d;
        long j = qzcVar.id;
        iad iadVar = this.e;
        iqb iqbVar = iadVar.app;
        boolean z = this.f.get();
        int i = this.c;
        String str2 = this.h;
        boolean z2 = this.n;
        boolean z3 = this.r;
        zwf b = zwf.b(i, j, j, null, null, 3, 0, 0L, iqbVar, z, str2, qzcVar, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
            nxh.c(launchActivity.S, qzcVar.id);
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
            if (iadVar.inactive || this.w) {
                qzc b2 = gj7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M));
                ArrayList<ppb> arrayList = sy6.e0(ny0Var.L).b.bots;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        ppbVar = null;
                        break;
                    }
                    ppb ppbVar2 = arrayList.get(i2);
                    i2++;
                    ppbVar = ppbVar2;
                    if (ppbVar.bot_id == ny0Var.M) {
                        break;
                    }
                }
                if (ppbVar != null) {
                    nm.i3(new j20(ny0Var, ppbVar.show_in_side_menu ? ppbVar.show_in_attach_menu ? ki6.a0(null, null, 2131753093, b2.first_name) : ki6.a0(null, null, 2131753092, b2.first_name) : ki6.a0(null, null, 2131753094, b2.first_name), (byte) 25), 200L);
                }
            }
        }
    }
}
