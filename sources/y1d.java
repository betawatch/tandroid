// default package

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y1d {
    public final tqa a;
    public final b39 b;
    public final nba c;
    public final bj4 d;
    public final pg8 e;
    public final pg8 f;
    public pk6 h;
    public d2d i;
    public r79 j;
    public w6d k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public c2d s;
    public c2d t;
    public c98 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public y1d(boolean z, String str, String str2, String str3, tqa tqaVar) {
        this.a = tqaVar;
        b39 b39Var = new b39((byte) 6);
        b39Var.c = 1;
        b39Var.b = 1;
        this.b = b39Var;
        nba nbaVar = new nba();
        nbaVar.a = str;
        nbaVar.b = str2;
        nbaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = nbaVar;
        bj4 bj4Var = new bj4();
        bj4Var.c = new ArrayList();
        bj4Var.a = true;
        bj4Var.b = this;
        this.d = bj4Var;
        byte b = 16;
        this.e = new pg8(this, "PingSender", new jh5(b));
        this.f = new pg8(this, "PongSender", new jh5(b));
    }

    public final void a() {
        synchronized (this.n) {
            if (this.m) {
                return;
            }
            this.m = true;
            ArrayList arrayList = (ArrayList) this.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l55 l55Var = (l55) obj;
                try {
                    try {
                        hm.c3(new u97((Object) l55Var, r11.b, l55Var.a, l55Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        l55Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            b39 b39Var = this.b;
            if (b39Var.b != 1) {
                throw new z1d(1, "The current state of the WebSocket is not CREATED.");
            }
            b39Var.b = 2;
        }
        this.d.e();
        try {
            tqa tqaVar = this.a;
            try {
                tqaVar.a();
                h(tqaVar.g);
                ArrayList arrayList = this.l;
                c98 c98Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        a2d a2dVar = (a2d) obj;
                        if (a2dVar instanceof c98) {
                            c98Var = (c98) a2dVar;
                            break;
                        }
                    }
                }
                this.u = c98Var;
                this.b.b = 3;
                this.d.e();
                i();
            } catch (z1d e) {
                Socket socket = tqaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (z1d e2) {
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
            int F = um8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                b39 b39Var = this.b;
                b39Var.b = 4;
                if (b39Var.c == 1) {
                    b39Var.c = 3;
                }
                g(c2d.a(1000, null));
                this.d.e();
                j();
                return;
            }
            wt2 wt2Var = new wt2("FinishThread", this, i, b);
            bj4 bj4Var = wt2Var.a.d;
            if (bj4Var != null) {
                ArrayList arrayList = (ArrayList) bj4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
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
            }
            wt2Var.start();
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
        bj4 bj4Var = this.d;
        c2d c2dVar = this.s;
        c2d c2dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) bj4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l55 l55Var = (l55) obj;
            try {
                try {
                    l55Var.a((y1d) bj4Var.b, c2dVar, c2dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                l55Var.getClass();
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
        pg8 pg8Var = this.e;
        synchronized (pg8Var) {
        }
        pg8Var.e();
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

    public final void g(c2d c2dVar) {
        if (c2dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    w6d w6dVar = this.k;
                    if (w6dVar == null) {
                        return;
                    }
                    w6dVar.e(c2dVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0315  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) {
        int i;
        a2d a2dVar;
        a2d a2dVar2;
        String str;
        try {
            byte b = 1;
            pk6 pk6Var = new pk6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                d2d d2dVar = new d2d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                li7.a.nextBytes(bArr);
                String a = e41.a(bArr);
                nba nbaVar = this.c;
                nbaVar.d = a;
                String y = te4.y("GET ", (String) nbaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) nbaVar.b});
                arrayList.add(nba.f);
                arrayList.add(nba.h);
                arrayList.add(nba.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) nbaVar.d});
                String str2 = (String) nbaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + e41.a(li7.a(str2))});
                }
                StringBuilder l = b10.l(y, "\r\n");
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
                ArrayList arrayList2 = (ArrayList) this.d.u();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    l55 l55Var = (l55) obj2;
                    try {
                        try {
                            l55Var.getClass();
                        } catch (Throwable unused) {
                            l55Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    d2dVar.write(li7.a(sb));
                    d2dVar.flush();
                    a54 a54Var = new a54((Object) this, (byte) 9);
                    try {
                        String b2 = li7.b(pk6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new z1d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            jk5 jk5Var = new jk5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = li7.b(pk6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            a54.T(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new z1d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                a54.T(sb2.toString(), treeMap);
                            }
                            if (jk5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        pk6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new yv7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + jk5Var, jk5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new yv7(10, "The opening handshake response does not contain 'Upgrade' header.", jk5Var);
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
                                            throw new yv7(12, "The opening handshake response does not contain 'Connection' header.", jk5Var);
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
                                                        throw new yv7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", jk5Var);
                                                    }
                                                    try {
                                                        if (!e41.a(MessageDigest.getInstance("SHA-1").digest(li7.a(te4.o(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new yv7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", jk5Var);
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
                                                                        if (r3f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                c98 c98Var = new c98(str4);
                                                                                c98Var.c = 32768;
                                                                                a2dVar2 = c98Var;
                                                                            } else {
                                                                                a2dVar2 = new a2d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (r3f.a(str5)) {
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
                                                                                        if (str == null || r3f.a(str)) {
                                                                                            if (!r3f.a(str5)) {
                                                                                                no5.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !r3f.a(str)) {
                                                                                                no5.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            a2dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            a2dVar = a2dVar2;
                                                                            if (a2dVar != null) {
                                                                                throw new yv7(16, b10.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), jk5Var);
                                                                            }
                                                                            String str6 = a2dVar.a;
                                                                            nba nbaVar2 = ((y1d) a54Var.b).c;
                                                                            if (str6 == null) {
                                                                                nbaVar2.getClass();
                                                                            }
                                                                            throw new yv7(17, b10.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), jk5Var);
                                                                        }
                                                                    }
                                                                }
                                                                a2dVar = null;
                                                                if (a2dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        a2d a2dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            a2d a2dVar4 = (a2d) obj3;
                                                            if (a2dVar4 instanceof c98) {
                                                                if (a2dVar3 != null) {
                                                                    throw new yv7(18, b10.j("'", a2dVar3.a, "' extension and '", a2dVar4.a, "' extension conflict with each other."), jk5Var);
                                                                }
                                                                a2dVar3 = a2dVar4;
                                                            }
                                                        }
                                                        ((y1d) a54Var.b).l = arrayList3;
                                                    }
                                                    a54Var.b0(jk5Var, treeMap);
                                                    this.h = pk6Var;
                                                    this.i = d2dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new yv7(13, "'Upgrade' was not found in 'Connection' header.", jk5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new yv7(11, "'websocket' was not found in 'Upgrade' header.", jk5Var);
                        } catch (Exception unused6) {
                            throw new z1d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new z1d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new z1d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new z1d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new z1d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        r79 r79Var = new r79(this);
        w6d w6dVar = new w6d(this);
        synchronized (this.g) {
            this.j = r79Var;
            this.k = w6dVar;
        }
        bj4 bj4Var = r79Var.a.d;
        int i = 0;
        if (bj4Var != null) {
            ArrayList arrayList = (ArrayList) bj4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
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
        }
        bj4 bj4Var2 = w6dVar.a.d;
        if (bj4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) bj4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                l55 l55Var2 = (l55) obj2;
                try {
                    try {
                        l55Var2.getClass();
                    } catch (Throwable unused3) {
                        l55Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        r79Var.start();
        w6dVar.start();
    }

    public final void j() {
        r79 r79Var;
        w6d w6dVar;
        synchronized (this.g) {
            r79Var = this.j;
            w6dVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (r79Var != null) {
            r79Var.h();
        }
        if (w6dVar != null) {
            w6dVar.f();
        }
    }
}
