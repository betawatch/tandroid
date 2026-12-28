// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wi(int i, v61 v61Var, dz0 dz0Var, long j) {
        this.b = i;
        this.d = v61Var;
        this.e = dz0Var;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                n7e n7eVar = new n7e();
                n7eVar.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(n7eVar, new yh(i, (v61) frameLayout, (dz0) obj, this.c));
                break;
            default:
                yk1 yk1Var = (yk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    v61 v61Var = yk1Var.M0;
                    if (!v61Var.U) {
                        v61Var.setLoading(true);
                        h6e h6eVar = new h6e();
                        int i2 = this.b;
                        h6eVar.peer = gj7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(h6eVar, new wm(yk1Var, activity, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wi(yk1 yk1Var, int i, long j, Activity activity) {
        this.d = yk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
