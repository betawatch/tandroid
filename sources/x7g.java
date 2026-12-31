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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x7g {
    public final cra a;
    public final n59 b;
    public final sca c;
    public final gk4 d;
    public final nj8 e;
    public final nj8 f;
    public rm6 h;
    public c8g i;
    public v99 j;
    public pcg k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public b8g s;
    public b8g t;
    public cc8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public x7g(boolean z, String str, String str2, String str3, cra craVar) {
        this.a = craVar;
        n59 n59Var = new n59((byte) 6);
        n59Var.c = 1;
        n59Var.b = 1;
        this.b = n59Var;
        this.c = new sca(str, str2, str3, z);
        this.d = new gk4(this);
        byte b = 16;
        this.e = new nj8(this, "PingSender", new jri(b));
        this.f = new nj8(this, "PongSender", new jri(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.v();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u85 u85Var = (u85) obj;
                try {
                    try {
                        pm.h3(new bb7((Object) u85Var, r11.c, u85Var.a, u85Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        u85Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            n59 n59Var = this.b;
            if (n59Var.b != 1) {
                throw new y7g(1, "The current state of the WebSocket is not CREATED.");
            }
            n59Var.b = 2;
        }
        this.d.h();
        try {
            cra craVar = this.a;
            try {
                craVar.a();
                h(craVar.g);
                ArrayList arrayList = this.l;
                cc8 cc8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z7g z7gVar = (z7g) obj;
                        if (z7gVar instanceof cc8) {
                            cc8Var = (cc8) z7gVar;
                            break;
                        }
                    }
                }
                this.u = cc8Var;
                this.b.b = 3;
                this.d.h();
                i();
            } catch (y7g e) {
                Socket socket = craVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (y7g e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            this.b.b = 5;
            this.d.h();
            throw e2;
        }
    }

    public final void c() {
        synchronized (this.b) {
            int F = qp8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                n59 n59Var = this.b;
                n59Var.b = 4;
                if (n59Var.c == 1) {
                    n59Var.c = 3;
                }
                g(b8g.a(1000, null));
                this.d.h();
                j();
                return;
            }
            at2 at2Var = new at2("FinishThread", this, i, b);
            gk4 gk4Var = at2Var.a.d;
            if (gk4Var != null) {
                ArrayList arrayList = (ArrayList) gk4Var.v();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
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
            at2Var.start();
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
        this.d.h();
        gk4 gk4Var = this.d;
        b8g b8gVar = this.s;
        b8g b8gVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) gk4Var.v();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.a((x7g) gk4Var.c, b8gVar, b8gVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                u85Var.getClass();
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
        nj8 nj8Var = this.e;
        synchronized (nj8Var) {
        }
        nj8Var.e();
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

    public final void g(b8g b8gVar) {
        if (b8gVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    pcg pcgVar = this.k;
                    if (pcgVar == null) {
                        return;
                    }
                    pcgVar.e(b8gVar);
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
        z7g z7gVar;
        z7g z7gVar2;
        String str;
        try {
            byte b = 1;
            rm6 rm6Var = new rm6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                c8g c8gVar = new c8g(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                vj7.a.nextBytes(bArr);
                String a = nd1.a(bArr);
                sca scaVar = this.c;
                scaVar.e = a;
                String o = zo6.o("GET ", (String) scaVar.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) scaVar.c});
                arrayList.add(sca.h);
                arrayList.add(sca.n);
                arrayList.add(sca.r);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) scaVar.e});
                String str2 = (String) scaVar.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + nd1.a(vj7.a(str2))});
                }
                StringBuilder l = c50.l(o, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.v();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    u85 u85Var = (u85) obj2;
                    try {
                        try {
                            u85Var.getClass();
                        } catch (Throwable unused) {
                            u85Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    c8gVar.write(vj7.a(sb));
                    c8gVar.flush();
                    lh3 lh3Var = new lh3((Object) this, (byte) 11);
                    try {
                        String b2 = vj7.b(rm6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new y7g(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            am5 am5Var = new am5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = vj7.b(rm6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            lh3.C0(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new y7g(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                lh3.C0(sb2.toString(), treeMap);
                            }
                            if (am5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        rm6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new vz7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + am5Var, am5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new vz7(10, "The opening handshake response does not contain 'Upgrade' header.", am5Var);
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
                                            throw new vz7(12, "The opening handshake response does not contain 'Connection' header.", am5Var);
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
                                                        throw new vz7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", am5Var);
                                                    }
                                                    try {
                                                        if (!nd1.a(MessageDigest.getInstance("SHA-1").digest(vj7.a(of4.r(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new vz7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", am5Var);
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
                                                                        if (xci.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                cc8 cc8Var = new cc8(str4);
                                                                                cc8Var.c = 32768;
                                                                                z7gVar2 = cc8Var;
                                                                            } else {
                                                                                z7gVar2 = new z7g(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (xci.a(str5)) {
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
                                                                                        if (str == null || xci.a(str)) {
                                                                                            if (!xci.a(str5)) {
                                                                                                qf6.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !xci.a(str)) {
                                                                                                qf6.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            z7gVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            z7gVar = z7gVar2;
                                                                            if (z7gVar != null) {
                                                                                throw new vz7(16, c50.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), am5Var);
                                                                            }
                                                                            String str6 = z7gVar.a;
                                                                            sca scaVar2 = ((x7g) lh3Var.b).c;
                                                                            if (str6 == null) {
                                                                                scaVar2.getClass();
                                                                            }
                                                                            throw new vz7(17, c50.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), am5Var);
                                                                        }
                                                                    }
                                                                }
                                                                z7gVar = null;
                                                                if (z7gVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        z7g z7gVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            z7g z7gVar4 = (z7g) obj3;
                                                            if (z7gVar4 instanceof cc8) {
                                                                if (z7gVar3 != null) {
                                                                    throw new vz7(18, c50.j("'", z7gVar3.a, "' extension and '", z7gVar4.a, "' extension conflict with each other."), am5Var);
                                                                }
                                                                z7gVar3 = z7gVar4;
                                                            }
                                                        }
                                                        ((x7g) lh3Var.b).l = arrayList3;
                                                    }
                                                    lh3Var.F0(am5Var, treeMap);
                                                    this.h = rm6Var;
                                                    this.i = c8gVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new vz7(13, "'Upgrade' was not found in 'Connection' header.", am5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new vz7(11, "'websocket' was not found in 'Upgrade' header.", am5Var);
                        } catch (Exception unused6) {
                            throw new y7g(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new y7g(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new y7g(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new y7g(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new y7g(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        v99 v99Var = new v99(this);
        pcg pcgVar = new pcg(this);
        synchronized (this.g) {
            this.j = v99Var;
            this.k = pcgVar;
        }
        gk4 gk4Var = v99Var.a.d;
        int i = 0;
        if (gk4Var != null) {
            ArrayList arrayList = (ArrayList) gk4Var.v();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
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
        gk4 gk4Var2 = pcgVar.a.d;
        if (gk4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) gk4Var2.v();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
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
        }
        v99Var.start();
        pcgVar.start();
    }

    public final void j() {
        v99 v99Var;
        pcg pcgVar;
        synchronized (this.g) {
            v99Var = this.j;
            pcgVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (v99Var != null) {
            v99Var.h();
        }
        if (pcgVar != null) {
            pcgVar.f();
        }
    }
}
