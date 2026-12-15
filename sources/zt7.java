// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zt7(eu7 eu7Var, String str, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                eu7 eu7Var = this.b;
                bm.g(this.c);
                m41.b0(eu7Var.a).i(ki6.M0(2131746937, null)).j();
                break;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                eu7 eu7Var2 = this.b;
                bm.g(this.c);
                m41.b0(eu7Var2.a).i(ki6.M0(2131746937, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new x4d(this.c));
                break;
            case 5:
                eu7 eu7Var3 = this.b;
                String str = this.c;
                String str2 = eu7Var3.a().n4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                v11.w(eu7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                eu7 eu7Var4 = this.b;
                String str3 = this.c;
                pt7 pt7Var = eu7Var4.a;
                o.c(str3, pt7Var.getCurrentAccount(), (FrameLayout) pt7Var.getFragmentView(), null, eu7Var4.b);
                break;
        }
    }
}
