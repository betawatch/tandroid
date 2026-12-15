// default package

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy9 b;
    public final /* synthetic */ long c;

    public /* synthetic */ wx9(iy9 iy9Var, long j, byte b) {
        this.a = b;
        this.b = iy9Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        gz6 gz6Var;
        iz6 iz6Var;
        File file;
        ws1 ws1Var;
        erc ercVar;
        switch (this.a) {
            case 0:
                iy9 iy9Var = this.b;
                long j = this.c;
                if (iy9Var.b0 == 6) {
                    iy9Var.J = j;
                    iy9Var.P = 0L;
                    iy9Var.L = 0L;
                    iy9Var.M = j;
                    iy9Var.x(2);
                    iy9Var.l.X(iy9Var.V, iy9Var.J * 1000, iy9Var.s);
                    break;
                }
                break;
            default:
                iy9 iy9Var2 = this.b;
                long j2 = this.c;
                if (iy9Var2.b0 == 4) {
                    iy9Var2.P = j2;
                    long min = Math.min(iy9Var2.r, j2);
                    iy9Var2.J = min;
                    iy9Var2.L = 0L;
                    iy9Var2.M = min;
                    iy9Var2.b.setSurfaceTextureListener(null);
                    iy9Var2.b.setTransform(iy9Var2.h);
                    e94 e94Var = new e94(iy9Var2.a);
                    int i = xpc.m0;
                    o7f.p(!e94Var.A);
                    e94Var.C = false;
                    r94 a = e94Var.a();
                    iy9Var2.X = a;
                    a.s1(iy9Var2.b);
                    r94 r94Var = iy9Var2.X;
                    Uri fromFile = Uri.fromFile(iy9Var2.W);
                    bz6 bz6Var = new bz6();
                    ez6 ez6Var = new ez6();
                    List list = Collections.EMPTY_LIST;
                    zu5 zu5Var = bv5.b;
                    li9 li9Var = li9.e;
                    gz6 gz6Var2 = new gz6();
                    jz6 jz6Var = jz6.d;
                    o7f.p(ez6Var.b == null || ez6Var.a != null);
                    if (fromFile != null) {
                        c = 1;
                        gz6Var = gz6Var2;
                        iz6Var = new iz6(fromFile, null, ez6Var.a != null ? new fz6(ez6Var) : null, null, list, null, li9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        gz6Var = gz6Var2;
                        iz6Var = null;
                    }
                    r94Var.q0(new nz6("", new dz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var));
                    iy9Var2.X.n0(0);
                    iy9Var2.X.R(1.0f);
                    iy9Var2.X.y(iy9Var2.a0);
                    iy9Var2.X.a();
                    iy9Var2.X.k1(iy9Var2.L);
                    iy9Var2.m.b("preview player prepared: durationMs=" + iy9Var2.J + ", trim=" + iy9Var2.L + ".." + iy9Var2.M);
                    iy9Var2.x(5);
                    xl4 xl4Var = iy9Var2.d;
                    long j3 = iy9Var2.J;
                    long j4 = iy9Var2.L;
                    long j5 = iy9Var2.M;
                    ((r) xl4Var.b).x.setProgress(((float) j3) / 60000.0f);
                    r rVar = (r) xl4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) xl4Var.b;
                    if (rVar2.W == null) {
                        iy9 iy9Var3 = rVar2.Q;
                        if (iy9Var3 == null) {
                            file = null;
                        } else {
                            iy9.v();
                            file = iy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) xl4Var.b;
                            rVar3.V = rVar3.i(file, j3, null);
                            r rVar4 = (r) xl4Var.b;
                            bpc bpcVar = rVar4.V;
                            bpcVar.a = j4 > 0 ? j4 : -1L;
                            bpcVar.b = j5 < j3 ? j5 : -1L;
                            uv7 f = uv7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) xl4Var.b).n);
                            bpc bpcVar2 = ((r) xl4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = bpcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(uv7.t2, objArr);
                            float max = Math.max(1L, j3);
                            float f2 = j4 / max;
                            float f3 = j5 / max;
                            nx5 nx5Var = ((r) xl4Var.b).b;
                            if (nx5Var != null && (ws1Var = ((om1) nx5Var).b.a0) != null && (ercVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                ercVar.b = max2;
                                ercVar.c = Math.max(max2, Math.min(1.0f, f3));
                                ercVar.invalidate();
                            }
                        }
                    }
                    iy9Var2.r();
                    break;
                }
                break;
        }
    }
}
