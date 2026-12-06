// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class xv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ xv9(jw9 jw9Var, long j, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        mx6 mx6Var;
        ox6 ox6Var;
        File file;
        ts1 ts1Var;
        poc pocVar;
        switch (this.a) {
            case 0:
                jw9 jw9Var = this.b;
                long j = this.c;
                if (jw9Var.b0 == 6) {
                    jw9Var.J = j;
                    jw9Var.P = 0L;
                    jw9Var.L = 0L;
                    jw9Var.M = j;
                    jw9Var.x(2);
                    jw9Var.l.X(jw9Var.V, jw9Var.J * 1000, jw9Var.s);
                    break;
                }
                break;
            default:
                jw9 jw9Var2 = this.b;
                long j2 = this.c;
                if (jw9Var2.b0 == 4) {
                    jw9Var2.P = j2;
                    long min = Math.min(jw9Var2.r, j2);
                    jw9Var2.J = min;
                    jw9Var2.L = 0L;
                    jw9Var2.M = min;
                    jw9Var2.b.setSurfaceTextureListener(null);
                    jw9Var2.b.setTransform(jw9Var2.h);
                    k84 k84Var = new k84(jw9Var2.a);
                    int i = inc.l0;
                    u4f.p(!k84Var.A);
                    k84Var.C = false;
                    x84 a = k84Var.a();
                    jw9Var2.X = a;
                    a.s1(jw9Var2.b);
                    x84 x84Var = jw9Var2.X;
                    Uri fromFile = Uri.fromFile(jw9Var2.W);
                    hx6 hx6Var = new hx6();
                    kx6 kx6Var = new kx6();
                    List list = Collections.EMPTY_LIST;
                    ws5 ws5Var = ys5.b;
                    ig9 ig9Var = ig9.e;
                    mx6 mx6Var2 = new mx6();
                    px6 px6Var = px6.d;
                    u4f.p(kx6Var.b == null || kx6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        mx6Var = mx6Var2;
                        ox6Var = new ox6(fromFile, null, kx6Var.a != null ? new lx6(kx6Var) : null, null, list, null, ig9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        mx6Var = mx6Var2;
                        ox6Var = null;
                    }
                    x84Var.q0(new tx6("", new jx6(hx6Var), ox6Var, new nx6(mx6Var), by6.M, px6Var));
                    jw9Var2.X.n0(0);
                    jw9Var2.X.R(1.0f);
                    jw9Var2.X.y(jw9Var2.a0);
                    jw9Var2.X.a();
                    jw9Var2.X.k1(jw9Var2.L);
                    jw9Var2.m.b("preview player prepared: durationMs=" + jw9Var2.J + ", trim=" + jw9Var2.L + ".." + jw9Var2.M);
                    jw9Var2.x(5);
                    kt4 kt4Var = jw9Var2.d;
                    long j3 = jw9Var2.J;
                    long j4 = jw9Var2.L;
                    long j5 = jw9Var2.M;
                    ((r) kt4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) kt4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) kt4Var.b;
                    if (rVar2.W == null) {
                        jw9 jw9Var3 = rVar2.Q;
                        if (jw9Var3 == null) {
                            file = null;
                        } else {
                            jw9.v();
                            file = jw9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) kt4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) kt4Var.b;
                            lmc lmcVar = rVar4.V;
                            lmcVar.a = j4 > 0 ? j4 : -1L;
                            lmcVar.b = j5 < j3 ? j5 : -1L;
                            yt7 f = yt7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) kt4Var.b).n);
                            lmc lmcVar2 = ((r) kt4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = lmcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(yt7.t2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            kv5 kv5Var = ((r) kt4Var.b).b;
                            if (kv5Var != null && (ts1Var = ((nm1) kv5Var).b.a0) != null && (pocVar = ts1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                pocVar.b = max2;
                                pocVar.c = Math.max(max2, Math.min(1.0f, f3));
                                pocVar.invalidate();
                            }
                        }
                    }
                    jw9Var2.r();
                    break;
                }
                break;
        }
    }
}
