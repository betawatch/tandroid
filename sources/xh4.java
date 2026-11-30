// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xh4 implements uia {
    public final /* synthetic */ yh4 a;

    public xh4(yh4 yh4Var) {
        this.a = yh4Var;
    }

    @Override // uia
    public final void a(TLRPC.WebPage webPage, a77 a77Var) {
        ci4 ci4Var = this.a.w;
        SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
        uv3.J0(ci4Var.M, a77Var, ci4Var.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // uia
    public final boolean b() {
        return !this.a.w.p0.u();
    }

    @Override // uia
    public final void c(String str, boolean z) {
        ci4 ci4Var = this.a.w;
        if (!z) {
            SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
            ci4Var.g(str);
            return;
        }
        nx0 i = tn8.i(ci4Var.L, false, 1, null);
        i.P = str;
        i.Q = false;
        CharSequence[] charSequenceArr = {xd6.M0(2131747536, null), xd6.M0(2131751724, null)};
        oh ohVar = new oh((Object) this, (Object) str, (byte) 5);
        i.M = charSequenceArr;
        i.L = ohVar;
        ci4Var.M.showDialog(i);
    }
}
