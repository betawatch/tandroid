// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wz3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wz3(Object obj, byte b) {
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
                bm.f3(new vy3((Object) this, (byte) 4));
                break;
            case 1:
                if (((mm6) obj).O != null) {
                    bm.f3(new f86(this, (byte) 13));
                    break;
                }
                break;
            case 2:
                bm.f3(new i38(this, (byte) 8));
                break;
            case 3:
                try {
                    Socket socket = ((de9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                g07 g07Var = (g07) obj;
                ArrayDeque arrayDeque = g07Var.h;
                if (!arrayDeque.isEmpty() && g07Var.k == null && g07Var.b != 0) {
                    ui9 ui9Var = g07Var.c;
                    int[] e = ef1.e(arrayDeque);
                    ui9Var.getClass();
                    j7f.e("Must be called from the main thread.");
                    if (ui9Var.w()) {
                        ipd ipdVar = new ipd(ui9Var, e);
                        ui9.x(ipdVar);
                        basePendingResult = ipdVar;
                    } else {
                        basePendingResult = ui9.t();
                    }
                    g07Var.k = basePendingResult;
                    basePendingResult.i(new alf(g07Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
