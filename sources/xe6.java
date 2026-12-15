// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xe6 {
    public final Thread a;
    public final erb b;
    public final ve6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public xe6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, crb crbVar, ve6 ve6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = ve6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || crbVar == null || ve6Var == null) {
            this.b = null;
        } else {
            this.b = crbVar.a(looper, new qr3(this, (byte) 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new we6(obj));
        }
    }

    public final void b() {
        if (this.i) {
            o7f.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            erb erbVar = this.b;
            erbVar.getClass();
            Handler handler = erbVar.a;
            if (!handler.hasMessages(1)) {
                drb a = erbVar.a(1);
                Message message = a.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                a.a();
            }
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i, ue6 ue6Var) {
        if (this.i) {
            o7f.p(Thread.currentThread() == this.a);
        }
        this.f.add(new yc5((Object) new CopyOnWriteArraySet(this.d), i, (Object) ue6Var, (byte) 5));
    }

    public final void d() {
        if (this.i) {
            o7f.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            we6 we6Var = (we6) it.next();
            ve6 ve6Var = this.c;
            we6Var.d = true;
            if (ve6Var != null && we6Var.c) {
                we6Var.c = false;
                ve6Var.e(we6Var.a, we6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, ue6 ue6Var) {
        c(i, ue6Var);
        b();
    }

    public xe6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
