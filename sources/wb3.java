// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wb3 implements n83 {
    public final Context a;
    public final ArrayList b;
    public final n83 c;
    public uc4 d;
    public jx e;
    public xw2 f;
    public n83 h;
    public odc n;
    public g83 r;
    public n79 s;
    public n83 w;

    public wb3(Context context, n83 n83Var) {
        this.a = context.getApplicationContext();
        n83Var.getClass();
        this.c = n83Var;
        this.b = new ArrayList();
    }

    public static void f(n83 n83Var, y7c y7cVar) {
        if (n83Var != null) {
            n83Var.addTransferListener(y7cVar);
        }
    }

    public final void a(n83 n83Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            n83Var.addTransferListener((y7c) arrayList.get(i));
            i++;
        }
    }

    @Override // n83
    public final void addTransferListener(y7c y7cVar) {
        y7cVar.getClass();
        this.c.addTransferListener(y7cVar);
        this.b.add(y7cVar);
        f(this.d, y7cVar);
        f(this.e, y7cVar);
        f(this.f, y7cVar);
        f(this.h, y7cVar);
        f(this.n, y7cVar);
        f(this.r, y7cVar);
        f(this.s, y7cVar);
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
        x1f.p(this.w == null);
        Uri uri = t83Var.a;
        String scheme = uri.getScheme();
        String str = jhc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    uc4 uc4Var = new uc4(false);
                    this.d = uc4Var;
                    a(uc4Var);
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
                        ald.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        kic.g("Error instantiating RTMP extension", e);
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
                    odc odcVar = new odc();
                    this.n = odcVar;
                    a(odcVar);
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
                    n79 n79Var = new n79(context);
                    this.s = n79Var;
                    a(n79Var);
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
