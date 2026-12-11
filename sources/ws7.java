// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ws7(bt7 bt7Var, String str, byte b) {
        this.a = b;
        this.b = bt7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                bt7 bt7Var = this.b;
                am.g(this.c);
                m41.b0(bt7Var.a).i(jh6.M0(2131746953, null)).j();
                break;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                bt7 bt7Var2 = this.b;
                am.g(this.c);
                m41.b0(bt7Var2.a).i(jh6.M0(2131746953, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new p2d(this.c));
                break;
            case 5:
                bt7 bt7Var3 = this.b;
                String str = this.c;
                String str2 = bt7Var3.a().n4.Q1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                v11.w(bt7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                bt7 bt7Var4 = this.b;
                String str3 = this.c;
                ms7 ms7Var = bt7Var4.a;
                o.c(str3, ms7Var.getCurrentAccount(), (FrameLayout) ms7Var.getFragmentView(), null, bt7Var4.b);
                break;
        }
    }
}
