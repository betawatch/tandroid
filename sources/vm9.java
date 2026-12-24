// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vm9 extends zmd {
    public boolean b;
    public xmd c;
    public final ArrayList d;
    public final on8 e;
    public final Object f;
    public Timer h;
    public z34 n;
    public short r;
    public boolean s;

    public vm9(tmd tmdVar) {
        super("ReadingThread", tmdVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = tmdVar.u;
    }

    @Override // zmd
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            umd umdVar = new umd(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            vq4 vq4Var = this.a.d;
            vq4Var.d(umdVar);
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    yf5Var.getClass();
                }
            }
        }
        tmd tmdVar = this.a;
        xmd xmdVar = this.c;
        synchronized (tmdVar.g) {
            tmdVar.q = true;
            tmdVar.s = xmdVar;
            if (tmdVar.r) {
                tmdVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused) {
                    yf5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        tmd tmdVar = this.a;
        tmdVar.getClass();
        vq4 vq4Var = tmdVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = du7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) vq4Var.r();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.b((tmd) vq4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    yf5Var.getClass();
                }
            }
        } catch (Throwable th) {
            tmdVar.d.d(new umd(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) vq4Var.r();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    yf5Var2.getClass();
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
            z34 z34Var = this.n;
            if (z34Var != null) {
                z34Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (umd e) {
            tmd tmdVar = this.a;
            tmdVar.d.d(e);
            ArrayList arrayList = (ArrayList) tmdVar.d.r();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yf5 yf5Var = (yf5) obj;
                try {
                    try {
                        yf5Var.getClass();
                    } catch (Throwable unused) {
                        yf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            tmdVar.g(xmd.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(xmd xmdVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.r();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yf5 yf5Var = (yf5) obj;
            try {
                try {
                    yf5Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                yf5Var.getClass();
            }
        }
        int i3 = xmdVar.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.d;
            tmd tmdVar = this.a;
            ArrayList arrayList3 = (ArrayList) tmdVar.d.r();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                yf5 yf5Var2 = (yf5) obj2;
                try {
                    try {
                        yf5Var2.getClass();
                    } catch (Throwable unused3) {
                        yf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
            arrayList2.add(xmdVar);
            if (xmdVar.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((xmd) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    umd umdVar = new umd(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(umdVar);
                    ArrayList arrayList4 = (ArrayList) tmdVar.d.r();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        yf5 yf5Var3 = (yf5) obj4;
                        try {
                            try {
                                yf5Var3.getClass();
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            yf5Var3.getClass();
                        }
                    }
                    tmdVar.g(xmd.a(1009, umdVar.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.e == null || !((xmd) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((xmd) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b();
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ArrayList arrayList5 = (ArrayList) this.a.d.r();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                yf5 yf5Var4 = (yf5) obj5;
                try {
                    try {
                        yf5Var4.getClass();
                    } catch (Throwable unused7) {
                        yf5Var4.getClass();
                    }
                } catch (Throwable unused8) {
                }
            }
            if (xmdVar.a) {
                byte[] bArr3 = xmdVar.g;
                if (this.e != null && xmdVar.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.d.add(xmdVar);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    gi9 gi9Var = this.a.b;
                    this.c = xmdVar;
                    synchronized (gi9Var) {
                        int i7 = gi9Var.b;
                        if (i7 == 4 || i7 == 5) {
                            z = false;
                        } else {
                            gi9Var.b = 4;
                            if (gi9Var.c == 1) {
                                gi9Var.c = 2;
                            }
                            this.a.g(xmdVar);
                        }
                    }
                    if (z) {
                        this.a.d.e();
                    }
                    ArrayList arrayList6 = (ArrayList) this.a.d.r();
                    int size6 = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList6.get(i8);
                        i8++;
                        yf5 yf5Var5 = (yf5) obj6;
                        try {
                            try {
                                yf5Var5.getClass();
                            } catch (Throwable unused9) {
                                yf5Var5.getClass();
                            }
                        } catch (Throwable unused10) {
                        }
                    }
                    return false;
                case 9:
                    tmd tmdVar2 = this.a;
                    ArrayList arrayList7 = (ArrayList) tmdVar2.d.r();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        yf5 yf5Var6 = (yf5) obj7;
                        try {
                            try {
                                yf5Var6.getClass();
                            } catch (Throwable unused11) {
                                yf5Var6.getClass();
                            }
                        } catch (Throwable unused12) {
                        }
                    }
                    byte[] bArr4 = xmdVar.g;
                    xmd xmdVar2 = new xmd();
                    xmdVar2.a = true;
                    xmdVar2.e = 10;
                    xmdVar2.c(bArr4);
                    tmdVar2.g(xmdVar2);
                    return true;
                case 10:
                    ArrayList arrayList8 = (ArrayList) this.a.d.r();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        yf5 yf5Var7 = (yf5) obj8;
                        try {
                            try {
                                yf5Var7.getClass();
                            } catch (Throwable unused13) {
                                yf5Var7.getClass();
                            }
                        } catch (Throwable unused14) {
                        }
                    }
                default:
                    return true;
            }
        } else {
            ArrayList arrayList9 = (ArrayList) this.a.d.r();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                yf5 yf5Var8 = (yf5) obj9;
                try {
                    try {
                        yf5Var8.getClass();
                    } catch (Throwable unused15) {
                    }
                } catch (Throwable unused16) {
                    yf5Var8.getClass();
                }
            }
            if (xmdVar.a) {
                byte[] bArr5 = xmdVar.g;
                if (this.e != null && xmdVar.b) {
                    e(bArr5);
                }
                b();
            } else {
                this.d.add(xmdVar);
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
        umd umdVar;
        int F;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.b) {
                    tmd tmdVar = this.a;
                    xmd xmdVar = null;
                    try {
                        xmd d = tmdVar.h.d();
                        j(d);
                        xmdVar = d;
                    } catch (InterruptedIOException e) {
                        if (!this.b) {
                            umdVar = new umd(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = umdVar;
                            if (e instanceof n28) {
                                this.s = true;
                                tmdVar.getClass();
                            } else {
                                this.a.d.d(e);
                                ArrayList arrayList = (ArrayList) tmdVar.d.r();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    yf5 yf5Var = (yf5) obj;
                                    try {
                                        try {
                                            yf5Var.getClass();
                                        } catch (Throwable unused) {
                                            yf5Var.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            F = j19.F(e.a);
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
                            tmdVar.g(xmd.a(i2, e.getMessage()));
                        }
                    } catch (IOException e2) {
                        if (!this.b || !isInterrupted()) {
                            umdVar = new umd(25, "An I/O error occurred while a frame was being read from the web socket: " + e2.getMessage(), e2);
                            e = umdVar;
                            if (e instanceof n28) {
                            }
                            F = j19.F(e.a);
                            int i22 = 1002;
                            if (F != 47) {
                            }
                            tmdVar.g(xmd.a(i22, e.getMessage()));
                        }
                    } catch (umd e3) {
                        e = e3;
                        if (e instanceof n28) {
                        }
                        F = j19.F(e.a);
                        int i222 = 1002;
                        if (F != 47) {
                        }
                        tmdVar.g(xmd.a(i222, e.getMessage()));
                    }
                    if (xmdVar != null && f(xmdVar)) {
                    }
                }
            }
        }
        if (!this.s && this.c == null) {
            i();
            while (true) {
                try {
                    xmd d2 = this.a.h.d();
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
            z34 z34Var = this.n;
            if (z34Var != null) {
                z34Var.cancel();
                this.n = null;
            }
            this.n = new z34(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(xmd xmdVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.e == null || !((i = xmdVar.e) == 1 || i == 2)) && xmdVar.b) {
            throw new umd(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (xmdVar.c) {
            throw new umd(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (xmdVar.d) {
            throw new umd(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = xmdVar.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new umd(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(xmdVar.e));
            }
        }
        if (xmdVar.f) {
            throw new umd(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.d.size() != 0;
            i2 = xmdVar.e;
            if (i2 == 0) {
                if (!z) {
                    throw new umd(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new umd(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!xmdVar.a) {
            throw new umd(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = xmdVar.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new umd(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
