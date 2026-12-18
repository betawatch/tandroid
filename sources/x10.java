// default package

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x10 implements ng5 {
    public final c40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final m2b f;
    public b40 g;
    public b40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public x10(c40 c40Var, j04 j04Var, ew4 ew4Var) {
        c40 c40Var2 = new c40(ew4Var);
        nif.e(c40Var2, (c40Var2.c == -1 || c40Var2.a == -1 || c40Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            xd3 xd3Var = new xd3(2, 0);
            xd3Var.c = order;
            this.b.add(xd3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        m2b m2bVar = new m2b();
        c40 c40Var3 = c40.e;
        m2bVar.d = c40Var3;
        m2bVar.e = c40Var3;
        m2bVar.b = -9223372036854775807L;
        m2bVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = g40.a;
        m2bVar.f = byteBuffer;
        m2bVar.g = byteBuffer;
        m2bVar.h = byteBuffer;
        this.f = m2bVar;
        b40 b40Var = new b40(j04Var.h);
        this.g = b40Var;
        c40 a = b40Var.a(c40Var2);
        b40 b40Var2 = this.g;
        e40 e40Var = e40.d;
        b40Var2.b(e40Var);
        b40 i2 = i(j04Var, ew4Var.m, a, c40Var, m2bVar);
        this.h = i2;
        i2.b(e40Var);
        c40 c40Var4 = this.h.d;
        this.a = c40Var4;
        nif.e(c40Var4, c40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static b40 i(j04 j04Var, es7 es7Var, c40 c40Var, c40 c40Var2, m2b m2bVar) {
        int i;
        sz5 sz5Var = new sz5(4);
        sz5Var.c(m2bVar);
        j04Var.getClass();
        sz5Var.d(j04Var.f.a);
        int i2 = c40Var2.a;
        int i3 = c40Var2.b;
        if (i2 != -1) {
            v5b v5bVar = new v5b(false);
            nif.f(i2 == -1 || i2 > 0);
            v5bVar.c = i2;
            sz5Var.c(v5bVar);
        }
        if (i3 == 1 || i3 == 2) {
            sk1 sk1Var = new sk1();
            SparseArray sparseArray = (SparseArray) sk1Var.j;
            tk1 a = tk1.a(1, i3);
            sparseArray.put(a.a, a);
            tk1 a2 = tk1.a(2, i3);
            sparseArray.put(a2.a, a2);
            sz5Var.c(sk1Var);
        }
        b40 b40Var = new b40(sz5Var.g());
        c40 a3 = b40Var.a(c40Var);
        if ((i2 == -1 || i2 == a3.a) && ((i3 == -1 || i3 == a3.b) && ((i = c40Var2.c) == -1 || i == a3.c))) {
            return b40Var;
        }
        throw new f40("Audio can not be modified to match downstream format", c40Var);
    }

    @Override // g9a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final xd3 b() {
        nif.q(!this.m);
        if (this.d.isEmpty()) {
            return (xd3) this.b.peek();
        }
        return null;
    }

    @Override // a78
    public final void c(j04 j04Var, long j, ew4 ew4Var, boolean z) {
        nif.q(!this.m);
        if (ew4Var == null) {
            nif.p("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            nif.q(ns7.i(ew4Var.t));
            c40 c40Var = new c40(ew4Var);
            nif.p(c40Var, (c40Var.c == -1 || c40Var.a == -1 || c40Var.b == -1) ? false : true);
        }
        this.d.add(new w10(j04Var, j, ew4Var, z));
    }

    @Override // g9a
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final int e(Bitmap bitmap, gx2 gx2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // g9a
    public final boolean g() {
        nif.q(!this.m);
        nif.q(this.d.isEmpty());
        xd3 xd3Var = (xd3) this.b.remove();
        this.c.add(xd3Var);
        this.e.compareAndSet(-9223372036854775807L, xd3Var.e);
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
        }
        return true;
    }

    @Override // g9a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        ByteBuffer d;
        es7 es7Var;
        boolean z;
        c40 c40Var;
        nif.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                b40 b40Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (l.hasRemaining()) {
                        b40Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    } else if (n()) {
                        b40Var.h();
                    }
                }
            }
            if (this.h.f()) {
                b40 b40Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (k.hasRemaining()) {
                        b40Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.g.f() ? this.g.e() : n()) {
                            b40Var2.h();
                        }
                    }
                }
                d = this.h.d();
            } else {
                d = k();
            }
        } else {
            d = g40.a;
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            m2b m2bVar = this.f;
            c40 c40Var2 = this.a;
            w10 w10Var = (w10) this.d.poll();
            w10Var.getClass();
            long j = w10Var.b;
            j04 j04Var = w10Var.a;
            this.l = w10Var.d;
            ew4 ew4Var = w10Var.c;
            if (ew4Var != null) {
                this.k = j;
                c40Var = new c40(ew4Var);
                es7Var = ew4Var.m;
                z = false;
            } else {
                if (j04Var.f.a.isEmpty()) {
                    this.k = j04Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                es7Var = null;
                z = true;
                c40Var = c40Var2;
            }
            long j2 = this.k;
            m2bVar.getClass();
            nif.f(j2 >= 0 || j2 == -9223372036854775807L);
            m2bVar.c = j2;
            if (this.i) {
                b40 b40Var3 = new b40(j04Var.h);
                this.g = b40Var3;
                this.h = i(j04Var, es7Var, b40Var3.a(c40Var), c40Var2, m2bVar);
            }
            d40 d40Var = new d40();
            d40Var.a = 0L;
            e40 a = d40Var.a();
            this.g.b(a);
            this.h.b(a);
            this.j = false;
            this.i = true;
            if (z) {
                this.g.j();
                this.h.h();
            }
        }
        p();
        return g40.a;
    }

    public final ByteBuffer k() {
        return this.g.f() ? this.g.d() : l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            xd3 xd3Var = (xd3) concurrentLinkedQueue.peek();
            if (xd3Var == null) {
                return g40.a;
            }
            boolean isEndOfStream = xd3Var.isEndOfStream();
            this.j = isEndOfStream;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (isEndOfStream) {
                xd3 xd3Var2 = (xd3) concurrentLinkedQueue.remove();
                xd3Var2.clear();
                xd3Var2.e = 0L;
                concurrentLinkedQueue2.add(xd3Var2);
                return g40.a;
            }
            ByteBuffer byteBuffer = xd3Var.c;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            xd3 xd3Var3 = (xd3) concurrentLinkedQueue.remove();
            xd3Var3.clear();
            xd3Var3.e = 0L;
            concurrentLinkedQueue2.add(xd3Var3);
        }
    }

    public final boolean m() {
        if (!this.i) {
            return false;
        }
        if (!this.c.isEmpty()) {
            return true;
        }
        if (!this.h.f() || this.h.e()) {
            return this.g.f() && !this.g.e();
        }
        return true;
    }

    public final boolean n() {
        return this.j || !this.d.isEmpty();
    }

    public final boolean o() {
        if (this.m) {
            return true;
        }
        if (m() || !this.d.isEmpty()) {
            return false;
        }
        return this.k != -9223372036854775807L ? this.l : this.j;
    }

    public final void p() {
        if (this.n || !o()) {
            return;
        }
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
        }
        this.n = true;
    }
}
