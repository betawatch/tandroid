// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yw1 implements e13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ vf2 c;
    public final /* synthetic */ ax1 d;

    public yw1(ax1 ax1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, vf2 vf2Var) {
        this.d = ax1Var;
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
        xoa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        vf2 vf2Var = this.c;
        sendMessagesHelper.v0(vf2Var.getMessageObject(), arrayList, null);
        vf2Var.Y(true);
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        qx1 qx1Var = this.d.a;
        if (inputStickerSet == null || qx1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        cnb cnbVar = new cnb(qx1Var.getParentActivity(), qx1Var, tL_inputStickerSetID, null, qx1Var.e0, qx1Var.Na);
        boolean g8 = qx1Var.g8();
        cnbVar.j0 = g8;
        cnbVar.h = g8;
        cnbVar.b2 = z;
        qx1Var.showDialog(cnbVar);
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
        return this.d.a.q6;
    }

    @Override // e13
    public final boolean b() {
        return false;
    }

    @Override // e13
    public final boolean d() {
        return this.d.a.k4 == 1;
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
        xoa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        vf2 vf2Var = this.c;
        sendMessagesHelper.v0(vf2Var.getMessageObject(), null, null);
        vf2Var.Y(true);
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
