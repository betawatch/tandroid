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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class wle implements si9, gdc, wj0, v22, jm0, bsc, dg4, w43, r40, zl2 {
    public static wle E;
    public static final wle a = new wle();
    public static final wle b = new wle();
    public static final wle c = new wle();
    public static final /* synthetic */ wle d = new wle();
    public static final wle e = new wle();
    public static final wle f = new wle();
    public static final wle h = new wle();
    public static final wle n = new wle();
    public static final wle r = new wle();
    public static final wle s = new wle();
    public static final wle w = new wle();
    public static final wle x = new wle();
    public static final /* synthetic */ wle y = new wle();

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

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        k3e k3eVar = (k3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        c66 c66Var = new c66(Long.MAX_VALUE, 0, false, null, null);
        p2f p2fVar = k3eVar.B;
        yb4 yb4Var = null;
        yb4[] yb4VarArr = p2fVar == null ? null : p2fVar.b;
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
                rif rifVar = (rif) k3eVar.k();
                b0e b0eVar = new b0e(taskCompletionSource, (byte) 0);
                Parcel R = rifVar.R();
                int i2 = kwd.a;
                R.writeInt(1);
                c66Var.writeToParcel(R, 0);
                kwd.c(R, b0eVar);
                rifVar.V(R, 82);
                return;
            }
        }
        rif rifVar2 = (rif) k3eVar.k();
        Parcel R2 = rifVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                rifVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) kwd.a(obtain, Location.CREATOR);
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

    @Override // gdc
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

    @Override // bsc
    public final yrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new lu4(true);
    }

    @Override // bsc
    public final /* synthetic */ yrc f(uk2 uk2Var, x43 x43Var) {
        return l4c.a(this, uk2Var, x43Var);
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
        ip7 ip7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        ip7 ip7Var2;
        if (qz2Var instanceof ip7) {
            ip7Var = (ip7) qz2Var;
            int i2 = ip7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ip7Var.e = i2 - TLObject.FLAG_31;
                Object obj = ip7Var.c;
                i = ip7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = ip7Var.b;
                    FileOutputStream fileOutputStream3 = ip7Var.a;
                    c9f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    ip7Var2 = ip7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || inb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        ip7Var2.a = fileOutputStream2;
                        ip7Var2.b = j;
                        ip7Var2.e = 1;
                        Object a2 = kte.a(j, ip7Var2);
                        m03 m03Var = m03.a;
                        if (a2 == m03Var) {
                            return m03Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                c9f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                ip7Var2 = ip7Var;
                if (j <= 60000) {
                }
            }
        }
        ip7Var = new ip7(this, qz2Var);
        Object obj2 = ip7Var.c;
        i = ip7Var.e;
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
