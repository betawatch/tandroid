// default package

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.location.Location;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class yle implements ui9, idc, wj0, v22, jm0, dsc, dg4, w43, r40, zl2 {
    public static yle E;
    public static final yle a = new yle();
    public static final yle b = new yle();
    public static final yle c = new yle();
    public static final /* synthetic */ yle d = new yle();
    public static final yle e = new yle();
    public static final yle f = new yle();
    public static final yle h = new yle();
    public static final yle n = new yle();
    public static final yle r = new yle();
    public static final yle s = new yle();
    public static final yle w = new yle();
    public static final yle x = new yle();
    public static final /* synthetic */ yle y = new yle();

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // jm0
    public final int A0() {
        return 0;
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        return 0;
    }

    @Override // jm0
    public final int M() {
        return 0;
    }

    @Override // r40
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        m3e m3eVar = (m3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        e66 e66Var = new e66(Long.MAX_VALUE, 0, false, null, null);
        r2f r2fVar = m3eVar.B;
        yb4 yb4Var = null;
        yb4[] yb4VarArr = r2fVar == null ? null : r2fVar.b;
        if (yb4VarArr != null) {
            int length = yb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                yb4 yb4Var2 = yb4VarArr[i];
                if ("get_last_location_with_request".equals(yb4Var2.a)) {
                    yb4Var = yb4Var2;
                    break;
                }
                i++;
            }
            if (yb4Var != null && yb4Var.b() >= 1) {
                tif tifVar = (tif) m3eVar.k();
                d0e d0eVar = new d0e(taskCompletionSource, (byte) 0);
                Parcel R = tifVar.R();
                int i2 = mwd.a;
                R.writeInt(1);
                e66Var.writeToParcel(R, 0);
                mwd.c(R, d0eVar);
                tifVar.V(R, 82);
                return;
            }
        }
        tif tifVar2 = (tif) m3eVar.k();
        Parcel R2 = tifVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                tifVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) mwd.a(obtain, Location.CREATOR);
                obtain.recycle();
                taskCompletionSource.setResult(location);
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override // idc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // dg4
    public final String b() {
        return null;
    }

    @Override // zl2
    public final long c() {
        return System.currentTimeMillis();
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // r40
    public final int d1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // dsc
    public final asc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new lu4(true);
    }

    @Override // dsc
    public final /* synthetic */ asc f(uk2 uk2Var, x43 x43Var) {
        return n4c.a(this, uk2Var, x43Var);
    }

    public final boolean g(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    public final void h(String str) {
        if (g(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // jm0
    public final int h1() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(FileOutputStream fileOutputStream, qz2 qz2Var) {
        kp7 kp7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        kp7 kp7Var2;
        if (qz2Var instanceof kp7) {
            kp7Var = (kp7) qz2Var;
            int i2 = kp7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kp7Var.e = i2 - TLObject.FLAG_31;
                Object obj = kp7Var.c;
                i = kp7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = kp7Var.b;
                    FileOutputStream fileOutputStream3 = kp7Var.a;
                    e9f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    kp7Var2 = kp7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || knb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        kp7Var2.a = fileOutputStream2;
                        kp7Var2.b = j;
                        kp7Var2.e = 1;
                        Object a2 = mte.a(j, kp7Var2);
                        m03 m03Var = m03.a;
                        if (a2 == m03Var) {
                            return m03Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                e9f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                kp7Var2 = kp7Var;
                if (j <= 60000) {
                }
            }
        }
        kp7Var = new kp7(this, qz2Var);
        Object obj2 = kp7Var.c;
        i = kp7Var.e;
        if (i == 0) {
        }
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    public final void k(String str) {
        if (g(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (g(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // dg4
    public final void a() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // wj0
    public final long d(long j) {
        return j;
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
