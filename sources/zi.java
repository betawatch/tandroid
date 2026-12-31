// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zi(int i, k61 k61Var, sy0 sy0Var, long j) {
        this.b = i;
        this.d = k61Var;
        this.e = sy0Var;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                lje ljeVar = new lje();
                ljeVar.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(ljeVar, new ai(i, (k61) frameLayout, (sy0) obj, this.c));
                break;
            default:
                gk1 gk1Var = (gk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    k61 k61Var = gk1Var.M0;
                    if (!k61Var.U) {
                        k61Var.setLoading(true);
                        fie fieVar = new fie();
                        int i2 = this.b;
                        fieVar.peer = gg7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(fieVar, new ym(gk1Var, activity, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zi(gk1 gk1Var, int i, long j, Activity activity) {
        this.d = gk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
