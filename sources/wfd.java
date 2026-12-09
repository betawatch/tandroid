// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wfd implements OnCompleteListener {
    public final q55 a;
    public final char b;
    public final gp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public wfd(q55 q55Var, int i, gp gpVar, long j, long j2) {
        this.a = q55Var;
        this.b = i;
        this.c = gpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dv2 a(qfd qfdVar, qh0 qh0Var, int i) {
        t0f t0fVar = qh0Var.B;
        dv2 dv2Var = t0fVar == null ? null : t0fVar.d;
        if (dv2Var != null && dv2Var.b) {
            int[] iArr = dv2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = dv2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (qfdVar.n >= dv2Var.e) {
                    return dv2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (qfdVar.n >= dv2Var.e) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        q55 q55Var = this.a;
        if (q55Var.f()) {
            yu9 yu9Var = (yu9) xu9.I().b;
            if (yu9Var == null || yu9Var.b) {
                qfd qfdVar = (qfd) q55Var.s.get(this.c);
                if (qfdVar != null) {
                    h55 h55Var = qfdVar.b;
                    if (h55Var instanceof qh0) {
                        h55 h55Var2 = h55Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = h55Var2.v;
                        if (yu9Var != null) {
                            z &= yu9Var.c;
                            i = yu9Var.d;
                            i3 = yu9Var.e;
                            i2 = yu9Var.a;
                            if (h55Var2.B != null && !h55Var2.r()) {
                                dv2 a = a(qfdVar, h55Var2, this.b);
                                if (a == null) {
                                    return;
                                }
                                boolean z2 = a.c && j3 > 0;
                                i3 = a.e;
                                z = z2;
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i7 = i;
                        int i8 = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i6 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof ap) {
                                Status status = ((ap) exception).getStatus();
                                i4 = status.a;
                                bv2 bv2Var = status.d;
                                if (bv2Var != null) {
                                    i5 = i4;
                                    i6 = bv2Var.b;
                                }
                            } else {
                                i4 = 101;
                            }
                            i5 = i4;
                            i6 = -1;
                        }
                        if (z) {
                            long j4 = this.e;
                            long currentTimeMillis = System.currentTimeMillis();
                            i8 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        xfd xfdVar = new xfd(new em7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        eh9 eh9Var = q55Var.y;
                        eh9Var.sendMessage(eh9Var.obtainMessage(18, xfdVar));
                    }
                }
            }
        }
    }
}
