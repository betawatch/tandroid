// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zc3 implements h93 {
    public final Context a;
    public final ArrayList b;
    public final h93 c;
    public of4 d;
    public ty e;
    public px2 f;
    public h93 h;
    public m3f n;
    public a93 r;
    public mb9 s;
    public h93 w;

    public zc3(Context context, h93 h93Var) {
        this.a = context.getApplicationContext();
        h93Var.getClass();
        this.c = h93Var;
        this.b = new ArrayList();
    }

    public static void b(h93 h93Var, yxe yxeVar) {
        if (h93Var != null) {
            h93Var.addTransferListener(yxeVar);
        }
    }

    public final void a(h93 h93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            h93Var.addTransferListener((yxe) arrayList.get(i));
            i++;
        }
    }

    @Override // h93
    public final void addTransferListener(yxe yxeVar) {
        yxeVar.getClass();
        this.c.addTransferListener(yxeVar);
        this.b.add(yxeVar);
        b(this.d, yxeVar);
        b(this.e, yxeVar);
        b(this.f, yxeVar);
        b(this.h, yxeVar);
        b(this.n, yxeVar);
        b(this.r, yxeVar);
        b(this.s, yxeVar);
    }

    @Override // h93
    public final void close() {
        h93 h93Var = this.w;
        if (h93Var != null) {
            try {
                h93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // h93
    public final Map getResponseHeaders() {
        h93 h93Var = this.w;
        return h93Var == null ? Collections.EMPTY_MAP : h93Var.getResponseHeaders();
    }

    @Override // h93
    public final Uri getUri() {
        h93 h93Var = this.w;
        if (h93Var == null) {
            return null;
        }
        return h93Var.getUri();
    }

    @Override // h93
    public final long open(n93 n93Var) {
        h93 h93Var;
        evh.q(this.w == null);
        Uri uri = n93Var.a;
        String scheme = uri.getScheme();
        String str = t7f.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    of4 of4Var = new of4(false);
                    this.d = of4Var;
                    a(of4Var);
                }
                h93Var = this.d;
                this.w = h93Var;
            } else {
                if (this.e == null) {
                    ty tyVar = new ty(context);
                    this.e = tyVar;
                    a(tyVar);
                }
                h93Var = this.e;
                this.w = h93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                ty tyVar2 = new ty(context);
                this.e = tyVar2;
                a(tyVar2);
            }
            h93Var = this.e;
            this.w = h93Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                px2 px2Var = new px2(context);
                this.f = px2Var;
                a(px2Var);
            }
            h93Var = this.f;
            this.w = h93Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            h93 h93Var2 = this.c;
            if (equals) {
                h93Var = this.h;
                if (h93Var == null) {
                    try {
                        h93 h93Var3 = (h93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = h93Var3;
                        a(h93Var3);
                    } catch (ClassNotFoundException unused) {
                        cdg.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        wte.i("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    h93 h93Var4 = this.h;
                    if (h93Var4 == null) {
                        this.h = h93Var2;
                    } else {
                        h93Var2 = h93Var4;
                    }
                    h93Var = h93Var2;
                }
                this.w = h93Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    m3f m3fVar = new m3f();
                    this.n = m3fVar;
                    a(m3fVar);
                }
                h93Var = this.n;
                this.w = h93Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    a93 a93Var = new a93(false);
                    this.r = a93Var;
                    a(a93Var);
                }
                h93Var = this.r;
                this.w = h93Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    mb9 mb9Var = new mb9(context);
                    this.s = mb9Var;
                    a(mb9Var);
                }
                h93Var = this.s;
                this.w = h93Var;
            } else {
                this.w = h93Var2;
                h93Var = h93Var2;
            }
        }
        return h93Var.open(n93Var);
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        h93 h93Var = this.w;
        h93Var.getClass();
        return h93Var.read(bArr, i, i2);
    }
}
