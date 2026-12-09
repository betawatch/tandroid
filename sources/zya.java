// default package

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zya(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((y0) obj).a(Long.valueOf(j));
                return;
            case 1:
                m41.b0((y7b) obj).I(R.raw.stars_topup, kh6.M0(2131750173, null), kh6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 2:
                m41.b0((hab) obj).I(R.raw.stars_topup, kh6.M0(2131750173, null), kh6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 3:
                e e0 = hab.e0(xi7.s1(((reb) obj).a).M0(Long.valueOf(-j)), true);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    gkb gkbVar = gkb.H2;
                    if (gkbVar == null || !gkbVar.d) {
                        Q.presentFragment(e0);
                        return;
                    }
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    Q.showAsSheet(e0, jh0Var);
                    return;
                }
                return;
            case 4:
                ml7 ml7Var = ((cfb) obj).b;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ml7Var.p(th, true);
                    return;
                }
            case 5:
                fib fibVar = (fib) obj;
                Context context = fibVar.getContext();
                kib kibVar = fibVar.a0;
                e eVar = kibVar.f1;
                int i2 = kib.T1;
                dk.P(context, eVar, kibVar.H0, new q12((Object) fibVar, j, (byte) 12));
                return;
            case 6:
                gkb gkbVar2 = (gkb) obj;
                bkb bkbVar = gkbVar2.G;
                if (bkbVar != null) {
                    bkbVar.f(true);
                    gkbVar2.G = null;
                }
                xjb xjbVar = gkbVar2.y;
                bkb a = xjbVar != null ? xjbVar.a(j) : null;
                gkbVar2.G = a;
                if (a != null) {
                    gkbVar2.K = a.a;
                    gkbVar2.r.c();
                    tjb tjbVar = gkbVar2.i0;
                    boolean z = gkbVar2.K;
                    if (!z && z) {
                        i = -14737633;
                    }
                    tjbVar.setBackgroundColor(i);
                    gkbVar2.I.set(gkbVar2.G.c);
                    bkb bkbVar2 = gkbVar2.G;
                    gkbVar2.H = bkbVar2.b;
                    bkbVar2.e();
                    if (bna.o() > 1) {
                        be6.e(360928);
                    }
                }
                gkbVar2.y = null;
                Activity activity = gkbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).y0.post(new pib(gkbVar2, (byte) 6));
                    return;
                } else {
                    gkbVar2.p(true);
                    return;
                }
            case 7:
                s0c s0cVar = ((y0c) obj).a;
                if (s0cVar != null) {
                    s0cVar.B(j, false);
                    return;
                }
                return;
            case 8:
                ((VideoPlayerHolderBase) obj).lambda$seekTo$11(j);
                return;
            default:
                z zVar = (z) obj;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }
}
