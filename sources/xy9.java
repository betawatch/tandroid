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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xy9(long j, long[] jArr) {
        this.a = (byte) 2;
        this.b = j;
        this.c = jArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qz9 c;
        p07 p07Var;
        File file;
        ts1 ts1Var;
        gy1 gy1Var;
        int i = 0;
        switch (this.a) {
            case 0:
                iz9 iz9Var = (iz9) this.c;
                long j = this.b;
                if (iz9Var.l0 == 4) {
                    iz9Var.W = j;
                    long min = Math.min(iz9Var.t, j);
                    iz9Var.N = min;
                    iz9Var.S = 0L;
                    iz9Var.T = min;
                    iz9Var.b.setSurfaceTextureListener(null);
                    iz9Var.b.setTransform(iz9Var.h);
                    p94 p94Var = new p94(iz9Var.a);
                    int i2 = yff.s0;
                    p94Var.b();
                    fa4 a = p94Var.a();
                    iz9Var.e0 = a;
                    a.v1(iz9Var.b);
                    if (iz9Var.n == null) {
                        c = null;
                    } else {
                        int j2 = iz9Var.c0.j();
                        int i3 = iz9Var.c0.i();
                        c = qz9.c(iz9Var.n.b(j2, i3), j2, i3, 90000);
                    }
                    boolean z = c != null;
                    iz9Var.j0 = z;
                    if (z) {
                        iz9Var.e0.r1(Collections.singletonList(new px9(c, 0L, false)));
                    }
                    fa4 fa4Var = iz9Var.e0;
                    Uri fromFile = Uri.fromFile(iz9Var.d0);
                    i07 i07Var = new i07();
                    l07 l07Var = new l07();
                    List list = Collections.EMPTY_LIST;
                    yr4 yr4Var = fv5.b;
                    gj9 gj9Var = gj9.e;
                    n07 n07Var = new n07();
                    q07 q07Var = q07.d;
                    wyh.q(l07Var.b == null || l07Var.a != null);
                    if (fromFile != null) {
                        p07Var = new p07(fromFile, null, l07Var.a != null ? new m07(l07Var) : null, null, list, null, gj9Var, -9223372036854775807L);
                    } else {
                        p07Var = null;
                    }
                    fa4Var.q0(new u07("", new k07(i07Var), p07Var, new o07(n07Var), c17.M, q07Var));
                    iz9Var.e0.n0(0);
                    iz9Var.e0.R(1.0f);
                    iz9Var.e0.y(iz9Var.k0);
                    iz9Var.e0.a();
                    iz9Var.e0.l1(iz9Var.S);
                    iz9Var.o.b("preview player prepared: durationMs=" + iz9Var.N + ", trim=" + iz9Var.S + ".." + iz9Var.T);
                    iz9Var.F(5);
                    nk4 nk4Var = iz9Var.d;
                    long j3 = iz9Var.N;
                    long j4 = iz9Var.S;
                    long j5 = iz9Var.T;
                    s sVar = (s) nk4Var.a;
                    sVar.T0 = false;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.H.setProgress(j3 / 60000.0f);
                    s sVar2 = (s) nk4Var.a;
                    sVar2.n0 = false;
                    sVar2.O.setAlpha(0.0f);
                    s sVar3 = (s) nk4Var.a;
                    if (sVar3.f0 == null) {
                        iz9 iz9Var2 = sVar3.W;
                        if (iz9Var2 == null) {
                            file = null;
                        } else {
                            iz9.E();
                            file = iz9Var2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) nk4Var.a;
                            sVar4.e0 = sVar4.o(file, j3, null);
                            s sVar5 = (s) nk4Var.a;
                            ydf ydfVar = sVar5.e0;
                            ydfVar.a = j4 > 0 ? j4 : -1L;
                            ydfVar.b = j5 < j3 ? j5 : -1L;
                            ex7.f(sVar5.n).k(ex7.t2, Integer.valueOf(((s) nk4Var.a).r), ((s) nk4Var.a).e0, file.getAbsolutePath(), ((s) nk4Var.a).W.n(j3));
                            float max = Math.max(1L, j3);
                            float f = j4 / max;
                            float f2 = j5 / max;
                            cy5 cy5Var = ((s) nk4Var.a).b;
                            if (cy5Var != null && (ts1Var = ((rm1) cy5Var).b.e0) != null && (gy1Var = ts1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                gy1Var.b = max2;
                                gy1Var.c = Math.max(max2, Math.min(1.0f, f2));
                                gy1Var.invalidate();
                            }
                        }
                    }
                    iz9Var.z();
                    return;
                }
                return;
            case 1:
                nm.h3(new xy9(this.b, lwh.d((File) this.c)));
                return;
            case 2:
                long j6 = this.b;
                long[] jArr = (long[]) this.c;
                pz9.b.remove(Long.valueOf(j6));
                if (jArr != null) {
                    pz9.a.put(Long.valueOf(j6), jArr);
                    ArrayList arrayList = (ArrayList) pz9.c.remove(Long.valueOf(j6));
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
                qca qcaVar = (qca) this.c;
                long j7 = this.b;
                HashSet hashSet = qcaVar.Y1;
                hashSet.remove(Long.valueOf(j7));
                qcaVar.S1.b(true, hashSet, new kca(qcaVar, (byte) 4), null);
                qcaVar.e1(true, false);
                return;
            case 4:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 5:
                v41.b0((l9b) this.c).I(R.raw.stars_topup, fj6.M0(2131750099, null), fj6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 6:
                v41.b0((sbb) this.c).I(R.raw.stars_topup, fj6.M0(2131750099, null), fj6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 7:
                e m0 = sbb.m0(mk7.w1(((xfb) this.c).a).O0(Long.valueOf(-this.b)), true);
                e R = LaunchActivity.R();
                if (R != null) {
                    rlb rlbVar = rlb.K2;
                    if (rlbVar == null || !rlbVar.d) {
                        R.presentFragment(m0);
                        return;
                    }
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(m0, ai0Var);
                    return;
                }
                return;
            case 8:
                igb igbVar = (igb) this.c;
                long j8 = this.b;
                cn7 cn7Var = igbVar.b;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j8).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    cn7Var.p(th, true);
                    return;
                }
            case 9:
                sjb sjbVar = (sjb) this.c;
                long j9 = this.b;
                Context context = sjbVar.getContext();
                xjb xjbVar = sjbVar.d0;
                e eVar = xjbVar.i1;
                int i4 = xjb.W1;
                qk.P(context, eVar, xjbVar.K0, new k12((Object) sjbVar, j9, (byte) 14));
                return;
            case 10:
                rlb rlbVar2 = (rlb) this.c;
                long j10 = this.b;
                nlb nlbVar = rlbVar2.J;
                if (nlbVar != null) {
                    nlbVar.f(true);
                    rlbVar2.J = null;
                }
                jlb jlbVar = rlbVar2.y;
                nlb a2 = jlbVar != null ? jlbVar.a(j10) : null;
                rlbVar2.J = a2;
                if (a2 != null) {
                    rlbVar2.N = a2.a;
                    rlbVar2.r.c();
                    flb flbVar = rlbVar2.l0;
                    boolean z2 = rlbVar2.N;
                    if (!z2 && z2) {
                        i = -14737633;
                    }
                    flbVar.setBackgroundColor(i);
                    rlbVar2.L.set(rlbVar2.J.c);
                    nlb nlbVar2 = rlbVar2.J;
                    rlbVar2.K = nlbVar2.b;
                    nlbVar2.e();
                    if (apa.o() > 1) {
                        tuh.e(360928);
                    }
                }
                rlbVar2.y = null;
                Activity activity = rlbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new bkb(rlbVar2, (byte) 6));
                    return;
                } else {
                    rlbVar2.p(true);
                    return;
                }
            case 11:
                rqe rqeVar = (rqe) this.c;
                long j11 = this.b;
                kqe kqeVar = rqeVar.a;
                if (kqeVar != null) {
                    kqeVar.r(j11, false);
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

    public /* synthetic */ xy9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
