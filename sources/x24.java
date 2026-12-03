// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class x24 extends b14 {
    public final /* synthetic */ s44 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(s44 s44Var, Context context, stb stbVar, boolean z, k14 k14Var, boolean z2) {
        super(context, stbVar, true, false, true, z, 0, k14Var, wtb.v0(wtb.v6, stbVar), z2);
        this.g0 = s44Var;
    }

    @Override // b14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // b14
    public final void e() {
        s44 s44Var = this.g0;
        ArrayList arrayList = s44Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || ah7.s1(s44Var.d1).b4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        ygc.h(ygc.t0);
    }

    @Override // b14
    public final boolean g(g34 g34Var) {
        return g34Var.f || this.g0.q1.contains(Long.valueOf(g34Var.b.id));
    }

    @Override // b14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // b14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        f44 f44Var;
        s44 s44Var = this.g0;
        ArrayList arrayList = s44Var.r1;
        c34 c34Var = s44Var.S;
        if (s44Var.g0) {
            return false;
        }
        s34 s34Var = s44Var.T;
        if (s34Var != null) {
            s34Var.E(null, true);
        }
        s14 s14Var = s44Var.W;
        if (s14Var != null && (f44Var = s14Var.r) != null) {
            f44Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(s44Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = nz3.a;
            if (i < 8 && c34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(c34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<g34> emojipacks = s44Var.getEmojipacks();
            char[] cArr2 = nz3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((g34) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = c34Var.s;
                char[] cArr3 = nz3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = pl.M(-9.0f);
                if (num != null) {
                    s44Var.Q.G0();
                    s44Var.V(num.intValue());
                    s44Var.E(num.intValue(), i2);
                    s44Var.j(0, null);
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
            s44 s44Var = this.g0;
            View view = s44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            s44Var.K.invalidate();
        }
    }
}
