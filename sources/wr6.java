// default package

import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class wr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr6 b;
    public final /* synthetic */ xr6 c;
    public final /* synthetic */ byte[] d;

    public /* synthetic */ wr6(zr6 zr6Var, xr6 xr6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = zr6Var;
        this.c = xr6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        zr6 zr6Var = this.b;
        xr6 xr6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (zr6Var) {
            if (xr6Var.e) {
                byte[] bArr3 = (byte[]) zr6Var.p.get(Long.valueOf(xr6Var.c));
                try {
                    bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                if (Arrays.equals(bArr3, bArr)) {
                    zr6Var.m(xr6Var, bArr2);
                } else {
                    zr6Var.k = false;
                    zr6Var.d(xr6Var, "RETRY_CDN_HASH");
                }
            }
        }
    }

    private final void b() {
        zr6 zr6Var = this.b;
        xr6 xr6Var = this.c;
        byte[] bArr = this.d;
        synchronized (zr6Var) {
            if (xr6Var.e) {
                zr6Var.i(xr6Var, bArr, false);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            default:
                zr6 zr6Var = this.b;
                xr6 xr6Var = this.c;
                byte[] bArr = this.d;
                synchronized (zr6Var) {
                    if (xr6Var.e) {
                        zr6Var.i(xr6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
