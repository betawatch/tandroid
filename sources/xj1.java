// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj1 implements lhe {
    public final /* synthetic */ uk1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ xj1(uk1 uk1Var, int i, View view) {
        this.a = uk1Var;
        this.b = i;
        this.c = view;
    }

    @Override // lhe
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        uk1 uk1Var = this.a;
        int i = uk1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            uk1Var.n = l.longValue();
            uk1Var.p1(true);
        } else if (i2 == uk1Var.g0) {
            uk1Var.x = l.longValue();
            uk1Var.q1();
        } else if (i2 == uk1Var.j0) {
            if (l.longValue() == 0) {
                uk1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible q0 = kq7.q0(tL_starGiftUnique);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                uk1Var.H = q0;
                uk1Var.s = -1;
                uk1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                uk1Var.H = tL_emojiStatus;
            }
            uk1Var.q1();
        }
        uk1Var.m1(true);
        ((ik1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        uk1Var.o1(true);
    }
}
