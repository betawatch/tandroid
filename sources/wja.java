// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wja implements oha {
    public final /* synthetic */ sla a;

    public wja(sla slaVar) {
        this.a = slaVar;
    }

    @Override // oha
    public final void a(TLRPC.WebPage webPage, y57 y57Var) {
        sla slaVar = this.a;
        rv3.J0(slaVar.y1, y57Var, slaVar.u1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
    }

    @Override // oha
    public final boolean b() {
        return !this.a.F1;
    }

    @Override // oha
    public final void c(String str, boolean z) {
        sla slaVar = this.a;
        e eVar = slaVar.y1;
        if (!z) {
            slaVar.Y0(str);
            return;
        }
        nx0 i = km8.i(eVar.getParentActivity(), false, 1, null);
        i.P = str;
        i.Q = false;
        CharSequence[] charSequenceArr = {sc6.M0(2131747536, "Open"), sc6.M0(2131751724, "Copy")};
        nh nhVar = new nh((Object) this, (Object) str, (byte) 13);
        i.M = charSequenceArr;
        i.L = nhVar;
        eVar.showDialog(i);
    }
}
