// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vf3 implements dc3 {
    public final Context a;
    public final ArrayList b;
    public final dc3 c;
    public fj4 d;
    public iz e;
    public i03 f;
    public dc3 h;
    public ibe n;
    public wb3 r;
    public nj9 s;
    public dc3 w;

    public vf3(Context context, dc3 dc3Var) {
        this.a = context.getApplicationContext();
        dc3Var.getClass();
        this.c = dc3Var;
        this.b = new ArrayList();
    }

    public static void c(dc3 dc3Var, k5e k5eVar) {
        if (dc3Var != null) {
            dc3Var.addTransferListener(k5eVar);
        }
    }

    public final void a(dc3 dc3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            dc3Var.addTransferListener((k5e) arrayList.get(i));
            i++;
        }
    }

    @Override // dc3
    public final void addTransferListener(k5e k5eVar) {
        k5eVar.getClass();
        this.c.addTransferListener(k5eVar);
        this.b.add(k5eVar);
        c(this.d, k5eVar);
        c(this.e, k5eVar);
        c(this.f, k5eVar);
        c(this.h, k5eVar);
        c(this.n, k5eVar);
        c(this.r, k5eVar);
        c(this.s, k5eVar);
    }

    @Override // dc3
    public final void close() {
        dc3 dc3Var = this.w;
        if (dc3Var != null) {
            try {
                dc3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // dc3
    public final Map getResponseHeaders() {
        dc3 dc3Var = this.w;
        return dc3Var == null ? Collections.EMPTY_MAP : dc3Var.getResponseHeaders();
    }

    @Override // dc3
    public final Uri getUri() {
        dc3 dc3Var = this.w;
        if (dc3Var == null) {
            return null;
        }
        return dc3Var.getUri();
    }

    @Override // dc3
    public final long open(jc3 jc3Var) {
        dc3 dc3Var;
        v2h.q(this.w == null);
        Uri uri = jc3Var.a;
        String scheme = uri.getScheme();
        String str = ufe.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    fj4 fj4Var = new fj4(false);
                    this.d = fj4Var;
                    a(fj4Var);
                }
                dc3Var = this.d;
                this.w = dc3Var;
            } else {
                if (this.e == null) {
                    iz izVar = new iz(context);
                    this.e = izVar;
                    a(izVar);
                }
                dc3Var = this.e;
                this.w = dc3Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                iz izVar2 = new iz(context);
                this.e = izVar2;
                a(izVar2);
            }
            dc3Var = this.e;
            this.w = dc3Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                i03 i03Var = new i03(context);
                this.f = i03Var;
                a(i03Var);
            }
            dc3Var = this.f;
            this.w = dc3Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            dc3 dc3Var2 = this.c;
            if (equals) {
                dc3Var = this.h;
                if (dc3Var == null) {
                    try {
                        dc3 dc3Var3 = (dc3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = dc3Var3;
                        a(dc3Var3);
                    } catch (ClassNotFoundException unused) {
                        flf.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        mvd.h("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    dc3 dc3Var4 = this.h;
                    if (dc3Var4 == null) {
                        this.h = dc3Var2;
                    } else {
                        dc3Var2 = dc3Var4;
                    }
                    dc3Var = dc3Var2;
                }
                this.w = dc3Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    ibe ibeVar = new ibe();
                    this.n = ibeVar;
                    a(ibeVar);
                }
                dc3Var = this.n;
                this.w = dc3Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    wb3 wb3Var = new wb3(false);
                    this.r = wb3Var;
                    a(wb3Var);
                }
                dc3Var = this.r;
                this.w = dc3Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    nj9 nj9Var = new nj9(context);
                    this.s = nj9Var;
                    a(nj9Var);
                }
                dc3Var = this.s;
                this.w = dc3Var;
            } else {
                this.w = dc3Var2;
                dc3Var = dc3Var2;
            }
        }
        return dc3Var.open(jc3Var);
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        dc3 dc3Var = this.w;
        dc3Var.getClass();
        return dc3Var.read(bArr, i, i2);
    }
}
