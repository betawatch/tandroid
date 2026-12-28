// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yd8 implements d87 {
    public final /* synthetic */ bf8 a;

    public yd8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // d87
    public final void H0(String str) {
        vd8 vd8Var = this.a.F1;
        vd8Var.c0();
        vd8Var.Y0.d(str);
    }

    @Override // d87
    public final Paint.FontMetricsInt S() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // d87
    public final void f0(TLRPC.TL_document tL_document, String str, Object obj) {
        bf8 bf8Var = this.a;
        qk.X(bf8Var.g2, bf8Var.f1, 1, new bw0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // d87
    public final void r0(frb frbVar, boolean z, int i) {
        bf8 bf8Var = this.a;
        qk.X(bf8Var.g2, bf8Var.f1, 1, new n42(this, frbVar, z, i, (byte) 1));
    }

    @Override // d87
    public final void w0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }
}
