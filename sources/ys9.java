// default package

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ys9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ys9(long j, long[] jArr) {
        this.a = (byte) 2;
        this.b = j;
        this.c = jArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        st9 c;
        sw6 sw6Var;
        File file;
        xr1 xr1Var;
        fx1 fx1Var;
        int i = 0;
        switch (this.a) {
            case 0:
                kt9 kt9Var = (kt9) this.c;
                long j = this.b;
                if (kt9Var.l0 == 4) {
                    kt9Var.W = j;
                    long min = Math.min(kt9Var.t, j);
                    kt9Var.N = min;
                    kt9Var.S = 0L;
                    kt9Var.T = min;
                    kt9Var.b.setSurfaceTextureListener(null);
                    kt9Var.b.setTransform(kt9Var.h);
                    o74 o74Var = new o74(kt9Var.a);
                    int i2 = bof.s0;
                    o74Var.b();
                    e84 a = o74Var.a();
                    kt9Var.e0 = a;
                    a.v1(kt9Var.b);
                    if (kt9Var.n == null) {
                        c = null;
                    } else {
                        int j2 = kt9Var.c0.j();
                        int i3 = kt9Var.c0.i();
                        c = st9.c(kt9Var.n.b(j2, i3), j2, i3, 90000);
                    }
                    boolean z = c != null;
                    kt9Var.j0 = z;
                    if (z) {
                        kt9Var.e0.r1(Collections.singletonList(new qr9(c, 0L, false)));
                    }
                    e84 e84Var = kt9Var.e0;
                    Uri fromFile = Uri.fromFile(kt9Var.d0);
                    lw6 lw6Var = new lw6();
                    ow6 ow6Var = new ow6();
                    List list = Collections.EMPTY_LIST;
                    mp4 mp4Var = vr5.b;
                    wd9 wd9Var = wd9.e;
                    qw6 qw6Var = new qw6();
                    tw6 tw6Var = tw6.d;
                    a7i.q(ow6Var.b == null || ow6Var.a != null);
                    if (fromFile != null) {
                        sw6Var = new sw6(fromFile, null, ow6Var.a != null ? new pw6(ow6Var) : null, null, list, null, wd9Var, -9223372036854775807L);
                    } else {
                        sw6Var = null;
                    }
                    e84Var.q0(new ww6("", new nw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var));
                    kt9Var.e0.n0(0);
                    kt9Var.e0.R(1.0f);
                    kt9Var.e0.y(kt9Var.k0);
                    kt9Var.e0.a();
                    kt9Var.e0.l1(kt9Var.S);
                    kt9Var.o.b("preview player prepared: durationMs=" + kt9Var.N + ", trim=" + kt9Var.S + ".." + kt9Var.T);
                    kt9Var.F(5);
                    lh3 lh3Var = kt9Var.d;
                    long j3 = kt9Var.N;
                    long j4 = kt9Var.S;
                    long j5 = kt9Var.T;
                    s sVar = (s) lh3Var.b;
                    sVar.T0 = false;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.H.setProgress(j3 / 60000.0f);
                    s sVar2 = (s) lh3Var.b;
                    sVar2.n0 = false;
                    sVar2.O.setAlpha(0.0f);
                    s sVar3 = (s) lh3Var.b;
                    if (sVar3.f0 == null) {
                        kt9 kt9Var2 = sVar3.W;
                        if (kt9Var2 == null) {
                            file = null;
                        } else {
                            kt9.E();
                            file = kt9Var2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) lh3Var.b;
                            sVar4.e0 = sVar4.o(file, j3, null);
                            s sVar5 = (s) lh3Var.b;
                            bmf bmfVar = sVar5.e0;
                            bmfVar.a = j4 > 0 ? j4 : -1L;
                            bmfVar.b = j5 < j3 ? j5 : -1L;
                            ws7.f(sVar5.n).k(ws7.t2, Integer.valueOf(((s) lh3Var.b).r), ((s) lh3Var.b).e0, file.getAbsolutePath(), ((s) lh3Var.b).W.n(j3));
                            float max = Math.max(1L, j3);
                            float f = j4 / max;
                            float f2 = j5 / max;
                            su5 su5Var = ((s) lh3Var.b).b;
                            if (su5Var != null && (xr1Var = ((xl1) su5Var).b.e0) != null && (fx1Var = xr1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                fx1Var.b = max2;
                                fx1Var.c = Math.max(max2, Math.min(1.0f, f2));
                                fx1Var.invalidate();
                            }
                        }
                    }
                    kt9Var.z();
                    return;
                }
                return;
            case 1:
                pm.h3(new ys9(this.b, p4i.d((File) this.c)));
                return;
            case 2:
                long j6 = this.b;
                long[] jArr = (long[]) this.c;
                rt9.b.remove(Long.valueOf(j6));
                if (jArr != null) {
                    rt9.a.put(Long.valueOf(j6), jArr);
                    ArrayList arrayList = (ArrayList) rt9.c.remove(Long.valueOf(j6));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((Runnable) obj).run();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                q6a q6aVar = (q6a) this.c;
                long j7 = this.b;
                HashSet hashSet = q6aVar.Y1;
                hashSet.remove(Long.valueOf(j7));
                q6aVar.S1.b(true, hashSet, new k6a(q6aVar, (byte) 4), null);
                q6aVar.e1(true, false);
                return;
            case 4:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 5:
                j41.b0((n2b) this.c).I(R.raw.stars_topup, rf6.M0(2131750099, null), rf6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 6:
                j41.b0((t4b) this.c).I(R.raw.stars_topup, rf6.M0(2131750099, null), rf6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 7:
                e l0 = t4b.l0(true, gg7.w1(((t8b) this.c).a).O0(Long.valueOf(-this.b)));
                e R = LaunchActivity.R();
                if (R != null) {
                    neb nebVar = neb.K2;
                    if (nebVar == null || !nebVar.d) {
                        R.presentFragment(l0);
                        return;
                    }
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    R.showAsSheet(l0, uh0Var);
                    return;
                }
                return;
            case 8:
                e9b e9bVar = (e9b) this.c;
                long j8 = this.b;
                wi7 wi7Var = e9bVar.b;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j8).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    wi7Var.p(th, true);
                    return;
                }
            case 9:
                ncb ncbVar = (ncb) this.c;
                long j9 = this.b;
                Context context = ncbVar.getContext();
                tcb tcbVar = ncbVar.d0;
                e eVar = tcbVar.i1;
                int i4 = tcb.W1;
                sk.P(context, eVar, tcbVar.K0, new g02((Object) ncbVar, j9, (byte) 14));
                return;
            case 10:
                neb nebVar2 = (neb) this.c;
                long j10 = this.b;
                jeb jebVar = nebVar2.J;
                if (jebVar != null) {
                    jebVar.f(true);
                    nebVar2.J = null;
                }
                feb febVar = nebVar2.y;
                jeb a2 = febVar != null ? febVar.a(j10) : null;
                nebVar2.J = a2;
                if (a2 != null) {
                    nebVar2.N = a2.a;
                    nebVar2.r.c();
                    beb bebVar = nebVar2.l0;
                    boolean z2 = nebVar2.N;
                    if (!z2 && z2) {
                        i = -14737633;
                    }
                    bebVar.setBackgroundColor(i);
                    nebVar2.L.set(nebVar2.J.c);
                    jeb jebVar2 = nebVar2.J;
                    nebVar2.K = jebVar2.b;
                    jebVar2.e();
                    if (oia.o() > 1) {
                        a3i.e(360928);
                    }
                }
                nebVar2.y = null;
                Activity activity = nebVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new xcb(nebVar2, (byte) 6));
                    return;
                } else {
                    nebVar2.p(true);
                    return;
                }
            case 11:
                oze ozeVar = (oze) this.c;
                long j11 = this.b;
                hze hzeVar = ozeVar.a;
                if (hzeVar != null) {
                    hzeVar.u(j11, false);
                    return;
                }
                return;
            case 12:
                ((VideoPlayerHolderBase) this.c).lambda$seekTo$11(this.b);
                return;
            default:
                z zVar = (z) this.c;
                long j12 = this.b;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j12);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public /* synthetic */ ys9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
