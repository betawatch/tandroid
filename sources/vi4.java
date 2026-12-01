// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vi4 implements aka {
    public final /* synthetic */ wi4 a;

    public vi4(wi4 wi4Var) {
        this.a = wi4Var;
    }

    @Override // aka
    public final void a(TLRPC.WebPage webPage, z77 z77Var) {
        zi4 zi4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
        rw3.D0(zi4Var.M, z77Var, zi4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // aka
    public final boolean b() {
        return !this.a.w.p0.j0();
    }

    @Override // aka
    public final void c(String str, boolean z) {
        zi4 zi4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
            zi4Var.g(str);
            return;
        }
        yx0 i = zo8.i(zi4Var.L, false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ue6.M0(2131747534, null), ue6.M0(2131751724, null)};
        nh nhVar = new nh((Object) this, (Object) str, (byte) 5);
        i.L = charSequenceArr;
        i.K = nhVar;
        zi4Var.M.showDialog(i);
    }
}
