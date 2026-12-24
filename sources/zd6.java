// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd6 implements Runnable {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ TLRPC.TL_messages_botApp e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ zd6(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = user;
        this.e = tL_messages_botApp;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        String str = LaunchActivity.J1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.L1) {
            return;
        }
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed()) {
            return;
        }
        TLRPC.User user = this.d;
        long j = user.id;
        TLRPC.TL_messages_botApp tL_messages_botApp = this.e;
        TLRPC.BotApp botApp = tL_messages_botApp.app;
        boolean z = this.f.get();
        int i = this.c;
        String str2 = this.h;
        boolean z2 = this.n;
        boolean z3 = this.r;
        ind b = ind.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
            nnf.c(launchActivity.S, user.id);
            sz0 sz0Var = new sz0(launchActivity, eVar.getResourceProvider());
            kz0 kz0Var = sz0Var.H;
            if (kz0Var != null) {
                kz0Var.setWasOpenedByLinkIntent(this.s);
            }
            sz0Var.B(!z2);
            if (z3) {
                sz0Var.C(true, false, sz0Var.j0);
            }
            sz0Var.F0 = false;
            sz0Var.p0 = launchActivity;
            sz0Var.x(eVar, b);
            sz0Var.show();
            if (tL_messages_botApp.inactive || this.w) {
                TLRPC.User a2 = pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M));
                ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(sz0Var.L).b.bots;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        tL_attachMenuBot = null;
                        break;
                    }
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                    i2++;
                    tL_attachMenuBot = tL_attachMenuBot2;
                    if (tL_attachMenuBot.bot_id == sz0Var.M) {
                        break;
                    }
                }
                if (tL_attachMenuBot != null) {
                    cn.h3(new a30(sz0Var, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? xo6.a0(null, null, 2131753093, a2.first_name) : xo6.a0(null, null, 2131753092, a2.first_name) : xo6.a0(null, null, 2131753094, a2.first_name), (byte) 25), 200L);
                }
            }
        }
    }
}
