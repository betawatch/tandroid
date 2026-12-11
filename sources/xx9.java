// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz9 b;

    public /* synthetic */ xx9(gz9 gz9Var, byte b) {
        this.a = b;
        this.b = gz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        fz9 fz9Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        gz9 gz9Var = this.b;
        switch (b) {
            case 0:
                am.f3(new xx9(gz9Var, b3));
                break;
            case 1:
                ay9.a0.remove(gz9Var);
                break;
            case 2:
                g11 g11Var = gz9Var.e;
                ArrayDeque arrayDeque = gz9Var.j;
                if (!gz9Var.h && gz9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    fz9 fz9Var2 = gz9Var.g;
                    boolean z = fz9Var2 != null && fz9Var2.b();
                    long j2 = -1;
                    if (z) {
                        gz9Var.p = -1L;
                    } else {
                        j2 = gz9Var.p;
                        if (j2 < 0) {
                            gz9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != gz9Var.o) {
                        gz9Var.o = z2;
                        gz9Var.q = elapsedRealtime;
                        gz9Var.a("video ".concat(z2 ? "on" : "off"));
                        gz9Var.f.r1((!z2 || (fz9Var = gz9Var.g) == null) ? null : fz9Var.getSurface());
                        g11Var.getClass();
                        g11Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = gz9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        gz9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = gz9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, gz9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = gz9Var.f.h() == 3 && gz9Var.f.s();
                    long j3 = gz9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        g11Var.p = j;
                        boolean z5 = g11Var.q;
                        g11Var.q = z3;
                        if (z3 && !g11Var.t) {
                            g11Var.t = true;
                            g11Var.B();
                        }
                        if (g11Var.c == 4 || g11Var.g >= 0 || g11Var.f < 0) {
                            g11Var.E();
                        } else {
                            if (z3) {
                                g11Var.u = false;
                            } else if (g11Var.t && !g11Var.h && !g11Var.u) {
                                g11Var.h = true;
                                g11Var.i++;
                                v01 v01Var = g11Var.a;
                                StringBuilder o = zr8.o(j, "stall at ", ", buffered to ");
                                o.append(g11Var.f);
                                v01Var.a(o.toString());
                                g11Var.E();
                                g11Var.j();
                                g11Var.w();
                            }
                            if (z3 && !z5 && g11Var.h) {
                                g11Var.h = false;
                            }
                            g11Var.E();
                            g11Var.j();
                            g11Var.w();
                        }
                    }
                    gz9Var.b.postDelayed(gz9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!gz9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(zn8.c.a, 144179200);
                    me3.a(ru7.d3, 0, "bufferForPlaybackMs", "0");
                    me3.a(ru7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    me3.a(1000, ru7.d3, "minBufferMs", "bufferForPlaybackMs");
                    me3.a(1000, ru7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    me3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    me3.a(ru7.d3, 0, "bufferForPlaybackMs", "0");
                    me3.a(ru7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    me3.a(1000, ru7.d3, "minBufferMs", "bufferForPlaybackMs");
                    me3.a(1000, ru7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    me3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    me3 me3Var = new me3(new kg0(), 1000, 1000, 30000, 30000, ru7.d3, ru7.d3, ru7.d3, ru7.d3, true, hashMap);
                    Context context = a.b;
                    n84 n84Var = new n84(context, new pe3(new dz9(a.b), b2), new i10(context, b3));
                    Looper looper = gz9Var.a.getLooper();
                    g5f.p(!n84Var.A);
                    looper.getClass();
                    n84Var.i = looper;
                    n84Var.b(me3Var);
                    a94 a = n84Var.a();
                    gz9Var.f = a;
                    a.i0(new x00(3, 0, 1, 1, false, 0, true), false);
                    gz9Var.f.R(gz9Var.i);
                    gz9Var.f.m.a(new j40(gz9Var, r4));
                    fz9 fz9Var3 = gz9Var.g;
                    if (fz9Var3 != null && gz9Var.o) {
                        gz9Var.f.r1(fz9Var3.getSurface());
                    }
                    gz9Var.f.V(true);
                    g11 g11Var2 = gz9Var.e;
                    if (g11Var2.c == 0) {
                        g11Var2.a.a("start");
                        g11Var2.y();
                    }
                    gz9Var.b.postDelayed(gz9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
