// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wb3 implements n83 {
    public final Context a;
    public final ArrayList b;
    public final n83 c;
    public tc4 d;
    public jx e;
    public xw2 f;
    public n83 h;
    public qdc n;
    public g83 r;
    public p79 s;
    public n83 w;

    public wb3(Context context, n83 n83Var) {
        this.a = context.getApplicationContext();
        n83Var.getClass();
        this.c = n83Var;
        this.b = new ArrayList();
    }

    public static void f(n83 n83Var, a8c a8cVar) {
        if (n83Var != null) {
            n83Var.addTransferListener(a8cVar);
        }
    }

    public final void a(n83 n83Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            n83Var.addTransferListener((a8c) arrayList.get(i));
            i++;
        }
    }

    @Override // n83
    public final void addTransferListener(a8c a8cVar) {
        a8cVar.getClass();
        this.c.addTransferListener(a8cVar);
        this.b.add(a8cVar);
        f(this.d, a8cVar);
        f(this.e, a8cVar);
        f(this.f, a8cVar);
        f(this.h, a8cVar);
        f(this.n, a8cVar);
        f(this.r, a8cVar);
        f(this.s, a8cVar);
    }

    @Override // n83
    public final void close() {
        n83 n83Var = this.w;
        if (n83Var != null) {
            try {
                n83Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // n83
    public final Map getResponseHeaders() {
        n83 n83Var = this.w;
        return n83Var == null ? Collections.EMPTY_MAP : n83Var.getResponseHeaders();
    }

    @Override // n83
    public final Uri getUri() {
        n83 n83Var = this.w;
        if (n83Var == null) {
            return null;
        }
        return n83Var.getUri();
    }

    @Override // n83
    public final long open(t83 t83Var) {
        n83 n83Var;
        y1f.p(this.w == null);
        Uri uri = t83Var.a;
        String scheme = uri.getScheme();
        String str = mhc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    tc4 tc4Var = new tc4(false);
                    this.d = tc4Var;
                    a(tc4Var);
                }
                n83Var = this.d;
                this.w = n83Var;
            } else {
                if (this.e == null) {
                    jx jxVar = new jx(context);
                    this.e = jxVar;
                    a(jxVar);
                }
                n83Var = this.e;
                this.w = n83Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                jx jxVar2 = new jx(context);
                this.e = jxVar2;
                a(jxVar2);
            }
            n83Var = this.e;
            this.w = n83Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                xw2 xw2Var = new xw2(context);
                this.f = xw2Var;
                a(xw2Var);
            }
            n83Var = this.f;
            this.w = n83Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            n83 n83Var2 = this.c;
            if (equals) {
                n83Var = this.h;
                if (n83Var == null) {
                    try {
                        n83 n83Var3 = (n83) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = n83Var3;
                        a(n83Var3);
                    } catch (ClassNotFoundException unused) {
                        bld.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        nic.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    n83 n83Var4 = this.h;
                    if (n83Var4 == null) {
                        this.h = n83Var2;
                    } else {
                        n83Var2 = n83Var4;
                    }
                    n83Var = n83Var2;
                }
                this.w = n83Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    qdc qdcVar = new qdc();
                    this.n = qdcVar;
                    a(qdcVar);
                }
                n83Var = this.n;
                this.w = n83Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    g83 g83Var = new g83(false);
                    this.r = g83Var;
                    a(g83Var);
                }
                n83Var = this.r;
                this.w = n83Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    p79 p79Var = new p79(context);
                    this.s = p79Var;
                    a(p79Var);
                }
                n83Var = this.s;
                this.w = n83Var;
            } else {
                this.w = n83Var2;
                n83Var = n83Var2;
            }
        }
        return n83Var.open(t83Var);
    }

    @Override // f83
    public final int read(byte[] bArr, int i, int i2) {
        n83 n83Var = this.w;
        n83Var.getClass();
        return n83Var.read(bArr, i, i2);
    }
}
