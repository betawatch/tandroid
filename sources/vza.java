// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vza implements e13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ vf2 c;
    public final /* synthetic */ a0b d;

    public vza(a0b a0bVar, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, vf2 vf2Var) {
        this.d = a0bVar;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = vf2Var;
    }

    @Override // e13
    public final hh7 D() {
        return this.c.getMessageObject();
    }

    @Override // e13
    public final boolean E() {
        return false;
    }

    @Override // e13
    public final boolean G() {
        return false;
    }

    @Override // e13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final String J(boolean z) {
        return null;
    }

    @Override // e13
    public final boolean L() {
        return false;
    }

    @Override // e13
    public final w66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // e13
    public final boolean Q() {
        return false;
    }

    @Override // e13
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        xoa.B(this.d.a).v0(this.c.getMessageObject(), arrayList, null);
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        a0b a0bVar = this.d;
        c0b c0bVar = a0bVar.c;
        if (inputStickerSet == null || c0bVar.s.getContext() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        cnb cnbVar = new cnb(c0bVar.s.getContext(), c0bVar.s.k1, tL_inputStickerSetID, null, null, a0bVar.b);
        cnbVar.j0 = true;
        cnbVar.h = true;
        cnbVar.b2 = z;
        cnbVar.show();
    }

    @Override // e13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final Boolean Y(TLRPC.Document document) {
        return null;
    }

    @Override // e13
    public final boolean Z() {
        return true;
    }

    @Override // e13
    public final long a() {
        return this.d.c.s.c1;
    }

    @Override // e13
    public final boolean b() {
        return false;
    }

    @Override // e13
    public final boolean d() {
        return false;
    }

    @Override // e13
    public final TLRPC.TL_messageMediaPoll e() {
        return this.a;
    }

    @Override // e13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final boolean g() {
        return false;
    }

    @Override // e13
    public final TLRPC.PollAnswer h() {
        return this.b;
    }

    @Override // e13
    public final boolean k() {
        return true;
    }

    @Override // e13
    public final boolean m() {
        return false;
    }

    @Override // e13
    public final boolean n(int i) {
        return false;
    }

    @Override // e13
    public final boolean s() {
        return false;
    }

    @Override // e13
    public final void v() {
        xoa.B(this.d.a).v0(this.c.getMessageObject(), null, null);
    }

    @Override // e13
    public final boolean z() {
        return true;
    }

    @Override // e13
    public final void T() {
    }

    @Override // e13
    public final void w() {
    }

    @Override // e13
    public final void B(String str) {
    }

    @Override // e13
    public final void F(TLRPC.Document document) {
    }

    @Override // e13
    public final void I(TLRPC.Document document) {
    }

    @Override // e13
    public final void K(TLRPC.Document document) {
    }

    @Override // e13
    public final void O(qoa qoaVar) {
    }

    @Override // e13
    public final void W(String str) {
    }

    @Override // e13
    public final void p(String str) {
    }

    @Override // e13
    public final void r(TLRPC.Document document) {
    }

    @Override // e13
    public final void u(TLRPC.Document document) {
    }

    @Override // e13
    public final void x(TLRPC.Document document) {
    }

    @Override // e13
    public final void P(Object obj, Object obj2) {
    }

    @Override // e13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // e13
    public final void q(CharSequence charSequence, String str, ow1 ow1Var) {
    }

    @Override // e13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // e13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
