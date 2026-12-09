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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class y7d {
    public final hwa a;
    public final t89 b;
    public final uga c;
    public final hl4 d;
    public final fm8 e;
    public final fm8 f;
    public mo6 h;
    public d8d i;
    public hd9 j;
    public scd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public c8d s;
    public c8d t;
    public ne8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public y7d(boolean z, String str, String str2, String str3, hwa hwaVar) {
        this.a = hwaVar;
        t89 t89Var = new t89((byte) 6);
        t89Var.c = 1;
        t89Var.b = 1;
        this.b = t89Var;
        this.c = new uga(str, str2, str3, z);
        hl4 hl4Var = new hl4();
        hl4Var.c = new ArrayList();
        hl4Var.a = true;
        hl4Var.b = this;
        this.d = hl4Var;
        byte b = 16;
        this.e = new fm8(this, "PingSender", new dl5(b));
        this.f = new fm8(this, "PongSender", new dl5(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.s();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        bm.f3(new sd7((Object) f95Var, r11.b, f95Var.a, f95Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            t89 t89Var = this.b;
            if (t89Var.b != 1) {
                throw new z7d(1, "The current state of the WebSocket is not CREATED.");
            }
            t89Var.b = 2;
        }
        this.d.f();
        try {
            hwa hwaVar = this.a;
            try {
                hwaVar.a();
                h(hwaVar.g);
                ArrayList arrayList = this.l;
                ne8 ne8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        a8d a8dVar = (a8d) obj;
                        if (a8dVar instanceof ne8) {
                            ne8Var = (ne8) a8dVar;
                            break;
                        }
                    }
                }
                this.u = ne8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (z7d e) {
                Socket socket = hwaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (z7d e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.f();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = js8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                t89 t89Var = this.b;
                t89Var.b = 4;
                if (t89Var.c == 1) {
                    t89Var.c = 3;
                }
                g(c8d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            vu2 vu2Var = new vu2("FinishThread", this, i, b);
            hl4 hl4Var = vu2Var.a.d;
            if (hl4Var != null) {
                ArrayList arrayList = (ArrayList) hl4Var.s();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    f95 f95Var = (f95) obj;
                    try {
                        try {
                            f95Var.getClass();
                        } catch (Throwable unused) {
                            f95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            vu2Var.start();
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
        this.d.f();
        hl4 hl4Var = this.d;
        c8d c8dVar = this.s;
        c8d c8dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) hl4Var.s();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f95 f95Var = (f95) obj;
            try {
                try {
                    f95Var.a((y7d) hl4Var.b, c8dVar, c8dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                f95Var.getClass();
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
        fm8 fm8Var = this.e;
        synchronized (fm8Var) {
        }
        fm8Var.e();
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

    public final void g(c8d c8dVar) {
        if (c8dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    scd scdVar = this.k;
                    if (scdVar == null) {
                        return;
                    }
                    scdVar.e(c8dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        a8d a8dVar;
        a8d a8dVar2;
        String str;
        try {
            byte b = 1;
            mo6 mo6Var = new mo6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                d8d d8dVar = new d8d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                km7.a.nextBytes(bArr);
                String a = n41.a(bArr);
                uga ugaVar = this.c;
                ugaVar.e = a;
                String y = bh4.y("GET ", (String) ugaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) ugaVar.c});
                arrayList.add(uga.h);
                arrayList.add(uga.n);
                arrayList.add(uga.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) ugaVar.e});
                String str2 = (String) ugaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + n41.a(km7.a(str2))});
                }
                StringBuilder l = k10.l(y, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.s();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    f95 f95Var = (f95) obj2;
                    try {
                        try {
                            f95Var.getClass();
                        } catch (Throwable unused) {
                            f95Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    d8dVar.write(km7.a(sb));
                    d8dVar.flush();
                    cv4 cv4Var = new cv4(this);
                    try {
                        String b2 = km7.b(mo6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new z7d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            co5 co5Var = new co5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = km7.b(mo6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            cv4.d0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new z7d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                cv4.d0(sb2.toString(), treeMap);
                            }
                            if (co5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        mo6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new l18(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + co5Var, co5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new l18(10, "The opening handshake response does not contain 'Upgrade' header.", co5Var);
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
                                            throw new l18(12, "The opening handshake response does not contain 'Connection' header.", co5Var);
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
                                                        throw new l18(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", co5Var);
                                                    }
                                                    try {
                                                        if (!n41.a(MessageDigest.getInstance("SHA-1").digest(km7.a(bh4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new l18(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", co5Var);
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
                                                                        if (w9f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                ne8 ne8Var = new ne8(str4);
                                                                                ne8Var.c = 32768;
                                                                                a8dVar2 = ne8Var;
                                                                            } else {
                                                                                a8dVar2 = new a8d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (w9f.a(str5)) {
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
                                                                                        if (str == null || w9f.a(str)) {
                                                                                            if (!w9f.a(str5)) {
                                                                                                jh6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !w9f.a(str)) {
                                                                                                jh6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            a8dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            a8dVar = a8dVar2;
                                                                            if (a8dVar != null) {
                                                                                throw new l18(16, k10.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), co5Var);
                                                                            }
                                                                            String str6 = a8dVar.a;
                                                                            uga ugaVar2 = ((y7d) cv4Var.a).c;
                                                                            if (str6 == null) {
                                                                                ugaVar2.getClass();
                                                                            }
                                                                            throw new l18(17, k10.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), co5Var);
                                                                        }
                                                                    }
                                                                }
                                                                a8dVar = null;
                                                                if (a8dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        a8d a8dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            a8d a8dVar4 = (a8d) obj3;
                                                            if (a8dVar4 instanceof ne8) {
                                                                if (a8dVar3 != null) {
                                                                    throw new l18(18, k10.j("'", a8dVar3.a, "' extension and '", a8dVar4.a, "' extension conflict with each other."), co5Var);
                                                                }
                                                                a8dVar3 = a8dVar4;
                                                            }
                                                        }
                                                        ((y7d) cv4Var.a).l = arrayList3;
                                                    }
                                                    cv4Var.q0(co5Var, treeMap);
                                                    this.h = mo6Var;
                                                    this.i = d8dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new l18(13, "'Upgrade' was not found in 'Connection' header.", co5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new l18(11, "'websocket' was not found in 'Upgrade' header.", co5Var);
                        } catch (Exception unused6) {
                            throw new z7d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new z7d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new z7d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new z7d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new z7d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        hd9 hd9Var = new hd9(this);
        scd scdVar = new scd(this);
        synchronized (this.g) {
            this.j = hd9Var;
            this.k = scdVar;
        }
        hl4 hl4Var = hd9Var.a.d;
        int i = 0;
        if (hl4Var != null) {
            ArrayList arrayList = (ArrayList) hl4Var.s();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                f95 f95Var = (f95) obj;
                try {
                    try {
                        f95Var.getClass();
                    } catch (Throwable unused) {
                        f95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        hl4 hl4Var2 = scdVar.a.d;
        if (hl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) hl4Var2.s();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                f95 f95Var2 = (f95) obj2;
                try {
                    try {
                        f95Var2.getClass();
                    } catch (Throwable unused3) {
                        f95Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        hd9Var.start();
        scdVar.start();
    }

    public final void j() {
        hd9 hd9Var;
        scd scdVar;
        synchronized (this.g) {
            hd9Var = this.j;
            scdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (hd9Var != null) {
            hd9Var.h();
        }
        if (scdVar != null) {
            scdVar.f();
        }
    }
}
