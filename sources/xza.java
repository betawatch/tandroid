// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xza implements txa {
    public final /* synthetic */ s1b a;

    public xza(s1b s1bVar) {
        this.a = s1bVar;
    }

    @Override // txa
    public final void a(TLRPC.WebPage webPage, vh7 vh7Var) {
        s1b s1bVar = this.a;
        i24.E0(s1bVar.k1, vh7Var, s1bVar.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // txa
    public final boolean b() {
        return !this.a.r1;
    }

    @Override // txa
    public final void c(String str, boolean z) {
        s1b s1bVar = this.a;
        e eVar = s1bVar.k1;
        if (!z) {
            s1bVar.e1(str);
            return;
        }
        d01 j = g19.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {qo6.M0(2131747382, "Open"), qo6.M0(2131751690, "Copy")};
        ij ijVar = new ij((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = ijVar;
        eVar.showDialog(j);
    }
}
