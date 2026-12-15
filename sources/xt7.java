// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xt7(cu7 cu7Var, String str, byte b) {
        this.a = b;
        this.b = cu7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                cu7 cu7Var = this.b;
                bm.g(this.c);
                m41.b0(cu7Var.a).i(ii6.M0(2131746937, null)).j();
                break;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                cu7 cu7Var2 = this.b;
                bm.g(this.c);
                m41.b0(cu7Var2.a).i(ii6.M0(2131746937, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new v4d(this.c));
                break;
            case 5:
                cu7 cu7Var3 = this.b;
                String str = this.c;
                String str2 = cu7Var3.a().n4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                v11.w(cu7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                cu7 cu7Var4 = this.b;
                String str3 = this.c;
                nt7 nt7Var = cu7Var4.a;
                o.c(str3, nt7Var.getCurrentAccount(), (FrameLayout) nt7Var.getFragmentView(), null, cu7Var4.b);
                break;
        }
    }
}
