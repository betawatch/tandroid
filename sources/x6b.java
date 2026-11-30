// default package

import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x6b implements yw2 {
    public final /* synthetic */ i7b a;

    public x6b(i7b i7bVar) {
        this.a = i7bVar;
    }

    @Override // yw2
    public final boolean A() {
        return true;
    }

    @Override // yw2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final void D(TLRPC.Document document) {
        i7b i7bVar = this.a;
        i7bVar.M1.documents.remove(document);
        boolean isEmpty = i7bVar.M1.documents.isEmpty();
        if (isEmpty) {
            i7bVar.dismiss();
        }
        i7bVar.n1.f();
        hd hdVar = new hd(3, i7bVar.J0, i7bVar.getContext());
        hdVar.q(350L);
        TLRPC.TL_stickers_removeStickerFromSet tL_stickers_removeStickerFromSet = new TLRPC.TL_stickers_removeStickerFromSet();
        tL_stickers_removeStickerFromSet.sticker = ot6.c0(document, "").document;
        ConnectionsManager.getInstance(i7bVar.a).sendRequest(tL_stickers_removeStickerFromSet, new xi1((Object) this, isEmpty, (Object) hdVar, (byte) 14));
    }

    @Override // yw2
    public final String E(boolean z) {
        return null;
    }

    @Override // yw2
    public final boolean H() {
        return true;
    }

    @Override // yw2
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // yw2
    public final void K(w9a w9aVar) {
        this.a.N0(w9aVar);
    }

    @Override // yw2
    public final boolean M() {
        return false;
    }

    @Override // yw2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // yw2
    public final boolean T() {
        return false;
    }

    @Override // yw2
    public final long a() {
        e eVar = this.a.F1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return 0L;
    }

    @Override // yw2
    public final boolean b() {
        f7b f7bVar = this.a.V1;
        return f7bVar != null && f7bVar.b();
    }

    @Override // yw2
    public final boolean c() {
        f7b f7bVar = this.a.V1;
        return f7bVar != null && f7bVar.c();
    }

    @Override // yw2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // yw2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final boolean f() {
        return this.a.R1 != null;
    }

    @Override // yw2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // yw2
    public final boolean h() {
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.a.M1;
        return tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || !stickerSet.emojis;
    }

    @Override // yw2
    public final boolean i() {
        return false;
    }

    @Override // yw2
    public final boolean j(int i) {
        return this.a.V1 != null;
    }

    @Override // yw2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
        i7b i7bVar = this.a;
        f7b f7bVar = i7bVar.V1;
        if (f7bVar == null) {
            return;
        }
        f7bVar.e(document, str, obj, null, i7bVar.c2, z, i, 0);
        i7bVar.dismiss();
    }

    @Override // yw2
    public final void m(TLRPC.Document document) {
        i7b i7bVar = this.a;
        i7b.H0(i7bVar.F1, i7bVar.M1, document);
    }

    @Override // yw2
    public final boolean n() {
        return false;
    }

    @Override // yw2
    public final boolean u() {
        return true;
    }

    @Override // yw2
    public final y57 x() {
        return null;
    }

    @Override // yw2
    public final boolean y() {
        return false;
    }

    @Override // yw2
    public final void N() {
    }

    @Override // yw2
    public final void O() {
    }

    @Override // yw2
    public final void p() {
    }

    @Override // yw2
    public final void r() {
    }

    @Override // yw2
    public final void G(TLRPC.Document document) {
    }

    @Override // yw2
    public final void R(String str) {
    }

    @Override // yw2
    public final void l(String str) {
    }

    @Override // yw2
    public final void o(TLRPC.Document document) {
    }

    @Override // yw2
    public final void s(TLRPC.Document document) {
    }

    @Override // yw2
    public final void w(String str) {
    }

    @Override // yw2
    public final void z(TLRPC.Document document) {
    }

    @Override // yw2
    public final void L(Object obj, Object obj2) {
    }

    @Override // yw2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // yw2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // yw2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
    }

    @Override // yw2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
