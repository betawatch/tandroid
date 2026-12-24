// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x76 implements Runnable {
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

    public /* synthetic */ x76(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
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
        String str = LaunchActivity.G1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.I1) {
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
        sdd b = sdd.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
            ndf.c(launchActivity.P, user.id);
            by0 by0Var = new by0(launchActivity, eVar.getResourceProvider());
            tx0 tx0Var = by0Var.E;
            if (tx0Var != null) {
                tx0Var.setWasOpenedByLinkIntent(this.s);
            }
            by0Var.B(!z2);
            if (z3) {
                by0Var.C(true, false, by0Var.g0);
            }
            by0Var.C0 = false;
            by0Var.m0 = launchActivity;
            by0Var.x(eVar, b);
            by0Var.show();
            if (tL_messages_botApp.inactive || this.w) {
                TLRPC.User Z1 = pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J));
                ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(by0Var.I).b.bots;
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
                    if (tL_attachMenuBot.bot_id == by0Var.J) {
                        break;
                    }
                }
                if (tL_attachMenuBot != null) {
                    bm.h3(new d40(by0Var, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? wi6.a0(null, null, 2131753125, Z1.first_name) : wi6.a0(null, null, 2131753124, Z1.first_name) : wi6.a0(null, null, 2131753126, Z1.first_name), (byte) 23), 200L);
                }
            }
        }
    }
}
