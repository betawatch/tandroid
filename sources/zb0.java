// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zb0 implements Runnable {
    public final /* synthetic */ t62 a;

    public zb0(t62 t62Var) {
        this.a = t62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ml mlVar;
        t62 t62Var = this.a;
        gl.e3(t62Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = t62Var.n;
        if (tL_emojiList == null || tL_emojiList.document_id.isEmpty() || t62Var.x != 1.0f) {
            return;
        }
        if (t62Var.y || ((mlVar = t62Var.b.k) != null && mlVar.C())) {
            int i = t62Var.w + 1;
            t62Var.w = i;
            t62Var.s++;
            if (i > tL_emojiList.document_id.size() - 1) {
                t62Var.w = 0;
            }
            if (t62Var.s > 6) {
                t62Var.s = 0;
            }
            vl vlVar = new vl(4, t62Var.r, tL_emojiList.document_id.get(t62Var.w).longValue());
            t62Var.a = vlVar;
            t62Var.d.setAnimatedEmojiDrawable(vlVar);
            int[] iArr = yb0.d0[t62Var.s];
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = iArr[3];
            d45 d45Var = new d45();
            t62Var.f = d45Var;
            d45Var.d(i2, i3, i4, i5);
            t62Var.x = 0.0f;
            t62Var.b();
            t62Var.invalidate();
        }
    }
}
