// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w6d extends e2d {
    public final LinkedList b;
    public final c98 c;
    public boolean d;
    public c2d e;
    public boolean f;

    public w6d(y1d y1dVar) {
        super("WritingThread", y1dVar, 2);
        this.b = new LinkedList();
        this.c = y1dVar.u;
    }

    @Override // e2d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            z1d z1dVar = new z1d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            bj4 bj4Var = this.a.d;
            bj4Var.d(z1dVar);
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    l55Var.getClass();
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
            z1d z1dVar = new z1d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            bj4 bj4Var = this.a.d;
            bj4Var.d(z1dVar);
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        l55Var.getClass();
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw z1dVar;
        }
    }

    public final void c() {
        boolean z;
        y1d y1dVar = this.a;
        synchronized (y1dVar.g) {
            y1dVar.p = true;
            z = y1dVar.o;
        }
        y1dVar.a();
        if (z) {
            y1dVar.f();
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
                    } catch (z1d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (z1d unused3) {
                return;
            }
        }
    }

    public final void d() {
        y1d y1dVar = this.a;
        c2d c2dVar = this.e;
        synchronized (y1dVar.g) {
            y1dVar.r = true;
            y1dVar.t = c2dVar;
            if (y1dVar.q) {
                y1dVar.d();
            }
        }
    }

    public final void e(c2d c2dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = c2dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = c2dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((c2d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, c2dVar);
            } else {
                this.b.addLast(c2dVar);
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

    public final void g(c2d c2dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        c98 c98Var = this.c;
        boolean z = true;
        if (c98Var != null && (((i = c2dVar.e) == 1 || i == 2) && c2dVar.a && !c2dVar.b && (bArr = c2dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = c98Var.b(bArr);
            } catch (z1d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                c2dVar.c(bArr2);
                c2dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.getClass();
                } catch (Throwable unused2) {
                    l55Var.getClass();
                }
            } catch (Throwable unused3) {
            }
        }
        if (this.e != null) {
            ArrayList arrayList2 = (ArrayList) this.a.d.u();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused4) {
                        l55Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = c2dVar.e;
        if (i4 == 8) {
            this.e = c2dVar;
        }
        if (i4 == 8) {
            b39 b39Var = this.a.b;
            synchronized (b39Var) {
                int i5 = b39Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    b39Var.b = 4;
                    if (b39Var.c == 1) {
                        b39Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.e();
            }
        }
        try {
            this.a.i.a(c2dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                l55 l55Var3 = (l55) obj3;
                try {
                    try {
                        l55Var3.getClass();
                    } catch (Throwable unused6) {
                        l55Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            z1d z1dVar = new z1d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            bj4 bj4Var = this.a.d;
            bj4Var.d(z1dVar);
            ArrayList arrayList4 = (ArrayList) bj4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                l55 l55Var4 = (l55) obj4;
                try {
                    try {
                        l55Var4.getClass();
                    } catch (Throwable unused8) {
                        l55Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw z1dVar;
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
                c2d c2dVar = (c2d) this.b.poll();
                notifyAll();
                if (c2dVar == null) {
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
