// default package

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z5f {
    public final b7b a;
    public final ai9 b;
    public final ira c;
    public final mq4 d;
    public final zu8 e;
    public final zu8 f;
    public vv6 h;
    public e6f i;
    public pm9 j;
    public vaf k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public d6f s;
    public d6f t;
    public kn8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public z5f(boolean z, String str, String str2, String str3, b7b b7bVar) {
        this.a = b7bVar;
        ai9 ai9Var = new ai9((byte) 6);
        ai9Var.c = 1;
        ai9Var.b = 1;
        this.b = ai9Var;
        this.c = new ira(str, str2, str3, z);
        mq4 mq4Var = new mq4();
        mq4Var.c = new ArrayList();
        mq4Var.a = true;
        mq4Var.b = this;
        this.d = mq4Var;
        byte b = 16;
        this.e = new zu8(this, "PingSender", new ceh(b));
        this.f = new zu8(this, "PongSender", new ceh(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.q();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qf5 qf5Var = (qf5) obj;
                try {
                    try {
                        an.h3(new zk7((Object) qf5Var, r11.b, qf5Var.a, qf5Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        qf5Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            ai9 ai9Var = this.b;
            if (ai9Var.b != 1) {
                throw new a6f(1, "The current state of the WebSocket is not CREATED.");
            }
            ai9Var.b = 2;
        }
        this.d.e();
        try {
            b7b b7bVar = this.a;
            try {
                b7bVar.a();
                h(b7bVar.g);
                ArrayList arrayList = this.l;
                kn8 kn8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        b6f b6fVar = (b6f) obj;
                        if (b6fVar instanceof kn8) {
                            kn8Var = (kn8) b6fVar;
                            break;
                        }
                    }
                }
                this.u = kn8Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (a6f e) {
                Socket socket = b7bVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (a6f e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.e();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = g19.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                ai9 ai9Var = this.b;
                ai9Var.b = 4;
                if (ai9Var.c == 1) {
                    ai9Var.c = 3;
                }
                g(d6f.a(1000, null));
                this.d.e();
                j();
                return;
            }
            hx2 hx2Var = new hx2("FinishThread", this, i, b);
            mq4 mq4Var = hx2Var.a.d;
            if (mq4Var != null) {
                ArrayList arrayList = (ArrayList) mq4Var.q();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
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
            }
            hx2Var.start();
        }
    }

    public final void d() {
        this.e.g();
        this.f.g();
        Socket socket = this.a.g;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.b) {
            this.b.b = 5;
        }
        this.d.e();
        mq4 mq4Var = this.d;
        d6f d6fVar = this.s;
        d6f d6fVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) mq4Var.q();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qf5 qf5Var = (qf5) obj;
            try {
                try {
                    qf5Var.a((z5f) mq4Var.b, d6fVar, d6fVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                qf5Var.getClass();
            }
        }
    }

    public final void e() {
        boolean z;
        synchronized (this.g) {
            this.o = true;
            z = this.p;
        }
        a();
        if (z) {
            f();
        }
    }

    public final void f() {
        zu8 zu8Var = this.e;
        synchronized (zu8Var) {
        }
        zu8Var.e();
        this.f.f();
    }

    public final void finalize() {
        boolean z;
        synchronized (this.b) {
            z = this.b.b == 1;
        }
        if (z) {
            d();
        }
        super.finalize();
    }

    public final void g(d6f d6fVar) {
        if (d6fVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    vaf vafVar = this.k;
                    if (vafVar == null) {
                        return;
                    }
                    vafVar.e(d6fVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        b6f b6fVar;
        b6f b6fVar2;
        String str;
        try {
            byte b = 1;
            vv6 vv6Var = new vv6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                e6f e6fVar = new e6f(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                zt7.a.nextBytes(bArr);
                String a = kf1.a(bArr);
                ira iraVar = this.c;
                iraVar.e = a;
                String n = qz6.n("GET ", (String) iraVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) iraVar.c});
                arrayList.add(ira.h);
                arrayList.add(ira.n);
                arrayList.add(ira.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) iraVar.e});
                String str2 = (String) iraVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + kf1.a(zt7.a(str2))});
                }
                StringBuilder l = w50.l(n, "\r\n");
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String[] strArr = (String[]) obj;
                    l.append(strArr[0]);
                    l.append(": ");
                    l.append(strArr[1]);
                    l.append("\r\n");
                }
                l.append("\r\n");
                String sb = l.toString();
                ArrayList arrayList2 = (ArrayList) this.d.q();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    qf5 qf5Var = (qf5) obj2;
                    try {
                        try {
                            qf5Var.getClass();
                        } catch (Throwable unused) {
                            qf5Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    e6fVar.write(zt7.a(sb));
                    e6fVar.flush();
                    bl3 bl3Var = new bl3((Object) this, (byte) 11);
                    try {
                        String b2 = zt7.b(vv6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new a6f(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            ru5 ru5Var = new ru5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = zt7.b(vv6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            bl3.S(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new a6f(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                bl3.S(sb2.toString(), treeMap);
                            }
                            if (ru5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        vv6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new ea8(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + ru5Var, ru5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new ea8(10, "The opening handshake response does not contain 'Upgrade' header.", ru5Var);
                            }
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String[] split = ((String) it.next()).split("\\s*,\\s*");
                                int length = split.length;
                                int i5 = 0;
                                while (i5 < length) {
                                    if ("websocket".equalsIgnoreCase(split[i5])) {
                                        List list2 = (List) treeMap.get("Connection");
                                        if (list2 == null || list2.size() == 0) {
                                            throw new ea8(12, "The opening handshake response does not contain 'Connection' header.", ru5Var);
                                        }
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            String[] split2 = ((String) it2.next()).split("\\s*,\\s*");
                                            int length2 = split2.length;
                                            int i6 = 0;
                                            while (i6 < length2) {
                                                if ("Upgrade".equalsIgnoreCase(split2[i6])) {
                                                    List list3 = (List) treeMap.get("Sec-WebSocket-Accept");
                                                    if (list3 == null) {
                                                        throw new ea8(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", ru5Var);
                                                    }
                                                    try {
                                                        if (!kf1.a(MessageDigest.getInstance("SHA-1").digest(zt7.a(kl4.q(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new ea8(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", ru5Var);
                                                        }
                                                    } catch (Exception unused5) {
                                                    }
                                                    List list4 = (List) treeMap.get("Sec-WebSocket-Extensions");
                                                    if (list4 != null && list4.size() != 0) {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        Iterator it3 = list4.iterator();
                                                        while (it3.hasNext()) {
                                                            String[] split3 = ((String) it3.next()).split("\\s*,\\s*");
                                                            if (split3.length > 0) {
                                                                String str3 = split3[0];
                                                                if (str3 != null) {
                                                                    String[] split4 = str3.trim().split("\\s*;\\s*");
                                                                    if (split4.length != 0) {
                                                                        String str4 = split4[0];
                                                                        if (n9h.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                kn8 kn8Var = new kn8(str4);
                                                                                kn8Var.c = 32768;
                                                                                b6fVar2 = kn8Var;
                                                                            } else {
                                                                                b6fVar2 = new b6f(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (n9h.a(str5)) {
                                                                                        if (split5.length != 2 || (str = split5[b]) == null) {
                                                                                            str = null;
                                                                                        } else {
                                                                                            int length3 = str.length();
                                                                                            if (length3 >= 2 && str.charAt(0) == '\"') {
                                                                                                int i8 = length3 - 1;
                                                                                                if (str.charAt(i8) == '\"') {
                                                                                                    str = str.substring(b, i8);
                                                                                                    if (str.indexOf(92) >= 0) {
                                                                                                        int length4 = str.length();
                                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                                        boolean z = false;
                                                                                                        for (int i9 = 0; i9 < length4; i9++) {
                                                                                                            char charAt2 = str.charAt(i9);
                                                                                                            if (charAt2 != '\\' || z) {
                                                                                                                sb3.append(charAt2);
                                                                                                                z = false;
                                                                                                            } else {
                                                                                                                z = true;
                                                                                                            }
                                                                                                        }
                                                                                                        str = sb3.toString();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (str == null || n9h.a(str)) {
                                                                                            if (!n9h.a(str5)) {
                                                                                                po6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !n9h.a(str)) {
                                                                                                po6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            b6fVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            b6fVar = b6fVar2;
                                                                            if (b6fVar != null) {
                                                                                throw new ea8(16, w50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), ru5Var);
                                                                            }
                                                                            String str6 = b6fVar.a;
                                                                            ira iraVar2 = ((z5f) bl3Var.b).c;
                                                                            if (str6 == null) {
                                                                                iraVar2.getClass();
                                                                            }
                                                                            throw new ea8(17, w50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), ru5Var);
                                                                        }
                                                                    }
                                                                }
                                                                b6fVar = null;
                                                                if (b6fVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        b6f b6fVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            b6f b6fVar4 = (b6f) obj3;
                                                            if (b6fVar4 instanceof kn8) {
                                                                if (b6fVar3 != null) {
                                                                    throw new ea8(18, w50.j("'", b6fVar3.a, "' extension and '", b6fVar4.a, "' extension conflict with each other."), ru5Var);
                                                                }
                                                                b6fVar3 = b6fVar4;
                                                            }
                                                        }
                                                        ((z5f) bl3Var.b).l = arrayList3;
                                                    }
                                                    bl3Var.f0(ru5Var, treeMap);
                                                    this.h = vv6Var;
                                                    this.i = e6fVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new ea8(13, "'Upgrade' was not found in 'Connection' header.", ru5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new ea8(11, "'websocket' was not found in 'Upgrade' header.", ru5Var);
                        } catch (Exception unused6) {
                            throw new a6f(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new a6f(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new a6f(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new a6f(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new a6f(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        pm9 pm9Var = new pm9(this);
        vaf vafVar = new vaf(this);
        synchronized (this.g) {
            this.j = pm9Var;
            this.k = vafVar;
        }
        mq4 mq4Var = pm9Var.a.d;
        int i = 0;
        if (mq4Var != null) {
            ArrayList arrayList = (ArrayList) mq4Var.q();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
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
        }
        mq4 mq4Var2 = vafVar.a.d;
        if (mq4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) mq4Var2.q();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                qf5 qf5Var2 = (qf5) obj2;
                try {
                    try {
                        qf5Var2.getClass();
                    } catch (Throwable unused3) {
                        qf5Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        pm9Var.start();
        vafVar.start();
    }

    public final void j() {
        pm9 pm9Var;
        vaf vafVar;
        synchronized (this.g) {
            pm9Var = this.j;
            vafVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (pm9Var != null) {
            pm9Var.h();
        }
        if (vafVar != null) {
            vafVar.f();
        }
    }
}
