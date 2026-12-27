// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class y2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ y2b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                if (d3bVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(d3bVar.currentAccount, false);
                }
                d3bVar.a = false;
                d3bVar.c = null;
                d3bVar.Q = -1;
                d3bVar.d = -1;
                synchronized (d3bVar) {
                    d3bVar.e = 0L;
                }
                d3bVar.f.clear();
                d3bVar.w = 0;
                d3bVar.s = 0;
                d3bVar.r = 0;
                d3bVar.h = 0;
                d3bVar.n = null;
                d3bVar.b = false;
                d3bVar.M = false;
                d3bVar.V = false;
                d3bVar.H = false;
                d3bVar.y = false;
                d3bVar.x = false;
                d3bVar.K = 0L;
                d3bVar.L = null;
                d3bVar.U = null;
                d3bVar.S = null;
                d3bVar.T = 0;
                if (d3bVar.W != null) {
                    Utilities.d.a(d3bVar.W);
                    d3bVar.W = null;
                }
                if (d3bVar.J != null) {
                    Utilities.d.a(d3bVar.J);
                    d3bVar.J = null;
                }
                f3b f3bVar = d3bVar.R;
                f3bVar.i = null;
                f3bVar.f = 0;
                f3bVar.e = 0;
                if (!f3bVar.g) {
                    f3bVar.b();
                }
                cz6.i(d3bVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                an.h3(new y2b(d3bVar, (byte) 4));
                return;
            case 1:
                d3bVar.v("frozen by server");
                d3bVar.F(true);
                return;
            case 2:
                f3b f3bVar2 = d3bVar.R;
                if (!f3bVar2.g) {
                    if (f3bVar2.f()) {
                        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = f3bVar2.i;
                        if (inputsimbinddiagnosticevent != null) {
                            f3bVar2.d(inputsimbinddiagnosticevent);
                            f3bVar2.i = null;
                        }
                        f3bVar2.l();
                    } else {
                        f3bVar2.i = null;
                        f3bVar2.e();
                        if (!f3bVar2.b.isEmpty()) {
                            f3bVar2.b();
                        }
                    }
                }
                if (d3bVar.getMessagesController().r4.B.f) {
                    an.h3(new i07((byte) 26));
                    if (d3bVar.x && d3bVar.c == null && !d3bVar.H) {
                        d3bVar.u(null);
                        return;
                    } else {
                        d3bVar.y();
                        return;
                    }
                }
                return;
            case 3:
                d3bVar.getMessagesController().Z0();
                q28.f(d3bVar.currentAccount).k(q28.i3, new Object[0]);
                return;
            case 4:
                q28.f(d3bVar.currentAccount).k(q28.h3, new Object[0]);
                return;
            case 5:
                q28.f(d3bVar.currentAccount).k(q28.j3, new Object[0]);
                return;
            case 6:
                d3bVar.W = null;
                d3bVar.h("subscription_changed", null, null);
                return;
            case 7:
                d3bVar.y();
                return;
            case 8:
                if (d3bVar.a || d3bVar.b) {
                    return;
                }
                d3bVar.b = true;
                d3bVar.v("401 while unfrozen, reading the state");
                d3bVar.u(new y2b(d3bVar, b2));
                return;
            case 9:
                d3bVar.h("background", null, null);
                return;
            case 10:
                d3bVar.u(null);
                return;
            case 11:
                if (d3bVar.getUserConfig().o()) {
                    if (d3bVar.r()) {
                        d3bVar.d("push", true);
                        return;
                    } else {
                        d3bVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (d3bVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    d3bVar.U = format;
                    d3bVar.h("recovery", "verify_shown", format);
                    d3bVar.D();
                    return;
                }
                return;
        }
    }
}
