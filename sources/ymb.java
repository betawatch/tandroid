// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_removeStickerFromSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ymb implements l13 {
    public final /* synthetic */ jnb a;

    public ymb(jnb jnbVar) {
        this.a = jnbVar;
    }

    @Override // l13
    public final qh7 B() {
        return null;
    }

    @Override // l13
    public final boolean D() {
        return false;
    }

    @Override // l13
    public final boolean F() {
        return true;
    }

    @Override // l13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final void H(TLRPC.Document document) {
        jnb jnbVar = this.a;
        jnbVar.L1.documents.remove(document);
        boolean isEmpty = jnbVar.L1.documents.isEmpty();
        if (isEmpty) {
            jnbVar.dismiss();
        }
        jnbVar.m1.f();
        ef efVar = new ef(3, jnbVar.K0, jnbVar.getContext());
        efVar.r(350L);
        TLMethod_stickers_removeStickerFromSet tLMethod_stickers_removeStickerFromSet = new TLMethod_stickers_removeStickerFromSet();
        tLMethod_stickers_removeStickerFromSet.sticker = i57.d0(document, "").document;
        ConnectionsManager.getInstance(jnbVar.a).sendRequest(tLMethod_stickers_removeStickerFromSet, new am1((Object) this, isEmpty, (Object) efVar, (byte) 16));
    }

    @Override // l13
    public final String I(boolean z) {
        return null;
    }

    @Override // l13
    public final boolean M() {
        return true;
    }

    @Override // l13
    public final d76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l13
    public final void O(xoa xoaVar) {
        this.a.I0(xoaVar);
    }

    @Override // l13
    public final boolean Q() {
        return false;
    }

    @Override // l13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // l13
    public final boolean Z() {
        return false;
    }

    @Override // l13
    public final long a() {
        e eVar = this.a.E1;
        if (eVar instanceof wx1) {
            return ((wx1) eVar).a();
        }
        return 0L;
    }

    @Override // l13
    public final boolean b() {
        gnb gnbVar = this.a.U1;
        return gnbVar != null && gnbVar.b();
    }

    @Override // l13
    public final boolean d() {
        gnb gnbVar = this.a.U1;
        return gnbVar != null && gnbVar.d();
    }

    @Override // l13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final boolean h() {
        return this.a.Q1 != null;
    }

    @Override // l13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l13
    public final boolean l() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.L1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // l13
    public final boolean n() {
        return false;
    }

    @Override // l13
    public final boolean o(int i) {
        return this.a.U1 != null;
    }

    @Override // l13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        jnb jnbVar = this.a;
        gnb gnbVar = jnbVar.U1;
        if (gnbVar == null) {
            return;
        }
        gnbVar.e(document, str, obj, null, jnbVar.b2, z, i, 0);
        jnbVar.dismiss();
    }

    @Override // l13
    public final void r(TLRPC.Document document) {
        jnb jnbVar = this.a;
        jnb.C0(jnbVar.E1, jnbVar.L1, document);
    }

    @Override // l13
    public final boolean s() {
        return false;
    }

    @Override // l13
    public final boolean y() {
        return true;
    }

    @Override // l13
    public final void R() {
    }

    @Override // l13
    public final void S() {
    }

    @Override // l13
    public final void u() {
    }

    @Override // l13
    public final void v() {
    }

    @Override // l13
    public final void A(String str) {
    }

    @Override // l13
    public final void E(TLRPC.Document document) {
    }

    @Override // l13
    public final void K(TLRPC.Document document) {
    }

    @Override // l13
    public final void V(String str) {
    }

    @Override // l13
    public final void q(String str) {
    }

    @Override // l13
    public final void t(TLRPC.Document document) {
    }

    @Override // l13
    public final void w(TLRPC.Document document) {
    }

    @Override // l13
    public final void P(Object obj, Object obj2) {
    }

    @Override // l13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // l13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // l13
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
    }

    @Override // l13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
