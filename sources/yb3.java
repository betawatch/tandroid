// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yb3 implements p83 {
    public final Context a;
    public final ArrayList b;
    public final p83 c;
    public zb4 d;
    public ly e;
    public zw2 f;
    public p83 h;
    public nbc n;
    public i83 r;
    public m59 s;
    public p83 w;

    public yb3(Context context, p83 p83Var) {
        this.a = context.getApplicationContext();
        p83Var.getClass();
        this.c = p83Var;
        this.b = new ArrayList();
    }

    public static void f(p83 p83Var, w5c w5cVar) {
        if (p83Var != null) {
            p83Var.addTransferListener(w5cVar);
        }
    }

    public final void a(p83 p83Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            p83Var.addTransferListener((w5c) arrayList.get(i));
            i++;
        }
    }

    @Override // p83
    public final void addTransferListener(w5c w5cVar) {
        w5cVar.getClass();
        this.c.addTransferListener(w5cVar);
        this.b.add(w5cVar);
        f(this.d, w5cVar);
        f(this.e, w5cVar);
        f(this.f, w5cVar);
        f(this.h, w5cVar);
        f(this.n, w5cVar);
        f(this.r, w5cVar);
        f(this.s, w5cVar);
    }

    @Override // p83
    public final void close() {
        p83 p83Var = this.w;
        if (p83Var != null) {
            try {
                p83Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // p83
    public final Map getResponseHeaders() {
        p83 p83Var = this.w;
        return p83Var == null ? Collections.EMPTY_MAP : p83Var.getResponseHeaders();
    }

    @Override // p83
    public final Uri getUri() {
        p83 p83Var = this.w;
        if (p83Var == null) {
            return null;
        }
        return p83Var.getUri();
    }

    @Override // p83
    public final long open(v83 v83Var) {
        p83 p83Var;
        kze.p(this.w == null);
        Uri uri = v83Var.a;
        String scheme = uri.getScheme();
        String str = ifc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    zb4 zb4Var = new zb4(false);
                    this.d = zb4Var;
                    a(zb4Var);
                }
                p83Var = this.d;
                this.w = p83Var;
            } else {
                if (this.e == null) {
                    ly lyVar = new ly(context);
                    this.e = lyVar;
                    a(lyVar);
                }
                p83Var = this.e;
                this.w = p83Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                ly lyVar2 = new ly(context);
                this.e = lyVar2;
                a(lyVar2);
            }
            p83Var = this.e;
            this.w = p83Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                zw2 zw2Var = new zw2(context);
                this.f = zw2Var;
                a(zw2Var);
            }
            p83Var = this.f;
            this.w = p83Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            p83 p83Var2 = this.c;
            if (equals) {
                p83Var = this.h;
                if (p83Var == null) {
                    try {
                        p83 p83Var3 = (p83) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = p83Var3;
                        a(p83Var3);
                    } catch (ClassNotFoundException unused) {
                        rid.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        okb.h("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    p83 p83Var4 = this.h;
                    if (p83Var4 == null) {
                        this.h = p83Var2;
                    } else {
                        p83Var2 = p83Var4;
                    }
                    p83Var = p83Var2;
                }
                this.w = p83Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    nbc nbcVar = new nbc();
                    this.n = nbcVar;
                    a(nbcVar);
                }
                p83Var = this.n;
                this.w = p83Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    i83 i83Var = new i83(false);
                    this.r = i83Var;
                    a(i83Var);
                }
                p83Var = this.r;
                this.w = p83Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    m59 m59Var = new m59(context);
                    this.s = m59Var;
                    a(m59Var);
                }
                p83Var = this.s;
                this.w = p83Var;
            } else {
                this.w = p83Var2;
                p83Var = p83Var2;
            }
        }
        return p83Var.open(v83Var);
    }

    @Override // h83
    public final int read(byte[] bArr, int i, int i2) {
        p83 p83Var = this.w;
        p83Var.getClass();
        return p83Var.read(bArr, i, i2);
    }
}
