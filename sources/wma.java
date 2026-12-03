// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wma implements pka {
    public final /* synthetic */ toa a;

    public wma(toa toaVar) {
        this.a = toaVar;
    }

    @Override // pka
    public final void a(TLRPC.WebPage webPage, s87 s87Var) {
        toa toaVar = this.a;
        lx3.D0(toaVar.y1, s87Var, toaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // pka
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // pka
    public final void c(String str, boolean z) {
        toa toaVar = this.a;
        e eVar = toaVar.y1;
        if (!z) {
            toaVar.Y0(str);
            return;
        }
        ky0 i = np8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {of6.M0(2131747531, "Open"), of6.M0(2131751724, "Copy")};
        vh vhVar = new vh((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = vhVar;
        eVar.showDialog(i);
    }
}
