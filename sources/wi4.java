// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wi4 implements zja {
    public final /* synthetic */ xi4 a;

    public wi4(xi4 xi4Var) {
        this.a = xi4Var;
    }

    @Override // zja
    public final void a(TLRPC.WebPage webPage, a87 a87Var) {
        aj4 aj4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = aj4.t0;
        sw3.D0(aj4Var.M, a87Var, aj4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // zja
    public final boolean b() {
        return !this.a.w.p0.j0();
    }

    @Override // zja
    public final void c(String str, boolean z) {
        aj4 aj4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = aj4.t0;
            aj4Var.g(str);
            return;
        }
        yx0 i = yo8.i(aj4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ve6.M0(2131747536, null), ve6.M0(2131751724, null)};
        nh nhVar = new nh((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = nhVar;
        aj4Var.M.showDialog(i);
    }
}
