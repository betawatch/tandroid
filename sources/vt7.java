// default package

import android.net.Uri;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.channels.FileLock;
import java.util.concurrent.Executors;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vt7 implements a23, dv2, y9g, p5e, t50, i81, xd8, nt5, jd9, lme, mk4, v63, z50 {
    public static vt7 H;
    public static final /* synthetic */ vt7 a = new vt7();
    public static final /* synthetic */ vt7 b = new vt7();
    public static final vt7 c = new vt7();
    public static final /* synthetic */ vt7 d = new vt7();
    public static final /* synthetic */ vt7 e = new vt7();
    public static final vt7 f = new vt7();
    public static final vt7 h = new vt7();
    public static final vt7 n = new vt7();
    public static final vt7 r = new vt7();
    public static final vt7 s = new vt7();
    public static final vt7 w = new vt7();
    public static final vt7 x = new vt7();
    public static final /* synthetic */ vt7 y = new vt7();

    @Override // xd8
    public final Object X0(Uri uri, hc3 hc3Var) {
        return Long.valueOf(ufe.a0(new BufferedReader(new InputStreamReader(hc3Var)).readLine()));
    }

    @Override // p5e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // mk4
    public final String c() {
        return null;
    }

    @Override // nt5
    public final xd8 d(jt5 jt5Var, ft5 ft5Var) {
        return new mt5(jt5Var, ft5Var);
    }

    @Override // i81
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // nt5
    public final xd8 g() {
        return new mt5(jt5.o, null);
    }

    @Override // jd9
    public final Object get() {
        return new nq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FileOutputStream fileOutputStream, o13 o13Var) {
        yv7 yv7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        yv7 yv7Var2;
        if (o13Var instanceof yv7) {
            yv7Var = (yv7) o13Var;
            int i2 = yv7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yv7Var.e = i2 - TLObject.FLAG_31;
                Object obj = yv7Var.c;
                i = yv7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = yv7Var.b;
                    FileOutputStream fileOutputStream3 = yv7Var.a;
                    c4h.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    yv7Var2 = yv7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || yvb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        yv7Var2.a = fileOutputStream2;
                        yv7Var2.b = j;
                        yv7Var2.e = 1;
                        Object a2 = qog.a(j, yv7Var2);
                        k23 k23Var = k23.a;
                        if (a2 == k23Var) {
                            return k23Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                c4h.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                yv7Var2 = yv7Var;
                if (j <= 60000) {
                }
            }
        }
        yv7Var = new yv7(this, o13Var);
        Object obj2 = yv7Var.c;
        i = yv7Var.e;
        if (i == 0) {
        }
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // lme
    public final ime o(Class cls, w63 w63Var) {
        w63Var.getClass();
        return new dz4(true);
    }

    @Override // lme
    public final /* synthetic */ ime s(rm2 rm2Var, w63 w63Var) {
        return uwb.a(this, rm2Var, w63Var);
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        return new prf((t3g) iq2Var.a(t3g.class), (kc4) iq2Var.a(kc4.class));
    }

    @Override // y9g
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // mk4
    public final void b() {
    }

    @Override // t50
    public final void a(String str) {
    }

    @Override // t50
    public final void f(String str, Throwable th) {
    }
}
