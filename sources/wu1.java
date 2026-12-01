// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wu1 implements tx2 {
    public final /* synthetic */ TLRPC.TL_messageMediaPoll a;
    public final /* synthetic */ TLRPC.PollAnswer b;
    public final /* synthetic */ yc2 c;
    public final /* synthetic */ yu1 d;

    public wu1(yu1 yu1Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, TLRPC.PollAnswer pollAnswer, yc2 yc2Var) {
        this.d = yu1Var;
        this.a = tL_messageMediaPoll;
        this.b = pollAnswer;
        this.c = yc2Var;
    }

    @Override // tx2
    public final boolean A() {
        return false;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final ix5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final boolean M() {
        return false;
    }

    @Override // tx2
    public final void N() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        nca sendMessagesHelper = this.d.a.getSendMessagesHelper();
        yc2 yc2Var = this.c;
        sendMessagesHelper.v0(yc2Var.getMessageObject(), arrayList, null);
        yc2Var.a0(true);
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ov1 ov1Var = this.d.a;
        if (inputStickerSet == null || ov1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        tL_inputStickerSetID.access_hash = inputStickerSet.access_hash;
        tL_inputStickerSetID.id = inputStickerSet.id;
        t9b t9bVar = new t9b(ov1Var.getParentActivity(), ov1Var, tL_inputStickerSetID, null, ov1Var.a0, ov1Var.Da);
        boolean W7 = ov1Var.W7();
        t9bVar.g0 = W7;
        t9bVar.h = W7;
        t9bVar.Y1 = z;
        ov1Var.showDialog(t9bVar);
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // tx2
    public final long a() {
        return this.d.a.l6;
    }

    @Override // tx2
    public final boolean b() {
        return false;
    }

    @Override // tx2
    public final boolean c() {
        return this.d.a.g4 == 1;
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return this.a;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return this.b;
    }

    @Override // tx2
    public final boolean h() {
        return true;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        return false;
    }

    @Override // tx2
    public final boolean n() {
        return false;
    }

    @Override // tx2
    public final void p() {
        nca sendMessagesHelper = this.d.a.getSendMessagesHelper();
        yc2 yc2Var = this.c;
        sendMessagesHelper.v0(yc2Var.getMessageObject(), null, null);
        yc2Var.a0(true);
    }

    @Override // tx2
    public final boolean t() {
        return true;
    }

    @Override // tx2
    public final a87 x() {
        return this.c.getMessageObject();
    }

    @Override // tx2
    public final boolean y() {
        return false;
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(gca gcaVar) {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void S(String str) {
    }

    @Override // tx2
    public final void l(String str) {
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
    }

    @Override // tx2
    public final void w(String str) {
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
