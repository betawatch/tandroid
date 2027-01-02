// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;
    public final /* synthetic */ uv5 c;

    public /* synthetic */ y20(d40 d40Var, uv5 uv5Var, byte b) {
        this.a = b;
        this.b = d40Var;
        this.c = uv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv5 uv5Var = this.c;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                uv5Var.v();
                d40Var.F0(1);
                break;
            case 1:
                uv5Var.v();
                d40Var.F0(2);
                break;
            case 2:
                uv5Var.v();
                d40Var.F0(4);
                break;
            case 3:
                uv5Var.v();
                d40Var.F0(7);
                break;
            default:
                d40Var.K0(true);
                sr2.u(null, 2131753866, new d41((FrameLayout) d40Var.b, d40Var.K0), R.raw.saved_messages, 36);
                uv5Var.v();
                break;
        }
    }
}
