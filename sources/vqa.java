// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vqa implements noa {
    public final /* synthetic */ tsa a;

    public vqa(tsa tsaVar) {
        this.a = tsaVar;
    }

    @Override // noa
    public final void a(TLRPC.WebPage webPage, db7 db7Var) {
        tsa tsaVar = this.a;
        ky3.D0(tsaVar.y1, db7Var, tsaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // noa
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // noa
    public final void c(String str, boolean z) {
        tsa tsaVar = this.a;
        e eVar = tsaVar.y1;
        if (!z) {
            tsaVar.c1(str);
            return;
        }
        vy0 i = ft8.i(eVar.getParentActivity(), false, 1, null);
        i.O = str;
        i.P = false;
        CharSequence[] charSequenceArr = {ki6.M0(2131747459, "Open"), ki6.M0(2131751726, "Copy")};
        ii iiVar = new ii((Object) this, (Object) str, (byte) 13);
        i.L = charSequenceArr;
        i.K = iiVar;
        eVar.showDialog(i);
    }
}
