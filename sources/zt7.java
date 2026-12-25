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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zt7 implements h23, kv2, yqe, pmc, v50, n81, ce8, ut5, nd9, j3d, sk4, c73, b60 {
    public static zt7 H;
    public static final /* synthetic */ zt7 a = new zt7();
    public static final /* synthetic */ zt7 b = new zt7();
    public static final zt7 c = new zt7();
    public static final /* synthetic */ zt7 d = new zt7();
    public static final /* synthetic */ zt7 e = new zt7();
    public static final zt7 f = new zt7();
    public static final zt7 h = new zt7();
    public static final zt7 n = new zt7();
    public static final zt7 r = new zt7();
    public static final zt7 s = new zt7();
    public static final zt7 w = new zt7();
    public static final zt7 x = new zt7();
    public static final /* synthetic */ zt7 y = new zt7();

    @Override // ce8
    public final Object a1(Uri uri, oc3 oc3Var) {
        return Long.valueOf(swc.a0(new BufferedReader(new InputStreamReader(oc3Var)).readLine()));
    }

    @Override // pmc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sk4
    public final String c() {
        return null;
    }

    @Override // ut5
    public final ce8 d(qt5 qt5Var, mt5 mt5Var) {
        return new tt5(qt5Var, mt5Var);
    }

    @Override // n81
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ut5
    public final ce8 g() {
        return new tt5(qt5.o, null);
    }

    @Override // nd9
    public final Object get() {
        return new uq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // j3d
    public final g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        return new iz4(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FileOutputStream fileOutputStream, v13 v13Var) {
        cw7 cw7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        cw7 cw7Var2;
        if (v13Var instanceof cw7) {
            cw7Var = (cw7) v13Var;
            int i2 = cw7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cw7Var.e = i2 - TLObject.FLAG_31;
                Object obj = cw7Var.c;
                i = cw7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = cw7Var.b;
                    FileOutputStream fileOutputStream3 = cw7Var.a;
                    blf.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    cw7Var2 = cw7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || fwb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        cw7Var2.a = fileOutputStream2;
                        cw7Var2.b = j;
                        cw7Var2.e = 1;
                        Object a2 = p5f.a(j, cw7Var2);
                        r23 r23Var = r23.a;
                        if (a2 == r23Var) {
                            return r23Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                blf.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                cw7Var2 = cw7Var;
                if (j <= 60000) {
                }
            }
        }
        cw7Var = new cw7(this, v13Var);
        Object obj2 = cw7Var.c;
        i = cw7Var.e;
        if (i == 0) {
        }
    }

    @Override // b60
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // b60
    public final int n(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // j3d
    public final /* synthetic */ g3d t(ym2 ym2Var, d73 d73Var) {
        return bxb.a(this, ym2Var, d73Var);
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        return new o8e((tke) pq2Var.a(tke.class), (qc4) pq2Var.a(qc4.class));
    }

    @Override // yqe
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // sk4
    public final void b() {
    }

    @Override // v50
    public final void a(String str) {
    }

    @Override // v50
    public final void f(String str, Throwable th) {
    }
}
