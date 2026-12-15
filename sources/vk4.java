// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vk4 implements loa {
    public final /* synthetic */ wk4 a;

    public vk4(wk4 wk4Var) {
        this.a = wk4Var;
    }

    @Override // loa
    public final void a(TLRPC.WebPage webPage, bb7 bb7Var) {
        zk4 zk4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
        ky3.D0(zk4Var.M, bb7Var, zk4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // loa
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // loa
    public final void c(String str, boolean z) {
        zk4 zk4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
            zk4Var.g(str);
            return;
        }
        vy0 i = dt8.i(zk4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ii6.M0(2131747459, null), ii6.M0(2131751726, null)};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = iiVar;
        zk4Var.M.showDialog(i);
    }
}
