// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zbd extends k7d {
    public final LinkedList b;
    public final id8 c;
    public boolean d;
    public i7d e;
    public boolean f;

    public zbd(e7d e7dVar) {
        super("WritingThread", e7dVar, 2);
        this.b = new LinkedList();
        this.c = e7dVar.u;
    }

    @Override // k7d
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            f7d f7dVar = new f7d(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            dl4 dl4Var = this.a.d;
            dl4Var.d(f7dVar);
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    a85Var.getClass();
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
            f7d f7dVar = new f7d(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            dl4 dl4Var = this.a.d;
            dl4Var.d(f7dVar);
            ArrayList arrayList = (ArrayList) dl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a85 a85Var = (a85) obj;
                try {
                    try {
                        a85Var.getClass();
                    } catch (Throwable unused) {
                        a85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            throw f7dVar;
        }
    }

    public final void c() {
        boolean z;
        e7d e7dVar = this.a;
        synchronized (e7dVar.g) {
            e7dVar.p = true;
            z = e7dVar.o;
        }
        e7dVar.a();
        if (z) {
            e7dVar.f();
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
                    } catch (f7d unused2) {
                    }
                } else {
                    continue;
                }
            }
            try {
                h(true);
                return;
            } catch (f7d unused3) {
                return;
            }
        }
    }

    public final void d() {
        e7d e7dVar = this.a;
        i7d i7dVar = this.e;
        synchronized (e7dVar.g) {
            e7dVar.r = true;
            e7dVar.t = i7dVar;
            if (e7dVar.q) {
                e7dVar.d();
            }
        }
    }

    public final void e(i7d i7dVar) {
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (!this.d && this.e == null) {
                int i = i7dVar.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = i7dVar.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.b;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((i7d) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, i7dVar);
            } else {
                this.b.addLast(i7dVar);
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

    public final void g(i7d i7dVar) {
        int i;
        byte[] bArr;
        byte[] bArr2;
        id8 id8Var = this.c;
        boolean z = true;
        if (id8Var != null && (((i = i7dVar.e) == 1 || i == 2) && i7dVar.a && !i7dVar.b && (bArr = i7dVar.g) != null && bArr.length != 0)) {
            try {
                bArr2 = id8Var.b(bArr);
            } catch (f7d unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                i7dVar.c(bArr2);
                i7dVar.b = true;
            }
        }
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            a85 a85Var = (a85) obj;
            try {
                try {
                    a85Var.getClass();
                } catch (Throwable unused2) {
                    a85Var.getClass();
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
                a85 a85Var2 = (a85) obj2;
                try {
                    try {
                        a85Var2.getClass();
                    } catch (Throwable unused4) {
                        a85Var2.getClass();
                    }
                } catch (Throwable unused5) {
                }
            }
            return;
        }
        int i4 = i7dVar.e;
        if (i4 == 8) {
            this.e = i7dVar;
        }
        if (i4 == 8) {
            n79 n79Var = this.a.b;
            synchronized (n79Var) {
                int i5 = n79Var.b;
                if (i5 == 4 || i5 == 5) {
                    z = false;
                } else {
                    n79Var.b = 4;
                    if (n79Var.c == 1) {
                        n79Var.c = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f();
            }
        }
        try {
            this.a.i.a(i7dVar);
            ArrayList arrayList3 = (ArrayList) this.a.d.u();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                a85 a85Var3 = (a85) obj3;
                try {
                    try {
                        a85Var3.getClass();
                    } catch (Throwable unused6) {
                        a85Var3.getClass();
                    }
                } catch (Throwable unused7) {
                }
            }
        } catch (IOException e) {
            f7d f7dVar = new f7d(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            dl4 dl4Var = this.a.d;
            dl4Var.d(f7dVar);
            ArrayList arrayList4 = (ArrayList) dl4Var.u();
            int size4 = arrayList4.size();
            while (i2 < size4) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                a85 a85Var4 = (a85) obj4;
                try {
                    try {
                        a85Var4.getClass();
                    } catch (Throwable unused8) {
                        a85Var4.getClass();
                    }
                } catch (Throwable unused9) {
                }
            }
            throw f7dVar;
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
                i7d i7dVar = (i7d) this.b.poll();
                notifyAll();
                if (i7dVar == null) {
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
