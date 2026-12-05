// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xed implements OnCompleteListener {
    public final g45 a;
    public final char b;
    public final uo c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public xed(g45 g45Var, int i, uo uoVar, long j, long j2) {
        this.a = g45Var;
        this.b = i;
        this.c = uoVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uu2 a(red redVar, gh0 gh0Var, int i) {
        vze vzeVar = gh0Var.B;
        uu2 uu2Var = vzeVar == null ? null : vzeVar.d;
        if (uu2Var != null && uu2Var.b) {
            int[] iArr = uu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = uu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (redVar.n >= uu2Var.e) {
                    return uu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (redVar.n >= uu2Var.e) {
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
        g45 g45Var = this.a;
        if (g45Var.f()) {
            rt9 rt9Var = (rt9) qt9.z().b;
            if (rt9Var == null || rt9Var.b) {
                red redVar = (red) g45Var.s.get(this.c);
                if (redVar != null) {
                    w35 w35Var = redVar.b;
                    if (w35Var instanceof gh0) {
                        w35 w35Var2 = w35Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = w35Var2.v;
                        if (rt9Var != null) {
                            z &= rt9Var.c;
                            i = rt9Var.d;
                            i3 = rt9Var.e;
                            i2 = rt9Var.a;
                            if (w35Var2.B != null && !w35Var2.r()) {
                                uu2 a = a(redVar, w35Var2, this.b);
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
                            if (exception instanceof oo) {
                                Status status = ((oo) exception).getStatus();
                                i4 = status.a;
                                su2 su2Var = status.d;
                                if (su2Var != null) {
                                    i5 = i4;
                                    i6 = su2Var.b;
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
                        yed yedVar = new yed(new sk7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        qf9 qf9Var = g45Var.y;
                        qf9Var.sendMessage(qf9Var.obtainMessage(18, yedVar));
                    }
                }
            }
        }
    }
}
