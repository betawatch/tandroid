// default package

import android.content.DialogInterface;
import android.view.View;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gs7) obj).run();
                break;
            case 1:
                ((HttpGetFileTask) obj).cancel(true);
                break;
            case 2:
                wx1 wx1Var = (wx1) obj;
                wx1Var.B9 = true;
                wx1Var.z9 = 0;
                wx1Var.zc = 0;
                wx1Var.f5 = 0;
                wx1Var.V7();
                wx1Var.Bc(false);
                break;
            case 3:
                ((y42) obj).D0();
                break;
            case 4:
                ((View) obj).setTag(null);
                break;
            case 5:
                ((ta2) obj).d.D0();
                break;
            case 6:
                id2 id2Var = (id2) obj;
                id2Var.R0 = false;
                id2Var.b = null;
                id2Var.S0 = false;
                break;
            case 7:
                ((se2) obj).n = null;
                break;
            case 8:
                wt2 wt2Var = (wt2) obj;
                ConnectionsManager.getInstance(wt2Var.d).cancelRequest(wt2Var.r, true);
                wt2Var.q = null;
                wt2Var.r = 0;
                break;
            case 9:
                ((b93) obj).M = false;
                break;
            case 10:
                ((qf5) obj).c("AUTH_CANCELED");
                break;
            case 11:
                ((ij6) obj).b();
                break;
            case 12:
                ((CancellationTokenSource) obj).cancel();
                break;
            case 13:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ((AtomicBoolean) obj).set(true);
                break;
            case 14:
                h17 h17Var = (h17) obj;
                h17Var.f = true;
                h17Var.x.set(true);
                break;
            default:
                ((l9d) obj).run();
                break;
        }
    }
}
