// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v99 extends d8g {
    public boolean b;
    public b8g c;
    public final ArrayList d;
    public final cc8 e;
    public final Object f;
    public Timer h;
    public bz3 n;
    public short r;
    public boolean s;

    public v99(x7g x7gVar) {
        super("ReadingThread", x7gVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = x7gVar.u;
    }

    @Override // d8g
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            y7g y7gVar = new y7g(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            gk4 gk4Var = this.a.d;
            gk4Var.g(y7gVar);
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    u85Var.getClass();
                }
            }
        }
        x7g x7gVar = this.a;
        b8g b8gVar = this.c;
        synchronized (x7gVar.g) {
            x7gVar.q = true;
            x7gVar.s = b8gVar;
            if (x7gVar.r) {
                x7gVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.v();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.getClass();
                } catch (Throwable unused) {
                    u85Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        x7g x7gVar = this.a;
        x7gVar.getClass();
        gk4 gk4Var = x7gVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = vj7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.b((x7g) gk4Var.c, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    u85Var.getClass();
                }
            }
        } catch (Throwable th) {
            x7gVar.d.g(new y7g(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) gk4Var.v();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u85 u85Var2 = (u85) obj2;
                try {
                    try {
                        u85Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    u85Var2.getClass();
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
            bz3 bz3Var = this.n;
            if (bz3Var != null) {
                bz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (y7g e) {
            x7g x7gVar = this.a;
            x7gVar.d.g(e);
            ArrayList arrayList = (ArrayList) x7gVar.d.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        u85Var.getClass();
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            x7gVar.g(b8g.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(b8g b8gVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.v();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                u85Var.getClass();
            }
        }
        int i3 = b8gVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            x7g x7gVar = this.a;
            ArrayList arrayList3 = (ArrayList) x7gVar.d.v();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                u85 u85Var2 = (u85) obj2;
                try {
                    try {
                        u85Var2.getClass();
                    } catch (Throwable unused3) {
                        u85Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(b8gVar);
            if (b8gVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((b8g) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    y7g y7gVar = new y7g(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.g(y7gVar);
                    ArrayList arrayList4 = (ArrayList) x7gVar.d.v();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        u85 u85Var3 = (u85) obj4;
                        try {
                            try {
                                u85Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            u85Var3.getClass();
                        }
                    }
                    x7gVar.g(b8g.a(1009, y7gVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((b8g) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((b8g) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.v();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                u85 u85Var4 = (u85) obj5;
                try {
                    try {
                        u85Var4.getClass();
                    } catch (Throwable unused7) {
                        u85Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (b8gVar.a) {
                byte[] bArr3 = b8gVar.g;
                if (this.e != null && b8gVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(b8gVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    n59 n59Var = this.a.b;
                    this.c = b8gVar;
                    synchronized (n59Var) {
                        int i7 = n59Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            n59Var.b = 4;
                            if (n59Var.c == 1) {
                                n59Var.c = 2;
                            }
                            this.a.g(b8gVar);
                        }
                    }
                    if (z) {
                        this.a.d.h();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.v();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        u85 u85Var5 = (u85) obj6;
                        try {
                            try {
                                u85Var5.getClass();
                            } catch (Throwable unused9) {
                                u85Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    x7g x7gVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) x7gVar2.d.v();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        u85 u85Var6 = (u85) obj7;
                        try {
                            try {
                                u85Var6.getClass();
                            } catch (Throwable unused11) {
                                u85Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = b8gVar.g;
                    b8g b8gVar2 = new b8g();
                    b8gVar2.a = true;
                    b8gVar2.e = 10;
                    b8gVar2.c(bArr4);
                    x7gVar2.g(b8gVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.v();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        u85 u85Var7 = (u85) obj8;
                        try {
                            try {
                                u85Var7.getClass();
                            } catch (Throwable unused13) {
                                u85Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.v();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                u85 u85Var8 = (u85) obj9;
                try {
                    try {
                        u85Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    u85Var8.getClass();
                }
            }
            if (b8gVar.a) {
                byte[] bArr5 = b8gVar.g;
                if (this.e != null && b8gVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(b8gVar);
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
        y7g y7gVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    x7g x7gVar = this.a;
                    b8g b8gVar = null;
                    try {
                        b8g d = x7gVar.h.d();
                        j(d);
                        b8gVar = d;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            y7gVar = new y7g(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = y7gVar;
                            if (e instanceof bs7) {
                                this.s = true;
                                x7gVar.getClass();
                            } else {
                                this.a.d.g(e);
                                ArrayList arrayList = (ArrayList) x7gVar.d.v();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    u85 u85Var = (u85) obj;
                                    try {
                                        try {
                                            u85Var.getClass();
                                        } catch (Throwable unused) {
                                            u85Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = qp8.F(e.a);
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
                            x7gVar.g(b8g.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            y7gVar = new y7g(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = y7gVar;
                            if (e instanceof bs7) {
                            }
                            F = qp8.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            x7gVar.g(b8g.a(i22, e.getMessage()));
                        }
                    } catch (y7g e3) {
                        e = e3;
                        if (e instanceof bs7) {
                        }
                        F = qp8.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        x7gVar.g(b8g.a(i222, e.getMessage()));
                    }
                    if (b8gVar != null && f(b8gVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    b8g d2 = this.a.h.d();
                    if (d2.e == 8) {
                        this.c = d2;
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
            bz3 bz3Var = this.n;
            if (bz3Var != null) {
                bz3Var.cancel();
                this.n = null;
            }
            this.n = new bz3(this, (byte) 2);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(b8g b8gVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = b8gVar.e) == 1 || i == 2)) && b8gVar.b) {
            throw new y7g(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (b8gVar.c) {
            throw new y7g(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (b8gVar.d) {
            throw new y7g(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = b8gVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new y7g(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(b8gVar.e));
            }
        }
        if (b8gVar.f) {
            throw new y7g(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = b8gVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new y7g(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new y7g(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!b8gVar.a) {
            throw new y7g(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = b8gVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new y7g(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
