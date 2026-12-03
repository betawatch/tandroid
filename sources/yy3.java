// default package

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yy3 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy3(Object obj, byte b) {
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
                ol.d3(new xx3((Object) this, (byte) 4));
                break;
            case 1:
                if (((tj6) obj).O != null) {
                    ol.d3(new pc6(this, (byte) 10));
                    break;
                }
                break;
            case 2:
                ol.d3(new nf7(this, (byte) 29));
                break;
            case 3:
                try {
                    Socket socket = ((ka9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                xx6 xx6Var = (xx6) obj;
                ArrayDeque arrayDeque = xx6Var.h;
                if (!arrayDeque.isEmpty() && xx6Var.k == null && xx6Var.b != 0) {
                    ef9 ef9Var = xx6Var.c;
                    int[] e = qe1.e(arrayDeque);
                    ef9Var.getClass();
                    u2f.e("Must be called from the main thread.");
                    if (ef9Var.w()) {
                        zkd zkdVar = new zkd(ef9Var, e);
                        ef9.x(zkdVar);
                        basePendingResult = zkdVar;
                    } else {
                        basePendingResult = ef9.t();
                    }
                    xx6Var.k = basePendingResult;
                    basePendingResult.i(new sgf(xx6Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
