// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yi(int i, e61 e61Var, ny0 ny0Var, long j) {
        this.b = i;
        this.d = e61Var;
        this.e = ny0Var;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                tje tjeVar = new tje();
                tjeVar.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(tjeVar, new bi(i, (e61) frameLayout, (ny0) obj, this.c));
                break;
            default:
                zj1 zj1Var = (zj1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    e61 e61Var = zj1Var.M0;
                    if (!e61Var.U) {
                        e61Var.setLoading(true);
                        nie nieVar = new nie();
                        int i2 = this.b;
                        nieVar.peer = rd7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(nieVar, new ym(zj1Var, activity, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yi(zj1 zj1Var, int i, long j, Activity activity) {
        this.d = zj1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
