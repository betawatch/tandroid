// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vaf extends f6f {
    public final LinkedList b;
    public final kn8 c;
    public boolean d;
    public d6f e;
    public boolean f;

    public vaf(z5f z5fVar) {
        super("WritingThread", z5fVar, 2);
        this.b = new LinkedList();
        this.c = z5fVar.u;
    }

    @Override // f6f
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            a6f a6fVar = new a6f(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            mq4 mq4Var = this.a.d;
            mq4Var.d(a6fVar);
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    qf5Var.getClass();
                }
            }
        }
        synchronized (this) {
            this.f = true;
            notifyAll();
        }
        d();
    }

    public final void b() {
        try {
            this.a.i.flush();
            synchronized (this) {
            }
        } catch (IOException e) {
            a6f a6fVar = new a6f(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            mq4 mq4Var = this.a.d;
            mq4Var.d(a6fVar);
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        qf5Var.getClass();
                    } catch (Throwable unused) {
                        qf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw a6fVar;
        }
    }

    public final void c() {
        boolean z;
        z5f z5fVar = this.a;
        synchronized (z5fVar.g) {
            z5fVar.p = true;
            z = z5fVar.o;
        }
        z5fVar.a();
        if (z) {
            z5fVar.f();
        }
        while (true) {
            int i = i();
            if (i != 1) {
                if (i == 3) {
                    try {
                        this.a.i.flush();
                    } catch (IOException unused) {
                    }
                } else if (i != 2) {
                    try {
                        h(false);
                    } catch (a6f unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (a6f unused3) {
                return;
            }
        }
    }

    public final void d() {
        z5f z5fVar = this.a;
        d6f d6fVar = this.e;
        synchronized (z5fVar.g) {
            z5fVar.r = true;
            z5fVar.t = d6fVar;
            if (z5fVar.q) {
                z5fVar.d();
            }
        }
    }

    public final void e(d6f d6fVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = d6fVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = d6fVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((d6f) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, d6fVar);
            } else {
                this.b.addLast(d6fVar);
            }
            notifyAll();
        }
    }

    public final void f() {
        synchronized (this) {
            this.d = true;
            notifyAll();
        }
    }

    public final void g(d6f d6fVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        kn8 kn8Var = this.c;
        boolean z = true;
        if (kn8Var != null && (((i = d6fVar.e) == 1 || i == 2) && d6fVar.a && !d6fVar.b && (bArr = d6fVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = kn8Var.b(bArr);
            } catch (a6f unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                d6fVar.c(bArr2);
                d6fVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.q();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    qf5Var.getClass();
                } catch (Throwable unused2) {
                    qf5Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.q();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                qf5 qf5Var2 = (qf5) obj2;
                try {
                    try {
                        qf5Var2.getClass();
                    } catch (Throwable unused4) {
                        qf5Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = d6fVar.e;
        if (i4 == 8) {
            this.e = d6fVar;
        }
        if (i4 == 8) {
            ai9 ai9Var = this.a.b;
            synchronized (ai9Var) {
                int i5 = ai9Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    ai9Var.b = 4;
                    if (ai9Var.c == 1) {
                        ai9Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(d6fVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.q();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                qf5 qf5Var3 = (qf5) obj3;
                try {
                    try {
                        qf5Var3.getClass();
                    } catch (Throwable unused6) {
                        qf5Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            a6f a6fVar = new a6f(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            mq4 mq4Var = this.a.d;
            mq4Var.d(a6fVar);
            ArrayList arrayList4 = (ArrayList) mq4Var.q();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                qf5 qf5Var4 = (qf5) obj4;
                try {
                    try {
                        qf5Var4.getClass();
                    } catch (Throwable unused8) {
                        qf5Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw a6fVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != 10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        b();
        r0 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r9 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r8.a.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        r2 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (1000 >= (r2 - r0)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        b();
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
    
        g(r2);
        r2 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r2 == 9) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            synchronized (this) {
                d6f d6fVar = (d6f) this.b.poll();
                notifyAll();
                if (d6fVar == null) {
                    break;
                }
            }
        }
        if (!z) {
            this.a.getClass();
        }
        b();
    }

    public final int i() {
        synchronized (this) {
            if (this.d) {
                return 1;
            }
            if (this.e != null) {
                return 1;
            }
            if (this.b.size() == 0) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.d) {
                return 1;
            }
            return this.b.size() == 0 ? 2 : 0;
        }
    }
}
