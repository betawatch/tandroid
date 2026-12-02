// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xma implements qka {
    public final /* synthetic */ uoa a;

    public xma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override // qka
    public final void a(TLRPC.WebPage webPage, t87 t87Var) {
        uoa uoaVar = this.a;
        lx3.D0(uoaVar.y1, t87Var, uoaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // qka
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // qka
    public final void c(String str, boolean z) {
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        if (!z) {
            uoaVar.Y0(str);
            return;
        }
        ky0 i = op8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {pf6.M0(2131747531, "Open"), pf6.M0(2131751724, "Copy")};
        vh vhVar = new vh((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = vhVar;
        eVar.showDialog(i);
    }
}
