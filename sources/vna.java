// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vna implements my2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ ld2 c;
    public final /* synthetic */ aoa d;

    public vna(aoa aoaVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, ld2 ld2Var) {
        this.d = aoaVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = ld2Var;
    }

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final String D(boolean z) {
        return null;
    }

    @Override // my2
    public final boolean H() {
        return false;
    }

    @Override // my2
    public final cy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean M() {
        return false;
    }

    @Override // my2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        dda.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        aoa aoaVar = this.d;
        coa coaVar = aoaVar.c;
        if (inputStickerSet == null || coaVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        nab nabVar = new nab(coaVar.s.getContext(), coaVar.s.y1, tL_inputStickerSetID, null, null, aoaVar.b);
        nabVar.g0 = true;
        nabVar.h = true;
        nabVar.Y1 = z;
        nabVar.show();
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // my2
    public final long a() {
        return this.d.c.s.m1;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean c() {
        return false;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean f() {
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // my2
    public final boolean h() {
        return true;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        return false;
    }

    @Override // my2
    public final boolean n() {
        return false;
    }

    @Override // my2
    public final void p() {
        dda.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // my2
    public final boolean t() {
        return true;
    }

    @Override // my2
    public final t87 x() {
        return this.c.getMessageObject();
    }

    @Override // my2
    public final boolean y() {
        return false;
    }

    @Override // my2
    public final void C(TLRPC.Document document) {
    }

    @Override // my2
    public final void G(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(wca wcaVar) {
    }

    @Override // my2
    public final void P() {
    }

    @Override // my2
    public final void S(String str) {
    }

    @Override // my2
    public final void l(String str) {
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
    }

    @Override // my2
    public final void v(String str) {
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // my2
    public final void E(CharSequence charSequence, String str, ty1 ty1Var) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
