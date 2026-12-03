// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yma implements qka {
    public final /* synthetic */ uoa a;

    public yma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override // qka
    public final void a(TLRPC.WebPage webPage, u87 u87Var) {
        uoa uoaVar = this.a;
        mx3.D0(uoaVar.y1, u87Var, uoaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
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
            uoaVar.c1(str);
            return;
        }
        ly0 i = op8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {qf6.M0(2131747531, "Open"), qf6.M0(2131751724, "Copy")};
        wh whVar = new wh((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = whVar;
        eVar.showDialog(i);
    }
}
