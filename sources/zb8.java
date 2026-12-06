// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zb8 implements n67 {
    public final /* synthetic */ dd8 a;

    public zb8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    @Override // n67
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        dd8 dd8Var = this.a;
        xj.X(dd8Var.c2, dd8Var.b1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // n67
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.B1.x1(i, i2, charSequence, z);
    }

    @Override // n67
    public final void M0(String str) {
        wb8 wb8Var = this.a.B1;
        wb8Var.a0();
        wb8Var.V0.d(str);
    }

    @Override // n67
    public final Paint.FontMetricsInt g0() {
        return this.a.B1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // n67
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
        dd8 dd8Var = this.a;
        xj.X(dd8Var.c2, dd8Var.b1, 1, new ov0(this, tL_document, str, obj, (byte) 14));
    }
}
