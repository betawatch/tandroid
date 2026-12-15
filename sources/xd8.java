// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xd8 implements a87 {
    public final /* synthetic */ bf8 a;

    public xd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // a87
    public final void E(TLRPC.TL_document tL_document, String str, Object obj) {
        bf8 bf8Var = this.a;
        dk.X(bf8Var.d2, bf8Var.c1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // a87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.C1.x1(i, i2, charSequence, z);
    }

    @Override // a87
    public final void L(String str) {
        ud8 ud8Var = this.a.C1;
        ud8Var.a0();
        ud8Var.V0.d(str);
    }

    @Override // a87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        bf8 bf8Var = this.a;
        dk.X(bf8Var.d2, bf8Var.c1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // a87
    public final Paint.FontMetricsInt u() {
        return this.a.C1.getEditField().getPaint().getFontMetricsInt();
    }
}
