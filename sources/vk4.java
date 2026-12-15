// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vk4 implements noa {
    public final /* synthetic */ wk4 a;

    public vk4(wk4 wk4Var) {
        this.a = wk4Var;
    }

    @Override // noa
    public final void a(TLRPC.WebPage webPage, db7 db7Var) {
        zk4 zk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
        ky3.D0(zk4Var.M, db7Var, zk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // noa
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // noa
    public final void c(String str, boolean z) {
        zk4 zk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
            zk4Var.g(str);
            return;
        }
        vy0 i = ft8.i(zk4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ki6.M0(2131747459, null), ki6.M0(2131751726, null)};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = iiVar;
        zk4Var.M.showDialog(i);
    }
}
