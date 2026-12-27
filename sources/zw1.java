// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zw1 implements f13 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ wf2 c;
    public final /* synthetic */ bx1 d;

    public zw1(bx1 bx1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, wf2 wf2Var) {
        this.d = bx1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = wf2Var;
    }

    @Override // f13
    public final vh7 D() {
        return this.c.getMessageObject();
    }

    @Override // f13
    public final boolean E() {
        return false;
    }

    @Override // f13
    public final boolean G() {
        return false;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final String J(boolean z) {
        return null;
    }

    @Override // f13
    public final boolean L() {
        return false;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final boolean Q() {
        return false;
    }

    @Override // f13
    public final void R() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        wpa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        wf2 wf2Var = this.c;
        sendMessagesHelper.v0(wf2Var.getMessageObject(), arrayList, null);
        wf2Var.X(true);
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        rx1 rx1Var = this.d.a;
        if (inputStickerSet == null || rx1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        bob bobVar = new bob(rx1Var.getParentActivity(), rx1Var, tL_inputStickerSetID, null, rx1Var.e0, rx1Var.Na);
        boolean g8 = rx1Var.g8();
        bobVar.j0 = g8;
        bobVar.h = g8;
        bobVar.b2 = z;
        rx1Var.showDialog(bobVar);
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // f13
    public final boolean Z() {
        return true;
    }

    @Override // f13
    public final long a() {
        return this.d.a.q6;
    }

    @Override // f13
    public final boolean b() {
        return false;
    }

    @Override // f13
    public final boolean d() {
        return this.d.a.k4 == 1;
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return this.a;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final boolean g() {
        return false;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return this.b;
    }

    @Override // f13
    public final boolean k() {
        return true;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        return false;
    }

    @Override // f13
    public final boolean s() {
        return false;
    }

    @Override // f13
    public final void v() {
        wpa sendMessagesHelper = this.d.a.getSendMessagesHelper();
        wf2 wf2Var = this.c;
        sendMessagesHelper.v0(wf2Var.getMessageObject(), null, null);
        wf2Var.X(true);
    }

    @Override // f13
    public final boolean z() {
        return true;
    }

    @Override // f13
    public final void T() {
    }

    @Override // f13
    public final void w() {
    }

    @Override // f13
    public final void B(String str) {
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
    }

    @Override // f13
    public final void O(ppa ppaVar) {
    }

    @Override // f13
    public final void W(String str) {
    }

    @Override // f13
    public final void p(String str) {
    }

    @Override // f13
    public final void r(TLRPC.Document document) {
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
