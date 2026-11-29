// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y14 extends c04 {
    public final /* synthetic */ t34 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y14(t34 t34Var, Context context, wqb wqbVar, boolean z, l04 l04Var, boolean z2) {
        super(context, wqbVar, true, false, true, z, 0, l04Var, brb.v0(brb.v6, wqbVar), z2);
        this.g0 = t34Var;
    }

    @Override // c04
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // c04
    public final void e() {
        t34 t34Var = this.g0;
        ArrayList arrayList = t34Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || ye7.t1(t34Var.d1).Z3.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        aec.h(aec.t0);
    }

    @Override // c04
    public final boolean g(h24 h24Var) {
        return h24Var.f || this.g0.q1.contains(Long.valueOf(h24Var.b.id));
    }

    @Override // c04
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // c04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        g34 g34Var;
        t34 t34Var = this.g0;
        ArrayList arrayList = t34Var.r1;
        d24 d24Var = t34Var.S;
        if (t34Var.g0) {
            return false;
        }
        t24 t24Var = t34Var.T;
        if (t24Var != null) {
            t24Var.E(null, true);
        }
        t04 t04Var = t34Var.W;
        if (t04Var != null && (g34Var = t04Var.r) != null) {
            g34Var.K1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(t34Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = py3.a;
            if (i < 8 && d24Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(d24Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<h24> emojipacks = t34Var.getEmojipacks();
            char[] cArr2 = py3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((h24) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = d24Var.s;
                char[] cArr3 = py3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = hm.L(-9.0f);
                if (num != null) {
                    t34Var.Q.E0();
                    t34Var.U(num.intValue());
                    t34Var.E(num.intValue(), i2);
                    t34Var.j(0, null);
                }
                return true;
            }
        }
        i2 = 0;
        if (num != null) {
        }
        return true;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            t34 t34Var = this.g0;
            View view = t34Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            t34Var.K.invalidate();
        }
    }
}
