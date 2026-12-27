// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yya implements twa {
    public final /* synthetic */ t0b a;

    public yya(t0b t0bVar) {
        this.a = t0bVar;
    }

    @Override // twa
    public final void a(TLRPC.WebPage webPage, hh7 hh7Var) {
        t0b t0bVar = this.a;
        h24.E0(t0bVar.k1, hh7Var, t0bVar.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // twa
    public final boolean b() {
        return !this.a.r1;
    }

    @Override // twa
    public final void c(String str, boolean z) {
        t0b t0bVar = this.a;
        e eVar = t0bVar.k1;
        if (!z) {
            t0bVar.e1(str);
            return;
        }
        d01 j = g09.j(eVar.getParentActivity(), false, 1, null);
        j.R = str;
        j.S = false;
        CharSequence[] charSequenceArr = {oo6.M0(2131747382, "Open"), oo6.M0(2131751690, "Copy")};
        ij ijVar = new ij((Object) this, (Object) str, (byte) 13);
        j.O = charSequenceArr;
        j.N = ijVar;
        eVar.showDialog(j);
    }
}
