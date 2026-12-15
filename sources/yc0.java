// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yc0 implements Runnable {
    public final /* synthetic */ m72 a;

    public yc0(m72 m72Var) {
        this.a = m72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hm hmVar;
        m72 m72Var = this.a;
        bm.g3(m72Var.E, 1000L);
        TLRPC.TL_emojiList tL_emojiList = m72Var.n;
        if (tL_emojiList == null || tL_emojiList.document_id.isEmpty() || m72Var.x != 1.0f) {
            return;
        }
        if (m72Var.y || ((hmVar = m72Var.b.k) != null && hmVar.C())) {
            int i = m72Var.w + 1;
            m72Var.w = i;
            m72Var.s++;
            if (i > tL_emojiList.document_id.size() - 1) {
                m72Var.w = 0;
            }
            if (m72Var.s > 6) {
                m72Var.s = 0;
            }
            qm qmVar = new qm(4, m72Var.r, tL_emojiList.document_id.get(m72Var.w).longValue());
            m72Var.a = qmVar;
            m72Var.d.setAnimatedEmojiDrawable(qmVar);
            int[] iArr = xc0.f0[m72Var.s];
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = iArr[3];
            j75 j75Var = new j75();
            m72Var.f = j75Var;
            j75Var.d(i2, i3, i4, i5);
            m72Var.x = 0.0f;
            m72Var.b();
            m72Var.invalidate();
        }
    }
}
