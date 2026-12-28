// default package

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vx9(long j, long[] jArr) {
        this.a = (byte) 1;
        this.b = j;
        this.c = jArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                nm.h3(new vx9(j, ssh.d((File) obj)));
                return;
            case 1:
                long[] jArr = (long[]) obj;
                wx9.b.remove(Long.valueOf(j));
                if (jArr != null) {
                    wx9.a.put(Long.valueOf(j), jArr);
                    ArrayList arrayList = (ArrayList) wx9.c.remove(Long.valueOf(j));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ((Runnable) obj2).run();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                waa waaVar = (waa) obj;
                HashSet hashSet = waaVar.Y1;
                hashSet.remove(Long.valueOf(j));
                waaVar.S1.b(true, hashSet, new paa(waaVar, (byte) 4), null);
                waaVar.e1(true, false);
                return;
            case 3:
                ((x0) obj).a(Long.valueOf(j));
                return;
            case 4:
                u41.b0((s7b) obj).I(R.raw.stars_topup, ki6.M0(2131750099, null), ki6.H(',', "Gift2Converted", (int) j)).k(true);
                return;
            case 5:
                u41.b0((z9b) obj).I(R.raw.stars_topup, ki6.M0(2131750099, null), ki6.H(',', "Gift2ConvertedChannel", (int) j)).k(true);
                return;
            case 6:
                e m0 = z9b.m0(gj7.w1(((deb) obj).a).O0(Long.valueOf(-j)), true);
                e R = LaunchActivity.R();
                if (R != null) {
                    xjb xjbVar = xjb.K2;
                    if (xjbVar == null || !xjbVar.d) {
                        R.presentFragment(m0);
                        return;
                    }
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(m0, ai0Var);
                    return;
                }
                return;
            case 7:
                xl7 xl7Var = ((peb) obj).b;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    xl7Var.p(th, true);
                    return;
                }
            case 8:
                xhb xhbVar = (xhb) obj;
                Context context = xhbVar.getContext();
                cib cibVar = xhbVar.d0;
                e eVar = cibVar.i1;
                int i2 = cib.W1;
                qk.P(context, eVar, cibVar.K0, new j12((Object) xhbVar, j, (byte) 13));
                return;
            case 9:
                xjb xjbVar2 = (xjb) obj;
                sjb sjbVar = xjbVar2.J;
                if (sjbVar != null) {
                    sjbVar.f(true);
                    xjbVar2.J = null;
                }
                ojb ojbVar = xjbVar2.y;
                sjb a = ojbVar != null ? ojbVar.a(j) : null;
                xjbVar2.J = a;
                if (a != null) {
                    xjbVar2.N = a.a;
                    xjbVar2.r.c();
                    kjb kjbVar = xjbVar2.l0;
                    boolean z = xjbVar2.N;
                    if (!z && z) {
                        i = -14737633;
                    }
                    kjbVar.setBackgroundColor(i);
                    xjbVar2.L.set(xjbVar2.J.c);
                    sjb sjbVar2 = xjbVar2.J;
                    xjbVar2.K = sjbVar2.b;
                    sjbVar2.e();
                    if (fna.o() > 1) {
                        crh.e(360928);
                    }
                }
                xjbVar2.y = null;
                Activity activity = xjbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new gib(xjbVar2, (byte) 6));
                    return;
                } else {
                    xjbVar2.p(true);
                    return;
                }
            case 10:
                jne jneVar = ((qne) obj).a;
                if (jneVar != null) {
                    jneVar.r(j, false);
                    return;
                }
                return;
            case 11:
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

    public /* synthetic */ vx9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
