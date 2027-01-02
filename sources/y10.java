// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y10 {
    public final f40 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final t93 b = new t93();
    public g40 d = g40.e;
    public ByteBuffer g = k40.a;

    public y10(asi asiVar, da9 da9Var) {
        this.c = new f40(da9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        t93 t93Var = this.b;
        boolean z3 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    t93Var.d(this.d);
                    this.e = true;
                } catch (j40 e) {
                    throw j74.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                x10 x10Var = (x10) listIterator.next();
                if (x10Var.b == -1) {
                    a20 a20Var = x10Var.a;
                    if (a20Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            a20Var.j();
                            long j = a20Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                x10Var.b = TLObject.FLAG_31;
                                this.i--;
                            } else {
                                x10Var.b = t93Var.a(a20Var.a, j);
                            }
                        } catch (j40 e2) {
                            throw j74.b(e2, "Unhandled format while adding source " + x10Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return k40.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                x10 x10Var2 = (x10) listIterator2.next();
                int i = x10Var2.b;
                t93 t93Var2 = this.b;
                t93Var2.c();
                boolean z4 = t93Var2.a.indexOfKey(i) >= 0;
                a20 a20Var2 = x10Var2.a;
                if (!z4) {
                    z2 = a20Var2.m;
                } else if (a20Var2.o()) {
                    t93 t93Var3 = this.b;
                    t93Var3.c();
                    long j2 = t93Var3.j;
                    SparseArray sparseArray = t93Var3.a;
                    String str = ojf.a;
                    d7i.p("Source not found.", sparseArray.indexOfKey(i) >= 0);
                    t93Var3.j = Math.max(j2, ((s93) sparseArray.get(i)).a);
                    t93Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = t83.a;
                    synchronized (t83.class) {
                    }
                    if (!t93Var3.k && t93Var3.f()) {
                        t83.c();
                        t93Var3.k = true;
                    }
                    x10Var2.b = TLObject.FLAG_31;
                    this.i--;
                    z2 = a20Var2.m;
                } else {
                    z2 = false;
                }
                if (z2) {
                    listIterator2.remove();
                }
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                x10 x10Var3 = (x10) obj;
                int i3 = x10Var3.b;
                try {
                    this.b.g(i3, x10Var3.a.j());
                } catch (j40 e3) {
                    throw j74.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                }
            }
        }
        if (!this.g.hasRemaining()) {
            this.g = this.b.e();
        }
        ByteBuffer byteBuffer = this.g;
        if (this.c.f()) {
            if (!this.g.hasRemaining() && this.i == 0 && this.b.f()) {
                z3 = true;
            }
            f40 f40Var = this.c;
            if (z3) {
                f40Var.h();
            } else {
                f40Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        t83.b();
        if (b() && !this.h) {
            t83.c();
            this.h = true;
        }
        return byteBuffer;
    }

    public final boolean b() {
        boolean z = !this.g.hasRemaining() && this.i == 0 && this.b.f();
        f40 f40Var = this.c;
        if (f40Var.f()) {
            z = f40Var.e();
        }
        if (z && !this.h) {
            t83.c();
            this.h = true;
        }
        return z;
    }

    public final a20 c(iv3 iv3Var, wo4 wo4Var) {
        d7i.f(wo4Var.Q != -1);
        try {
            a20 a20Var = new a20(this.d, iv3Var, wo4Var);
            if (Objects.equals(this.d, g40.e)) {
                g40 g40Var = a20Var.a;
                this.d = g40Var;
                this.c.a(g40Var);
                f40 f40Var = this.c;
                h40 h40Var = new h40((byte) 0);
                h40Var.a = 0L;
                f40Var.b(h40Var.a());
                LinkedHashMap linkedHashMap = t83.a;
                synchronized (t83.class) {
                }
            }
            this.a.add(new x10(a20Var));
            this.i++;
            t83.b();
            return a20Var;
        } catch (j40 e) {
            throw j74.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        w10 w10Var = new w10((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        bw5 bw5Var = new bw5(it, w10Var);
        while (bw5Var.hasNext()) {
            a20 a20Var = ((x10) bw5Var.next()).a;
            d7i.q(!a20Var.m);
            a20Var.g.j();
            a20Var.h.j();
            a20Var.d.clear();
            a20Var.b.clear();
            a20Var.c.clear();
            a20Var.m = true;
            LinkedHashMap linkedHashMap = t83.a;
            synchronized (t83.class) {
            }
        }
        this.a.clear();
        t93 t93Var = this.b;
        t93Var.a.clear();
        t93Var.b = 0;
        g40 g40Var = g40.e;
        t93Var.c = g40Var;
        t93Var.d = -1;
        t93Var.e = new r93[0];
        t93Var.f = -9223372036854775807L;
        t93Var.g = -1L;
        t93Var.h = 0L;
        t93Var.i = Long.MAX_VALUE;
        t93Var.j = 0L;
        t93Var.k = false;
        t83.c();
        this.c.j();
        this.i = 0;
        this.g = k40.a;
        this.d = g40Var;
        this.h = false;
        t83.c();
    }
}
