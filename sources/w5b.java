// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6b b;

    public /* synthetic */ w5b(p6b p6bVar, byte b) {
        this.a = b;
        this.b = p6bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        p6b p6bVar = this.b;
        switch (b) {
            case 0:
                if (p6bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    eh0 eh0Var = new eh0();
                    eh0Var.a = true;
                    Q.showAsSheet(new c7b(), eh0Var);
                    break;
                }
                break;
            default:
                if (p6bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    eh0 eh0Var2 = new eh0();
                    eh0Var2.a = true;
                    Q2.showAsSheet(new c7b(), eh0Var2);
                    break;
                }
                break;
        }
    }
}
