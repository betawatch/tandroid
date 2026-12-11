// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yc9 extends v7d {
    public boolean b;
    public t7d c;
    public final ArrayList d;
    public final ee8 e;
    public final Object f;
    public Timer h;
    public gz3 n;
    public short r;
    public boolean s;

    public yc9(p7d p7dVar) {
        super("ReadingThread", p7dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = p7dVar.u;
    }

    @Override // v7d
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            q7d q7dVar = new q7d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            hl4 hl4Var = this.a.d;
            hl4Var.d(q7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    e95Var.getClass();
                }
            }
        }
        p7d p7dVar = this.a;
        t7d t7dVar = this.c;
        synchronized (p7dVar.g) {
            p7dVar.q = true;
            p7dVar.s = t7dVar;
            if (p7dVar.r) {
                p7dVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.getClass();
                } catch (Throwable unused) {
                    e95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        p7d p7dVar = this.a;
        p7dVar.getClass();
        hl4 hl4Var = p7dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = xl7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.b((p7d) hl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    e95Var.getClass();
                }
            }
        } catch (Throwable th) {
            p7dVar.d.d(new q7d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) hl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    e95Var2.getClass();
                }
            }
        }
    }

    public final void d() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            gz3 gz3Var = this.n;
            if (gz3Var != null) {
                gz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (q7d e) {
            p7d p7dVar = this.a;
            p7dVar.d.d(e);
            ArrayList arrayList = (ArrayList) p7dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            p7dVar.g(t7d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(t7d t7dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                e95Var.getClass();
            }
        }
        int i3 = t7dVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            p7d p7dVar = this.a;
            ArrayList arrayList3 = (ArrayList) p7dVar.d.u();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused3) {
                        e95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(t7dVar);
            if (t7dVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((t7d) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    q7d q7dVar = new q7d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(q7dVar);
                    ArrayList arrayList4 = (ArrayList) p7dVar.d.u();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        e95 e95Var3 = (e95) obj4;
                        try {
                            try {
                                e95Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            e95Var3.getClass();
                        }
                    }
                    p7dVar.g(t7d.a(1009, q7dVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((t7d) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((t7d) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.u();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                e95 e95Var4 = (e95) obj5;
                try {
                    try {
                        e95Var4.getClass();
                    } catch (Throwable unused7) {
                        e95Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (t7dVar.a) {
                byte[] bArr3 = t7dVar.g;
                if (this.e != null && t7dVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(t7dVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    k89 k89Var = this.a.b;
                    this.c = t7dVar;
                    synchronized (k89Var) {
                        int i7 = k89Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            k89Var.b = 4;
                            if (k89Var.c == 1) {
                                k89Var.c = 2;
                            }
                            this.a.g(t7dVar);
                        }
                    }
                    if (z) {
                        this.a.d.f();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.u();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        e95 e95Var5 = (e95) obj6;
                        try {
                            try {
                                e95Var5.getClass();
                            } catch (Throwable unused9) {
                                e95Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    p7d p7dVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) p7dVar2.d.u();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        e95 e95Var6 = (e95) obj7;
                        try {
                            try {
                                e95Var6.getClass();
                            } catch (Throwable unused11) {
                                e95Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = t7dVar.g;
                    t7d t7dVar2 = new t7d();
                    t7dVar2.a = true;
                    t7dVar2.e = 10;
                    t7dVar2.c(bArr4);
                    p7dVar2.g(t7dVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.u();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        e95 e95Var7 = (e95) obj8;
                        try {
                            try {
                                e95Var7.getClass();
                            } catch (Throwable unused13) {
                                e95Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.u();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                e95 e95Var8 = (e95) obj9;
                try {
                    try {
                        e95Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    e95Var8.getClass();
                }
            }
            if (t7dVar.a) {
                byte[] bArr5 = t7dVar.g;
                if (this.e != null && t7dVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(t7dVar);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        q7d q7dVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    p7d p7dVar = this.a;
                    t7d t7dVar = null;
                    try {
                        t7d c = p7dVar.h.c();
                        j(c);
                        t7dVar = c;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            q7dVar = new q7d(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = q7dVar;
                            if (e instanceof xt7) {
                                this.s = true;
                                p7dVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) p7dVar.d.u();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    e95 e95Var = (e95) obj;
                                    try {
                                        try {
                                            e95Var.getClass();
                                        } catch (Throwable unused) {
                                            e95Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = zr8.F(e.a);
                            int i2 = 1002;
                            if (F != 47) {
                                switch (F) {
                                    case 19:
                                    case 20:
                                        break;
                                    case 21:
                                    case 22:
                                        i2 = 1009;
                                        break;
                                    default:
                                        switch (F) {
                                        }
                                    case 23:
                                    case 24:
                                        i2 = 1008;
                                        break;
                                }
                            }
                            p7dVar.g(t7d.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            q7dVar = new q7d(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = q7dVar;
                            if (e instanceof xt7) {
                            }
                            F = zr8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            p7dVar.g(t7d.a(i22, e.getMessage()));
                        }
                    } catch (q7d e3) {
                        e = e3;
                        if (e instanceof xt7) {
                        }
                        F = zr8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        p7dVar.g(t7d.a(i222, e.getMessage()));
                    }
                    if (t7dVar != null && f(t7dVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    t7d c2 = this.a.h.c();
                    if (c2.e == 8) {
                        this.c = c2;
                    } else if (isInterrupted()) {
                    }
                } catch (Throwable unused3) {
                }
            }
        }
        d();
    }

    public final void h() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            interrupt();
            this.r = (short) 10000;
            i();
        }
    }

    public final void i() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            gz3 gz3Var = this.n;
            if (gz3Var != null) {
                gz3Var.cancel();
                this.n = null;
            }
            this.n = new gz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(t7d t7dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = t7dVar.e) == 1 || i == 2)) && t7dVar.b) {
            throw new q7d(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (t7dVar.c) {
            throw new q7d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (t7dVar.d) {
            throw new q7d(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = t7dVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new q7d(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(t7dVar.e));
            }
        }
        if (t7dVar.f) {
            throw new q7d(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = t7dVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new q7d(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new q7d(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!t7dVar.a) {
            throw new q7d(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = t7dVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new q7d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
