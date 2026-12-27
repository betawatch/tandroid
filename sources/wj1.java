// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj1 implements zfe {
    public final /* synthetic */ tk1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ wj1(tk1 tk1Var, int i, View view) {
        this.a = tk1Var;
        this.b = i;
        this.c = view;
    }

    @Override // zfe
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        tk1 tk1Var = this.a;
        int i = tk1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            tk1Var.n = l.longValue();
            tk1Var.p1(true);
        } else if (i2 == tk1Var.g0) {
            tk1Var.x = l.longValue();
            tk1Var.q1();
        } else if (i2 == tk1Var.j0) {
            if (l.longValue() == 0) {
                tk1Var.H = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible q0 = wp7.q0(tL_starGiftUnique);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                tk1Var.H = q0;
                tk1Var.s = -1;
                tk1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                tk1Var.H = tL_emojiStatus;
            }
            tk1Var.q1();
        }
        tk1Var.m1(true);
        ((hk1) this.c).c(l.longValue(), tL_starGiftUnique != null, true);
        tk1Var.o1(true);
    }
}
