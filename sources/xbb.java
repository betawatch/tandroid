// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xbb implements ry2 {
    public final /* synthetic */ icb a;

    public xbb(icb icbVar) {
        this.a = icbVar;
    }

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final void B(TLRPC.Document document) {
        icb icbVar = this.a;
        icbVar.I1.documents.remove(document);
        boolean isEmpty = icbVar.I1.documents.isEmpty();
        if (isEmpty) {
            icbVar.dismiss();
        }
        icbVar.j1.f();
        wd wdVar = new wd(3, icbVar.H0, icbVar.getContext());
        wdVar.t(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = yw6.c0(document, "").document;
        ConnectionsManager.getInstance(icbVar.a).sendRequest(tL_stickers_removeStickerFromSet, new ck1((Object) this, isEmpty, (Object) wdVar, (byte) 15));
    }

    @Override // ry2
    public final String D(boolean z) {
        return null;
    }

    @Override // ry2
    public final boolean H() {
        return true;
    }

    @Override // ry2
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ry2
    public final void J(oea oeaVar) {
        this.a.H0(oeaVar);
    }

    @Override // ry2
    public final boolean M() {
        return false;
    }

    @Override // ry2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ry2
    public final boolean U() {
        return false;
    }

    @Override // ry2
    public final long a() {
        e eVar = this.a.B1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override // ry2
    public final boolean b() {
        fcb fcbVar = this.a.R1;
        return fcbVar != null && fcbVar.b();
    }

    @Override // ry2
    public final boolean c() {
        fcb fcbVar = this.a.R1;
        return fcbVar != null && fcbVar.c();
    }

    @Override // ry2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ry2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final boolean f() {
        return this.a.N1 != null;
    }

    @Override // ry2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ry2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.I1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // ry2
    public final boolean i() {
        return false;
    }

    @Override // ry2
    public final boolean j(int i) {
        return this.a.R1 != null;
    }

    @Override // ry2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        icb icbVar = this.a;
        fcb fcbVar = icbVar.R1;
        if (fcbVar == null) {
            return;
        }
        fcbVar.e(document, str, obj, null, icbVar.Y1, z, i, 0);
        icbVar.dismiss();
    }

    @Override // ry2
    public final void m(TLRPC.Document document) {
        icb icbVar = this.a;
        icb.B0(icbVar.B1, icbVar.I1, document);
    }

    @Override // ry2
    public final boolean n() {
        return false;
    }

    @Override // ry2
    public final boolean t() {
        return true;
    }

    @Override // ry2
    public final k97 w() {
        return null;
    }

    @Override // ry2
    public final boolean x() {
        return false;
    }

    @Override // ry2
    public final boolean z() {
        return true;
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
    }

    @Override // ry2
    public final void N() {
    }

    @Override // ry2
    public final void P() {
    }

    @Override // ry2
    public final void S(String str) {
    }

    @Override // ry2
    public final void l(String str) {
    }

    @Override // ry2
    public final void o(TLRPC.Document document) {
    }

    @Override // ry2
    public final void p() {
    }

    @Override // ry2
    public final void q() {
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
    }

    @Override // ry2
    public final void v(String str) {
    }

    @Override // ry2
    public final void y(TLRPC.Document document) {
    }

    @Override // ry2
    public final void K(Object obj, Object obj2) {
    }

    @Override // ry2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ry2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // ry2
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
    }

    @Override // ry2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
