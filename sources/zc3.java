// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zc3 implements q93 {
    public final Context a;
    public final ArrayList b;
    public final q93 c;
    public ge4 d;
    public iy e;
    public ay2 f;
    public q93 h;
    public bhc n;
    public j93 r;
    public eb9 s;
    public q93 w;

    public zc3(Context context, q93 q93Var) {
        this.a = context.getApplicationContext();
        q93Var.getClass();
        this.c = q93Var;
        this.b = new ArrayList();
    }

    public static void e(q93 q93Var, hbc hbcVar) {
        if (q93Var != null) {
            q93Var.addTransferListener(hbcVar);
        }
    }

    public final void a(q93 q93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            q93Var.addTransferListener((hbc) arrayList.get(i));
            i++;
        }
    }

    @Override // q93
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        this.c.addTransferListener(hbcVar);
        this.b.add(hbcVar);
        e(this.d, hbcVar);
        e(this.e, hbcVar);
        e(this.f, hbcVar);
        e(this.h, hbcVar);
        e(this.n, hbcVar);
        e(this.r, hbcVar);
        e(this.s, hbcVar);
    }

    @Override // q93
    public final void close() {
        q93 q93Var = this.w;
        if (q93Var != null) {
            try {
                q93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override // q93
    public final Map getResponseHeaders() {
        q93 q93Var = this.w;
        return q93Var == null ? Collections.EMPTY_MAP : q93Var.getResponseHeaders();
    }

    @Override // q93
    public final Uri getUri() {
        q93 q93Var = this.w;
        if (q93Var == null) {
            return null;
        }
        return q93Var.getUri();
    }

    @Override // q93
    public final long open(w93 w93Var) {
        q93 q93Var;
        p5f.p(this.w == null);
        Uri uri = w93Var.a;
        String scheme = uri.getScheme();
        String str = wkc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    ge4 ge4Var = new ge4(false);
                    this.d = ge4Var;
                    a(ge4Var);
                }
                q93Var = this.d;
                this.w = q93Var;
            } else {
                if (this.e == null) {
                    iy iyVar = new iy(context);
                    this.e = iyVar;
                    a(iyVar);
                }
                q93Var = this.e;
                this.w = q93Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                iy iyVar2 = new iy(context);
                this.e = iyVar2;
                a(iyVar2);
            }
            q93Var = this.e;
            this.w = q93Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                ay2 ay2Var = new ay2(context);
                this.f = ay2Var;
                a(ay2Var);
            }
            q93Var = this.f;
            this.w = q93Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            q93 q93Var2 = this.c;
            if (equals) {
                q93Var = this.h;
                if (q93Var == null) {
                    try {
                        q93 q93Var3 = (q93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = q93Var3;
                        a(q93Var3);
                    } catch (ClassNotFoundException unused) {
                        ood.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        ffc.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    q93 q93Var4 = this.h;
                    if (q93Var4 == null) {
                        this.h = q93Var2;
                    } else {
                        q93Var2 = q93Var4;
                    }
                    q93Var = q93Var2;
                }
                this.w = q93Var;
            } else if ("udp".equals(scheme)) {
                if (this.n == null) {
                    bhc bhcVar = new bhc();
                    this.n = bhcVar;
                    a(bhcVar);
                }
                q93Var = this.n;
                this.w = q93Var;
            } else if ("data".equals(scheme)) {
                if (this.r == null) {
                    j93 j93Var = new j93(false);
                    this.r = j93Var;
                    a(j93Var);
                }
                q93Var = this.r;
                this.w = q93Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.s == null) {
                    eb9 eb9Var = new eb9(context);
                    this.s = eb9Var;
                    a(eb9Var);
                }
                q93Var = this.s;
                this.w = q93Var;
            } else {
                this.w = q93Var2;
                q93Var = q93Var2;
            }
        }
        return q93Var.open(w93Var);
    }

    @Override // i93
    public final int read(byte[] bArr, int i, int i2) {
        q93 q93Var = this.w;
        q93Var.getClass();
        return q93Var.read(bArr, i, i2);
    }
}
