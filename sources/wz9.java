// default package

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wz9 implements d11 {
    public final HandlerThread a;
    public final Handler b;
    public final a21 c;
    public final qz9 d;
    public final o11 e;
    public ea4 f;
    public vz9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final ry9 n = new ry9(this, 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public wz9(int i, h4c h4cVar, int i2, qz9 qz9Var) {
        this.d = qz9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new a21(i, h4cVar, i2, true, new ig2(this, (byte) 5), new tb9((Object) this, (byte) 18));
        this.e = new o11(this, false);
    }

    @Override // d11
    public final void a(String str) {
        if (y21.a) {
            tg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override // d11
    public final void b(float f) {
        ea4 ea4Var = this.f;
        if (ea4Var != null) {
            ea4Var.c(new zn8(f));
        }
    }

    @Override // d11
    public final void c(k11 k11Var) {
        int i;
        boolean z;
        iz6 iz6Var;
        ev3 j;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = k11Var.c;
            int i2 = k11Var.b;
            long j2 = k11Var.a;
            qe0 a = qe0.a(k11Var.d, bArr);
            if (a == null || (i = a.c) <= 0) {
                a("bad part " + j2);
                return;
            }
            byte[] bArr2 = k11Var.c;
            int i3 = a.b;
            x61 x61Var = new x61(Arrays.copyOfRange(bArr2, i3, i + i3));
            e58 e58Var = new e58(new dm9((byte) 9), (byte) 25);
            Object obj = new Object();
            k4i k4iVar = new k4i((byte) 18);
            Uri parse = Uri.parse("tgstream://part/" + j2);
            nz6 nz6Var = nz6.g;
            bz6 bz6Var = new bz6();
            ez6 ez6Var = new ez6();
            List list = Collections.EMPTY_LIST;
            xr4 xr4Var = dv5.b;
            oh9 oh9Var = oh9.e;
            gz6 gz6Var = new gz6();
            jz6 jz6Var = jz6.d;
            evh.q(ez6Var.b == null || ez6Var.a != null);
            if (parse != null) {
                fz6 fz6Var = ez6Var.a != null ? new fz6(ez6Var) : null;
                z = false;
                iz6Var = new iz6(parse, null, fz6Var, null, list, null, oh9Var, -9223372036854775807L);
            } else {
                z = false;
                iz6Var = null;
            }
            nz6 nz6Var2 = new nz6("", new dz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var);
            nz6Var2.b.getClass();
            boolean z2 = z;
            nz6Var2.b.getClass();
            fz6 fz6Var2 = nz6Var2.b.c;
            if (fz6Var2 == null) {
                j = ev3.u;
            } else {
                synchronized (obj) {
                    j = fz6Var2.equals(null) ? null : bl2.j(fz6Var2);
                    j.getClass();
                }
            }
            v49 v49Var = new v49(nz6Var2, x61Var, e58Var, j, k4iVar, TLObject.FLAG_20, null);
            if (i2 != this.m) {
                StringBuilder sb = new StringBuilder("quality ");
                du2.w(sb, this.m, " -> ", i2, " at ");
                sb.append(j2);
                a(sb.toString());
                this.m = i2;
            }
            boolean isEmpty = arrayDeque.isEmpty();
            ea4 ea4Var = this.f;
            ea4Var.B1();
            List singletonList = Collections.singletonList(v49Var);
            ea4Var.B1();
            ea4Var.Q0(ea4Var.p.size(), singletonList);
            arrayDeque.addLast(Long.valueOf(j2));
            if (!isEmpty) {
                if (this.l) {
                    this.l = z2;
                    this.f.k1(arrayDeque.size() - 1, 0L, z2);
                    return;
                }
                return;
            }
            long j3 = this.k;
            long max = j3 >= 0 ? Math.max(0L, j3 - j2) : 0L;
            this.k = -1L;
            this.f.k1(z2 ? 1 : 0, max, z2);
            this.f.a();
        }
    }

    @Override // d11
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override // d11
    public final void e(u01 u01Var) {
        this.c.b(u01Var);
    }

    @Override // d11
    public final void f() {
        qz9 qz9Var = this.d;
        if (qz9Var != null) {
            qz9Var.onRejoinRequested();
        }
    }

    @Override // d11
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override // d11
    public final oi i(h11 h11Var, g11 g11Var) {
        return this.c.a(h11Var, g11Var);
    }

    @Override // d11
    public final c11 j(Runnable runnable, long j) {
        pz9 pz9Var = new pz9(this, runnable, (byte) 0);
        this.b.postDelayed(pz9Var, Math.max(0L, j));
        return new dx9((Object) this, (Object) pz9Var, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new dc8((Object) this, z, (byte) 8));
    }

    public final void l(vz9 vz9Var, Runnable runnable) {
        if (this.b.post(new d89((Object) this, (Object) vz9Var, (Object) runnable, (byte) 17)) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // d11
    public final void g(long j, int i, long j2) {
    }
}
