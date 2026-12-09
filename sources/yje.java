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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class yje implements vh9, kbc, vj0, z22, im0, iqc, nf4, l43, q40, nl2 {
    public static yje E;
    public static final yje a = new yje();
    public static final yje b = new yje();
    public static final yje c = new yje();
    public static final /* synthetic */ yje d = new yje();
    public static final yje e = new yje();
    public static final yje f = new yje();
    public static final yje h = new yje();
    public static final yje n = new yje();
    public static final yje r = new yje();
    public static final yje s = new yje();
    public static final yje w = new yje();
    public static final yje x = new yje();
    public static final /* synthetic */ yje y = new yje();

    @Override // im0
    public final int C0() {
        return 0;
    }

    @Override // im0
    public final int E1() {
        return 0;
    }

    @Override // im0
    public final float G0() {
        return -1.0f;
    }

    @Override // im0
    public final float I0() {
        return -1.0f;
    }

    @Override // im0
    public final int U() {
        return 0;
    }

    @Override // im0
    public final int Z1() {
        return 0;
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        n1e n1eVar = (n1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        g56 g56Var = new g56(Long.MAX_VALUE, 0, false, null, null);
        t0f t0fVar = n1eVar.B;
        ib4 ib4Var = null;
        ib4[] ib4VarArr = t0fVar == null ? null : t0fVar.b;
        if (ib4VarArr != null) {
            int length = ib4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ib4 ib4Var2 = ib4VarArr[i];
                if ("get_last_location_with_request".equals(ib4Var2.a)) {
                    ib4Var = ib4Var2;
                    break;
                }
                i++;
            }
            if (ib4Var != null && ib4Var.b() >= 1) {
                vgf vgfVar = (vgf) n1eVar.k();
                eyd eydVar = new eyd(taskCompletionSource, (byte) 0);
                Parcel R = vgfVar.R();
                int i2 = nud.a;
                R.writeInt(1);
                g56Var.writeToParcel(R, 0);
                nud.c(R, eydVar);
                vgfVar.V(R, 82);
                return;
            }
        }
        vgf vgfVar2 = (vgf) n1eVar.k();
        Parcel R2 = vgfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                vgfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                Location location = (Location) nud.a(obtain, Location.CREATOR);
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

    @Override // kbc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // nf4
    public final String b() {
        return null;
    }

    @Override // nl2
    public final long d() {
        return System.currentTimeMillis();
    }

    @Override // iqc
    public final fqc e(Class cls, m43 m43Var) {
        m43Var.getClass();
        return new xt4(true);
    }

    public final boolean f(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    public final void g(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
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
    public final Object h(FileOutputStream fileOutputStream, gz2 gz2Var) {
        vo7 vo7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        vo7 vo7Var2;
        if (gz2Var instanceof vo7) {
            vo7Var = (vo7) gz2Var;
            int i2 = vo7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vo7Var.e = i2 - TLObject.FLAG_31;
                Object obj = vo7Var.c;
                i = vo7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = vo7Var.b;
                    FileOutputStream fileOutputStream3 = vo7Var.a;
                    f7f.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    vo7Var2 = vo7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || rlb.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        vo7Var2.a = fileOutputStream2;
                        vo7Var2.b = j;
                        vo7Var2.e = 1;
                        Object a2 = mre.a(j, vo7Var2);
                        c03 c03Var = c03.a;
                        if (a2 == c03Var) {
                            return c03Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                f7f.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                vo7Var2 = vo7Var;
                if (j <= 60000) {
                }
            }
        }
        vo7Var = new vo7(this, gz2Var);
        Object obj2 = vo7Var.c;
        i = vo7Var.e;
        if (i == 0) {
        }
    }

    @Override // iqc
    public final /* synthetic */ fqc i(ik2 ik2Var, m43 m43Var) {
        return kwb.a(this, ik2Var, m43Var);
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void k(String str) {
        if (f(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override // z22
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    public final void m(String str, Exception exc) {
        if (f(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    @Override // q40
    public final void v0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override // z22
    public final boolean w() {
        return false;
    }

    @Override // z22
    public final boolean z0() {
        return false;
    }

    @Override // q40
    public final int z1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override // z22
    public final void H() {
    }

    @Override // z22
    public final void I() {
    }

    @Override // nf4
    public final void a() {
    }

    @Override // z22
    public final void K(Object obj) {
    }

    @Override // vj0
    public final long c(long j) {
        return j;
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
