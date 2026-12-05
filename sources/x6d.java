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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x6d {
    public final dva a;
    public final e79 b;
    public final ofa c;
    public final bl4 d;
    public final rk8 e;
    public final rk8 f;
    public bn6 h;
    public c7d i;
    public tb9 j;
    public tbd k;
    public ArrayList l;
    public boolean m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public b7d s;
    public b7d t;
    public bd8 u;
    public final Object g = new Object();
    public final Object n = new Object();

    public x6d(boolean z, String str, String str2, String str3, dva dvaVar) {
        this.a = dvaVar;
        e79 e79Var = new e79((byte) 6);
        e79Var.c = 1;
        e79Var.b = 1;
        this.b = e79Var;
        ofa ofaVar = new ofa();
        ofaVar.a = str;
        ofaVar.b = str2;
        ofaVar.c = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
        this.c = ofaVar;
        bl4 bl4Var = new bl4();
        bl4Var.c = new ArrayList();
        bl4Var.a = true;
        bl4Var.b = this;
        this.d = bl4Var;
        byte b = 16;
        this.e = new rk8(this, "PingSender", new tj5(b));
        this.f = new rk8(this, "PongSender", new tj5(b));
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
                u75 u75Var = (u75) obj;
                try {
                    try {
                        pl.e3(new fc7((Object) u75Var, r11.b, u75Var.a, u75Var.b, (byte) 5));
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
            e79 e79Var = this.b;
            if (e79Var.b != 1) {
                throw new y6d(1, "The current state of the WebSocket is not CREATED.");
            }
            e79Var.b = 2;
        }
        this.d.f();
        try {
            dva dvaVar = this.a;
            try {
                dvaVar.a();
                h(dvaVar.g);
                ArrayList arrayList = this.l;
                bd8 bd8Var = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        z6d z6dVar = (z6d) obj;
                        if (z6dVar instanceof bd8) {
                            bd8Var = (bd8) z6dVar;
                            break;
                        }
                    }
                }
                this.u = bd8Var;
                this.b.b = 3;
                this.d.f();
                i();
            } catch (y6d e) {
                Socket socket = dvaVar.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
        } catch (y6d e2) {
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
            int F = xq8.F(this.b.b);
            byte b = 1;
            int i = 4;
            if (F != 0) {
                if (F != 2) {
                    return;
                }
                e79 e79Var = this.b;
                e79Var.b = 4;
                if (e79Var.c == 1) {
                    e79Var.c = 3;
                }
                g(b7d.a(1000, null));
                this.d.f();
                j();
                return;
            }
            mu2 mu2Var = new mu2("FinishThread", this, i, b);
            bl4 bl4Var = mu2Var.a.d;
            if (bl4Var != null) {
                ArrayList arrayList = (ArrayList) bl4Var.u();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    u75 u75Var = (u75) obj;
                    try {
                        try {
                            u75Var.getClass();
                        } catch (Throwable unused) {
                            u75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
            mu2Var.start();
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
        bl4 bl4Var = this.d;
        b7d b7dVar = this.s;
        b7d b7dVar2 = this.t;
        int i = 0;
        boolean z = this.b.c == 2;
        ArrayList arrayList = (ArrayList) bl4Var.u();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u75 u75Var = (u75) obj;
            try {
                try {
                    u75Var.a((x6d) bl4Var.b, b7dVar, b7dVar2, z);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                u75Var.getClass();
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
        rk8 rk8Var = this.e;
        synchronized (rk8Var) {
        }
        rk8Var.e();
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

    public final void g(b7d b7dVar) {
        if (b7dVar != null) {
            synchronized (this.b) {
                int i = this.b.b;
                if (i == 3 || i == 4) {
                    tbd tbdVar = this.k;
                    if (tbdVar == null) {
                        return;
                    }
                    tbdVar.e(b7dVar);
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
        z6d z6dVar;
        z6d z6dVar2;
        String str;
        try {
            byte b = 1;
            bn6 bn6Var = new bn6(new BufferedInputStream(socket.getInputStream()), b);
            try {
                c7d c7dVar = new c7d(new BufferedOutputStream(socket.getOutputStream()));
                byte[] bArr = new byte[16];
                yk7.a.nextBytes(bArr);
                String a = d41.a(bArr);
                ofa ofaVar = this.c;
                ofaVar.d = a;
                String o = wx6.o("GET ", (String) ofaVar.c, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) ofaVar.b});
                arrayList.add(ofa.f);
                arrayList.add(ofa.h);
                arrayList.add(ofa.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) ofaVar.d});
                String str2 = (String) ofaVar.a;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + d41.a(yk7.a(str2))});
                }
                StringBuilder l = a10.l(o, "\r\n");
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
                    u75 u75Var = (u75) obj2;
                    try {
                        try {
                            u75Var.getClass();
                        } catch (Throwable unused) {
                            u75Var.getClass();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    c7dVar.write(yk7.a(sb));
                    c7dVar.flush();
                    ap3 ap3Var = new ap3(this);
                    try {
                        String b2 = yk7.b(bn6Var);
                        if (b2 == null || b2.length() == 0) {
                            throw new y6d(6, "The status line of the opening handshake response is empty.");
                        }
                        try {
                            sm5 sm5Var = new sm5(b2, (byte) 2);
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                try {
                                    String b3 = yk7.b(bn6Var);
                                    if (b3 == null || b3.length() == 0) {
                                        break;
                                    }
                                    char charAt = b3.charAt(0);
                                    if (charAt != ' ' && charAt != '\t') {
                                        if (sb2 != null) {
                                            ap3.R(sb2.toString(), treeMap);
                                        }
                                        sb2 = new StringBuilder(b3);
                                    } else if (sb2 != null) {
                                        sb2.append(b3.replaceAll("^[ \t]+", " "));
                                    }
                                } catch (IOException e) {
                                    throw new y6d(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                            }
                            if (sb2 != null) {
                                ap3.R(sb2.toString(), treeMap);
                            }
                            if (sm5Var.b != 101) {
                                try {
                                    i = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused3) {
                                    i = -1;
                                }
                                if (i > 0) {
                                    try {
                                        bn6Var.b(i, new byte[i]);
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw new zz7(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + sm5Var, sm5Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new zz7(10, "The opening handshake response does not contain 'Upgrade' header.", sm5Var);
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
                                            throw new zz7(12, "The opening handshake response does not contain 'Connection' header.", sm5Var);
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
                                                        throw new zz7(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", sm5Var);
                                                    }
                                                    try {
                                                        if (!d41.a(MessageDigest.getInstance("SHA-1").digest(yk7.a(tg4.p(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")))).equals((String) list3.get(0))) {
                                                            throw new zz7(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", sm5Var);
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
                                                                        if (w8f.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                bd8 bd8Var = new bd8(str4);
                                                                                bd8Var.c = 32768;
                                                                                z6dVar2 = bd8Var;
                                                                            } else {
                                                                                z6dVar2 = new z6d(str4);
                                                                            }
                                                                            int i7 = b;
                                                                            while (i7 < split4.length) {
                                                                                String[] split5 = split4[i7].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (w8f.a(str5)) {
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
                                                                                        if (str == null || w8f.a(str)) {
                                                                                            if (!w8f.a(str5)) {
                                                                                                zf6.i("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !w8f.a(str)) {
                                                                                                zf6.i("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            z6dVar2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i7++;
                                                                                b = 1;
                                                                            }
                                                                            z6dVar = z6dVar2;
                                                                            if (z6dVar != null) {
                                                                                throw new zz7(16, a10.i("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), sm5Var);
                                                                            }
                                                                            String str6 = z6dVar.a;
                                                                            ofa ofaVar2 = ((x6d) ap3Var.a).c;
                                                                            if (str6 == null) {
                                                                                ofaVar2.getClass();
                                                                            }
                                                                            throw new zz7(17, a10.i("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), sm5Var);
                                                                        }
                                                                    }
                                                                }
                                                                z6dVar = null;
                                                                if (z6dVar != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        z6d z6dVar3 = null;
                                                        while (i2 < size3) {
                                                            Object obj3 = arrayList3.get(i2);
                                                            i2++;
                                                            z6d z6dVar4 = (z6d) obj3;
                                                            if (z6dVar4 instanceof bd8) {
                                                                if (z6dVar3 != null) {
                                                                    throw new zz7(18, a10.j("'", z6dVar3.a, "' extension and '", z6dVar4.a, "' extension conflict with each other."), sm5Var);
                                                                }
                                                                z6dVar3 = z6dVar4;
                                                            }
                                                        }
                                                        ((x6d) ap3Var.a).l = arrayList3;
                                                    }
                                                    ap3Var.d0(sm5Var, treeMap);
                                                    this.h = bn6Var;
                                                    this.i = c7dVar;
                                                    return treeMap;
                                                }
                                                i6++;
                                                b = 1;
                                            }
                                        }
                                        throw new zz7(13, "'Upgrade' was not found in 'Connection' header.", sm5Var);
                                    }
                                    i5++;
                                    b = 1;
                                }
                            }
                            throw new zz7(11, "'websocket' was not found in 'Upgrade' header.", sm5Var);
                        } catch (Exception unused6) {
                            throw new y6d(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b2));
                        }
                    } catch (IOException e2) {
                        throw new y6d(5, "Failed to read an opening handshake response from the server: " + e2.getMessage(), e2);
                    }
                } catch (IOException e3) {
                    throw new y6d(4, "Failed to send an opening handshake request to the server: " + e3.getMessage(), e3);
                }
            } catch (IOException e4) {
                throw new y6d(3, "Failed to get the output stream from the raw socket: " + e4.getMessage(), e4);
            }
        } catch (IOException e5) {
            throw new y6d(2, "Failed to get the input stream of the raw socket: " + e5.getMessage(), e5);
        }
    }

    public final void i() {
        tb9 tb9Var = new tb9(this);
        tbd tbdVar = new tbd(this);
        synchronized (this.g) {
            this.j = tb9Var;
            this.k = tbdVar;
        }
        bl4 bl4Var = tb9Var.a.d;
        int i = 0;
        if (bl4Var != null) {
            ArrayList arrayList = (ArrayList) bl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u75 u75Var = (u75) obj;
                try {
                    try {
                        u75Var.getClass();
                    } catch (Throwable unused) {
                        u75Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        bl4 bl4Var2 = tbdVar.a.d;
        if (bl4Var2 != null) {
            ArrayList arrayList2 = (ArrayList) bl4Var2.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                u75 u75Var2 = (u75) obj2;
                try {
                    try {
                        u75Var2.getClass();
                    } catch (Throwable unused3) {
                        u75Var2.getClass();
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        tb9Var.start();
        tbdVar.start();
    }

    public final void j() {
        tb9 tb9Var;
        tbd tbdVar;
        synchronized (this.g) {
            tb9Var = this.j;
            tbdVar = this.k;
            this.j = null;
            this.k = null;
        }
        if (tb9Var != null) {
            tb9Var.h();
        }
        if (tbdVar != null) {
            tbdVar.f();
        }
    }
}
