// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w24 extends a14 {
    public final /* synthetic */ r44 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w24(r44 r44Var, Context context, stb stbVar, boolean z, j14 j14Var, boolean z2) {
        super(context, stbVar, true, false, true, z, 0, j14Var, xtb.v0(xtb.v6, stbVar), z2);
        this.g0 = r44Var;
    }

    @Override // a14
    public final boolean d() {
        return this.g0.V0;
    }

    @Override // a14
    public final void e() {
        r44 r44Var = this.g0;
        ArrayList arrayList = r44Var.o1;
        if (arrayList.size() <= 0 || ((TLRPC.StickerSetCovered) arrayList.get(0)).set == null || zg7.s1(r44Var.d1).Z3.getLong("emoji_featured_hidden", 0L) == ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id) {
            return;
        }
        ygc.h(ygc.t0);
    }

    @Override // a14
    public final boolean g(f34 f34Var) {
        return f34Var.f || this.g0.q1.contains(Long.valueOf(f34Var.b.id));
    }

    @Override // a14
    public final ColorFilter getEmojiColorFilter() {
        return this.g0.f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    @Override // a14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        Integer num;
        int i2;
        e44 e44Var;
        r44 r44Var = this.g0;
        ArrayList arrayList = r44Var.r1;
        b34 b34Var = r44Var.S;
        if (r44Var.g0) {
            return false;
        }
        r34 r34Var = r44Var.T;
        if (r34Var != null) {
            r34Var.E(null, true);
        }
        r14 r14Var = r44Var.W;
        if (r14Var != null && (e44Var = r14Var.r) != null) {
            e44Var.P1(null);
        }
        if (i == 0) {
            num = Integer.valueOf(r44Var.e0 ? 1 : 0);
        } else {
            i--;
            num = null;
        }
        if (num == null) {
            char[] cArr = mz3.a;
            if (i < 8 && b34Var.s.indexOfKey(i) >= 0) {
                num = Integer.valueOf(b34Var.s.get(i));
            }
        }
        if (num == null) {
            ArrayList<f34> emojipacks = r44Var.getEmojipacks();
            char[] cArr2 = mz3.a;
            int i3 = i - 8;
            if (emojipacks != null && i3 >= 0 && i3 < emojipacks.size()) {
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    }
                    if (((f34) arrayList.get(i4)).b.id == emojipacks.get(i3).b.id) {
                        break;
                    }
                    i4++;
                }
                SparseIntArray sparseIntArray = b34Var.s;
                char[] cArr3 = mz3.a;
                num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                i2 = ol.M(-9.0f);
                if (num != null) {
                    r44Var.Q.G0();
                    r44Var.V(num.intValue());
                    r44Var.E(num.intValue(), i2);
                    r44Var.j(0, null);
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
            r44 r44Var = this.g0;
            View view = r44Var.P;
            if (view != null) {
                view.setTranslationY(f);
            }
            r44Var.K.invalidate();
        }
    }
}
