// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x34 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new b24((Object) this, (byte) 8));
                break;
            case 1:
                if (((ct6) obj).R != null) {
                    cn.g3(new q46(this, (byte) 21));
                    break;
                }
                break;
            case 2:
                cn.g3(new p18(this, (byte) 18));
                break;
            case 3:
                try {
                    Socket socket = ((vl9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                q57 q57Var = (q57) obj;
                ArrayDeque arrayDeque = (ArrayDeque) q57Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) q57Var.k) == null && q57Var.a != 0) {
                    lq9 lq9Var = (lq9) q57Var.c;
                    int[] e = tg1.e(arrayDeque);
                    lq9Var.getClass();
                    rjf.e("Must be called from the main thread.");
                    if (lq9Var.w()) {
                        z0e z0eVar = new z0e(lq9Var, e);
                        lq9.x(z0eVar);
                        basePendingResult = z0eVar;
                    } else {
                        basePendingResult = lq9.t();
                    }
                    q57Var.k = basePendingResult;
                    basePendingResult.i(new pwf(q57Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
