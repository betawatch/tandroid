// default package

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x20 implements qh5 {
    public final d50 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final a3b f;
    public c50 g;
    public c50 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public x20(d50 d50Var, o14 o14Var, gx4 gx4Var) {
        d50 d50Var2 = new d50(gx4Var);
        tjf.e(d50Var2, (d50Var2.c == -1 || d50Var2.a == -1 || d50Var2.b == -1) ? false : true);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            ze3 ze3Var = new ze3(2, 0);
            ze3Var.c = order;
            this.b.add(ze3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        a3b a3bVar = new a3b();
        d50 d50Var3 = d50.e;
        a3bVar.d = d50Var3;
        a3bVar.e = d50Var3;
        a3bVar.b = -9223372036854775807L;
        a3bVar.c = -9223372036854775807L;
        ByteBuffer byteBuffer = h50.a;
        a3bVar.f = byteBuffer;
        a3bVar.g = byteBuffer;
        a3bVar.h = byteBuffer;
        this.f = a3bVar;
        c50 c50Var = new c50(o14Var.h);
        this.g = c50Var;
        d50 a = c50Var.a(d50Var2);
        c50 c50Var2 = this.g;
        f50 f50Var = f50.d;
        c50Var2.b(f50Var);
        c50 i2 = i(o14Var, gx4Var.m, a, d50Var, a3bVar);
        this.h = i2;
        i2.b(f50Var);
        d50 d50Var4 = this.h.d;
        this.a = d50Var4;
        tjf.e(d50Var4, d50Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static c50 i(o14 o14Var, ct7 ct7Var, d50 d50Var, d50 d50Var2, a3b a3bVar) {
        int i;
        v06 v06Var = new v06(4);
        v06Var.c(a3bVar);
        o14Var.getClass();
        v06Var.d(o14Var.f.a);
        int i2 = d50Var2.a;
        int i3 = d50Var2.b;
        if (i2 != -1) {
            s6b s6bVar = new s6b(false);
            tjf.f(i2 == -1 || i2 > 0);
            s6bVar.c = i2;
            v06Var.c(s6bVar);
        }
        if (i3 == 1 || i3 == 2) {
            pl1 pl1Var = new pl1();
            SparseArray sparseArray = (SparseArray) pl1Var.j;
            ql1 a = ql1.a(1, i3);
            sparseArray.put(a.a, a);
            ql1 a2 = ql1.a(2, i3);
            sparseArray.put(a2.a, a2);
            v06Var.c(pl1Var);
        }
        c50 c50Var = new c50(v06Var.g());
        d50 a3 = c50Var.a(d50Var);
        if ((i2 == -1 || i2 == a3.a) && ((i3 == -1 || i3 == a3.b) && ((i = d50Var2.c) == -1 || i == a3.c))) {
            return c50Var;
        }
        throw new g50("Audio can not be modified to match downstream format", d50Var);
    }

    @Override // u9a
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final ze3 b() {
        tjf.q(!this.m);
        if (this.d.isEmpty()) {
            return (ze3) this.b.peek();
        }
        return null;
    }

    @Override // s78
    public final void c(o14 o14Var, long j, gx4 gx4Var, boolean z) {
        tjf.q(!this.m);
        if (gx4Var == null) {
            tjf.p("Could not generate silent audio because duration is unknown.", j != -9223372036854775807L);
        } else {
            tjf.q(lt7.i(gx4Var.t));
            d50 d50Var = new d50(gx4Var);
            tjf.p(d50Var, (d50Var.c == -1 || d50Var.a == -1 || d50Var.b == -1) ? false : true);
        }
        this.d.add(new w20(o14Var, j, gx4Var, z));
    }

    @Override // u9a
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final int e(Bitmap bitmap, hy2 hy2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override // u9a
    public final boolean g() {
        tjf.q(!this.m);
        tjf.q(this.d.isEmpty());
        ze3 ze3Var = (ze3) this.b.remove();
        this.c.add(ze3Var);
        this.e.compareAndSet(-9223372036854775807L, ze3Var.e);
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        return true;
    }

    @Override // u9a
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        ByteBuffer d;
        ct7 ct7Var;
        boolean z;
        d50 d50Var;
        tjf.q(!this.m);
        if (this.i) {
            if (this.g.f()) {
                c50 c50Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (l.hasRemaining()) {
                        c50Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    } else if (n()) {
                        c50Var.h();
                    }
                }
            }
            if (this.h.f()) {
                c50 c50Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (k.hasRemaining()) {
                        c50Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    } else {
                        if (this.g.f() ? this.g.e() : n()) {
                            c50Var2.h();
                        }
                    }
                }
                d = this.h.d();
            } else {
                d = k();
            }
        } else {
            d = h50.a;
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = pe3.a;
            synchronized (pe3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            a3b a3bVar = this.f;
            d50 d50Var2 = this.a;
            w20 w20Var = (w20) this.d.poll();
            w20Var.getClass();
            long j = w20Var.b;
            o14 o14Var = w20Var.a;
            this.l = w20Var.d;
            gx4 gx4Var = w20Var.c;
            if (gx4Var != null) {
                this.k = j;
                d50Var = new d50(gx4Var);
                ct7Var = gx4Var.m;
                z = false;
            } else {
                if (o14Var.f.a.isEmpty()) {
                    this.k = o14Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                ct7Var = null;
                z = true;
                d50Var = d50Var2;
            }
            long j2 = this.k;
            a3bVar.getClass();
            tjf.f(j2 >= 0 || j2 == -9223372036854775807L);
            a3bVar.c = j2;
            if (this.i) {
                c50 c50Var3 = new c50(o14Var.h);
                this.g = c50Var3;
                this.h = i(o14Var, ct7Var, c50Var3.a(d50Var), d50Var2, a3bVar);
            }
            e50 e50Var = new e50();
            e50Var.a = 0L;
            f50 a = e50Var.a();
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
        return h50.a;
    }

    public final ByteBuffer k() {
        return this.g.f() ? this.g.d() : l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            ze3 ze3Var = (ze3) concurrentLinkedQueue.peek();
            if (ze3Var == null) {
                return h50.a;
            }
            boolean isEndOfStream = ze3Var.isEndOfStream();
            this.j = isEndOfStream;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
            if (isEndOfStream) {
                ze3 ze3Var2 = (ze3) concurrentLinkedQueue.remove();
                ze3Var2.clear();
                ze3Var2.e = 0L;
                concurrentLinkedQueue2.add(ze3Var2);
                return h50.a;
            }
            ByteBuffer byteBuffer = ze3Var.c;
            byteBuffer.getClass();
            if (byteBuffer.hasRemaining()) {
                return byteBuffer;
            }
            ze3 ze3Var3 = (ze3) concurrentLinkedQueue.remove();
            ze3Var3.clear();
            ze3Var3.e = 0L;
            concurrentLinkedQueue2.add(ze3Var3);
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
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        this.n = true;
    }
}
