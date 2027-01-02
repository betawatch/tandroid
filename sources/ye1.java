// default package

import java.util.ArrayDeque;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ye1 implements dcb {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public we1 d;
    public long e;
    public long f;
    public long g;

    public ye1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new we1());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            rc1 rc1Var = new rc1((Object) this, (byte) 3);
            xe1 xe1Var = new xe1();
            xe1Var.c = rc1Var;
            arrayDeque.add(xe1Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // y83
    public final void a(long j) {
        this.g = j;
    }

    @Override // dcb
    public final void b(long j) {
        this.e = j;
    }

    @Override // y83
    public final Object d() {
        d7i.q(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        we1 we1Var = (we1) arrayDeque.pollFirst();
        this.d = we1Var;
        return we1Var;
    }

    @Override // y83
    public final void e(Object obj) {
        icb icbVar = (icb) obj;
        d7i.f(icbVar == this.d);
        we1 we1Var = (we1) icbVar;
        if (!we1Var.isEndOfStream()) {
            long j = we1Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    we1Var.clear();
                    this.a.add(we1Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        we1Var.s = j3;
        this.c.add(we1Var);
        this.d = null;
    }

    public abstract mm9 f();

    @Override // y83
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (isEmpty) {
                break;
            }
            we1 we1Var = (we1) arrayDeque2.poll();
            String str = ojf.a;
            we1Var.clear();
            arrayDeque.add(we1Var);
        }
        we1 we1Var2 = this.d;
        if (we1Var2 != null) {
            we1Var2.clear();
            arrayDeque.add(we1Var2);
            this.d = null;
        }
    }

    public abstract void g(we1 we1Var);

    @Override // y83
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public jcb c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            we1 we1Var = (we1) arrayDeque2.peek();
            String str = ojf.a;
            if (we1Var.e > this.e) {
                return null;
            }
            we1 we1Var2 = (we1) arrayDeque2.poll();
            boolean isEndOfStream = we1Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                jcb jcbVar = (jcb) arrayDeque.pollFirst();
                jcbVar.addFlag(4);
                we1Var2.clear();
                arrayDeque3.add(we1Var2);
                return jcbVar;
            }
            g(we1Var2);
            if (i()) {
                mm9 f = f();
                jcb jcbVar2 = (jcb) arrayDeque.pollFirst();
                long j = we1Var2.e;
                jcbVar2.timeUs = j;
                jcbVar2.a = f;
                jcbVar2.b = j;
                we1Var2.clear();
                arrayDeque3.add(we1Var2);
                return jcbVar2;
            }
            we1Var2.clear();
            arrayDeque3.add(we1Var2);
        }
    }

    public abstract boolean i();

    @Override // y83
    public void release() {
    }
}
