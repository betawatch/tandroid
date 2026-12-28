// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ll7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                yv1 yv1Var = (yv1) obj;
                yv1Var.C9 = true;
                yv1Var.A9 = 0;
                yv1Var.Ac = 0;
                yv1Var.g5 = 0;
                yv1Var.Y7();
                yv1Var.Ec(false);
                break;
            case 3:
                ((v22) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((o82) obj).d.D0();
                break;
            case 6:
                ab2 ab2Var = (ab2) obj;
                ab2Var.R0 = false;
                ab2Var.b = null;
                ab2Var.S0 = false;
                break;
            case 7:
                ((dc2) obj).n = null;
                break;
            case 8:
                br2 br2Var = (br2) obj;
                ConnectionsManager.getInstance(br2Var.d).cancelRequest(br2Var.r, true);
                br2Var.q = null;
                br2Var.r = 0;
                break;
            case 9:
                ((y53) obj).M = false;
                break;
            case 10:
                ((ib5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((zc6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                ru6 ru6Var = (ru6) obj;
                ru6Var.f = true;
                ru6Var.x.set(true);
                break;
            default:
                ((qkf) obj).run();
                break;
        }
    }
}
