// default package

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy9 b;

    public /* synthetic */ yw9(jy9 jy9Var, byte b) {
        this.a = b;
        this.b = jy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        iy9 iy9Var;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 1;
        jy9 jy9Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new yw9(jy9Var, b3));
                break;
            case 1:
                cx9.a0.remove(jy9Var);
                break;
            case 2:
                w01 w01Var = jy9Var.e;
                ArrayDeque arrayDeque = jy9Var.j;
                if (!jy9Var.h && jy9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    iy9 iy9Var2 = jy9Var.g;
                    boolean z = iy9Var2 != null && iy9Var2.b();
                    long j2 = -1;
                    if (z) {
                        jy9Var.p = -1L;
                    } else {
                        j2 = jy9Var.p;
                        if (j2 < 0) {
                            jy9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    boolean z2 = z || elapsedRealtime - j2 < 1500;
                    if (z2 != jy9Var.o) {
                        jy9Var.o = z2;
                        jy9Var.q = elapsedRealtime;
                        jy9Var.a("video ".concat(z2 ? "on" : "off"));
                        jy9Var.f.r1((!z2 || (iy9Var = jy9Var.g) == null) ? null : iy9Var.getSurface());
                        w01Var.getClass();
                        w01Var.E = z2 ? (byte) 2 : (byte) 1;
                    }
                    int l0 = jy9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        jy9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = jy9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, jy9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    boolean z3 = jy9Var.f.h() == 3 && jy9Var.f.s();
                    long j3 = jy9Var.q;
                    boolean z4 = j3 >= 0 && elapsedRealtime - j3 < 500;
                    if (j >= 0 && (z3 || !z4)) {
                        w01Var.p = j;
                        boolean z5 = w01Var.q;
                        w01Var.q = z3;
                        if (z3 && !w01Var.t) {
                            w01Var.t = true;
                            w01Var.B();
                        }
                        if (w01Var.c == 4 || w01Var.g >= 0 || w01Var.f < 0) {
                            w01Var.E();
                        } else {
                            if (z3) {
                                w01Var.u = false;
                            } else if (w01Var.t && !w01Var.h && !w01Var.u) {
                                w01Var.h = true;
                                w01Var.i++;
                                l01 l01Var = w01Var.a;
                                StringBuilder o = xq8.o(j, "stall at ", ", buffered to ");
                                o.append(w01Var.f);
                                l01Var.a(o.toString());
                                w01Var.E();
                                w01Var.j();
                                w01Var.w();
                            }
                            if (z3 && !z5 && w01Var.h) {
                                w01Var.h = false;
                            }
                            w01Var.E();
                            w01Var.j();
                            w01Var.w();
                        }
                    }
                    jy9Var.b.postDelayed(jy9Var.n, 100L);
                    break;
                }
                break;
            default:
                if (!jy9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(vm8.c.a, 144179200);
                    de3.a(rt7.d3, 0, "bufferForPlaybackMs", "0");
                    de3.a(rt7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    de3.a(1000, rt7.d3, "minBufferMs", "bufferForPlaybackMs");
                    de3.a(1000, rt7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    de3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    de3.a(rt7.d3, 0, "bufferForPlaybackMs", "0");
                    de3.a(rt7.d3, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    de3.a(1000, rt7.d3, "minBufferMs", "bufferForPlaybackMs");
                    de3.a(1000, rt7.d3, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    de3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    de3 de3Var = new de3(new ag0(), 1000, 1000, 30000, 30000, rt7.d3, rt7.d3, rt7.d3, rt7.d3, true, hashMap);
                    Context context = a.b;
                    g84 g84Var = new g84(context, new ge3(new gy9(a.b), b2), new z00(context, b3));
                    Looper looper = jy9Var.a.getLooper();
                    q4f.p(!g84Var.A);
                    looper.getClass();
                    g84Var.i = looper;
                    g84Var.b(de3Var);
                    t84 a = g84Var.a();
                    jy9Var.f = a;
                    a.i0(new o00(3, 0, 1, 1, false, 0, true), false);
                    jy9Var.f.R(jy9Var.i);
                    jy9Var.f.m.a(new z30(jy9Var, r4));
                    iy9 iy9Var3 = jy9Var.g;
                    if (iy9Var3 != null && jy9Var.o) {
                        jy9Var.f.r1(iy9Var3.getSurface());
                    }
                    jy9Var.f.V(true);
                    w01 w01Var2 = jy9Var.e;
                    if (w01Var2.c == 0) {
                        w01Var2.a.a("start");
                        w01Var2.y();
                    }
                    jy9Var.b.postDelayed(jy9Var.n, 100L);
                    break;
                }
                break;
        }
    }
}
