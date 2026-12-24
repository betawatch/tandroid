// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v74 extends a64 {
    public final /* synthetic */ p94 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v74(p94 p94Var, Context context, h8c h8cVar, boolean z, j64 j64Var, boolean z2) {
        super(context, h8cVar, true, false, true, z, 0, j64Var, l8c.u0(l8c.p6, h8cVar), z2);
        this.j0 = p94Var;
    }

    @Override // a64
    public final boolean d() {
        return this.j0.Y0;
    }

    @Override // a64
    public final void e() {
        p94 p94Var = this.j0;
        ArrayList arrayList = p94Var.r1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || pq7.v1(p94Var.g1).e4.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        hwc.h(hwc.w0);
    }

    @Override // a64
    public final boolean g(d84 d84Var) {
        return d84Var.f || this.j0.t1.contains(Long.valueOf(d84Var.b.id));
    }

    @Override // a64
    public final ColorFilter getEmojiColorFilter() {
        return this.j0.h2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // a64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        c94 c94Var;
        p94 p94Var = this.j0;
        ArrayList arrayList = p94Var.u1;
        a84 a84Var = p94Var.V;
        if (p94Var.j0) {
            return false;
        }
        p84 p84Var = p94Var.W;
        if (p84Var != null) {
            p84Var.E(null, true);
        }
        r64 r64Var = p94Var.c0;
        if (r64Var != null && (c94Var = r64Var.r) != null) {
            c94Var.Q1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(p94Var.h0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = n44.a;
            if (i < 8 && a84Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(a84Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<d84> emojipacks = p94Var.getEmojipacks();
            char[] cArr2 = n44.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((d84) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = a84Var.s;
                char[] cArr3 = n44.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = cn.M(-9.0f);
                if (num != null) {
                    p94Var.T.I0();
                    p94Var.U(num.intValue());
                    p94Var.E(num.intValue(), i2);
                    p94Var.j(0, null);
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
            p94 p94Var = this.j0;
            View view = p94Var.S;
            if (view != null) {
                view.setTranslationY(f);
            }
            p94Var.N.invalidate();
        }
    }
}
