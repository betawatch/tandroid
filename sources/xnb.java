// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_removeStickerFromSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xnb implements n13 {
    public final /* synthetic */ iob a;

    public xnb(iob iobVar) {
        this.a = iobVar;
    }

    @Override // n13
    public final fi7 B() {
        return null;
    }

    @Override // n13
    public final boolean D() {
        return false;
    }

    @Override // n13
    public final boolean F() {
        return true;
    }

    @Override // n13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final void H(TLRPC.Document document) {
        iob iobVar = this.a;
        iobVar.L1.documents.remove(document);
        boolean isEmpty = iobVar.L1.documents.isEmpty();
        if (isEmpty) {
            iobVar.dismiss();
        }
        iobVar.m1.f();
        ef efVar = new ef(3, iobVar.K0, iobVar.getContext());
        efVar.r(350L);
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = x57.d0(document, "").document;
        ConnectionsManager.getInstance(iobVar.a).sendRequest(tLMethod_stickers_removeStickerFromSet, new cm1((Object) this, isEmpty, (Object) efVar, (byte) 16));
    }

    @Override // n13
    public final String I(boolean z) {
        return null;
    }

    @Override // n13
    public final boolean M() {
        return true;
    }

    @Override // n13
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // n13
    public final void O(xpa xpaVar) {
        this.a.I0(xpaVar);
    }

    @Override // n13
    public final boolean Q() {
        return false;
    }

    @Override // n13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // n13
    public final boolean Y() {
        return false;
    }

    @Override // n13
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof yx1) {
            return ((yx1) eVar).a();
        }
        return 0L;
    }

    @Override // n13
    public final boolean b() {
        fob fobVar = this.a.U1;
        return fobVar != null && fobVar.b();
    }

    @Override // n13
    public final boolean d() {
        fob fobVar = this.a.U1;
        return fobVar != null && fobVar.d();
    }

    @Override // n13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // n13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final boolean h() {
        return this.a.Q1 != null;
    }

    @Override // n13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // n13
    public final boolean l() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // n13
    public final boolean n() {
        return false;
    }

    @Override // n13
    public final boolean o(int i) {
        return this.a.U1 != null;
    }

    @Override // n13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        iob iobVar = this.a;
        fob fobVar = iobVar.U1;
        if (fobVar == null) {
            return;
        }
        fobVar.e(document, str, obj, null, iobVar.b2, z, i, 0);
        iobVar.dismiss();
    }

    @Override // n13
    public final void r(TLRPC.Document document) {
        iob iobVar = this.a;
        iob.C0(iobVar.E1, iobVar.L1, document);
    }

    @Override // n13
    public final boolean s() {
        return false;
    }

    @Override // n13
    public final boolean y() {
        return true;
    }

    @Override // n13
    public final void R() {
    }

    @Override // n13
    public final void S() {
    }

    @Override // n13
    public final void u() {
    }

    @Override // n13
    public final void v() {
    }

    @Override // n13
    public final void A(String str) {
    }

    @Override // n13
    public final void E(TLRPC.Document document) {
    }

    @Override // n13
    public final void K(TLRPC.Document document) {
    }

    @Override // n13
    public final void V(String str) {
    }

    @Override // n13
    public final void q(String str) {
    }

    @Override // n13
    public final void t(TLRPC.Document document) {
    }

    @Override // n13
    public final void w(TLRPC.Document document) {
    }

    @Override // n13
    public final void P(Object obj, Object obj2) {
    }

    @Override // n13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // n13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // n13
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
    }

    @Override // n13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
