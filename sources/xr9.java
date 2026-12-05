// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xr9 {
    public final vr9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final yr9 e;
    public int f;
    public int g;
    public yr9 h;

    public xr9(vr9 vr9Var, ArrayList arrayList, int i, int i2, yr9 yr9Var, int i3, int i4, yr9 yr9Var2) {
        this.a = vr9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = yr9Var;
        this.f = i3;
        this.g = i4;
        this.h = yr9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final yr9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        vr9 vr9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new yr9(richText, identityHashMap, vr9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        yr9 yr9Var = this.h;
        if (yr9Var != null) {
            return yr9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        yr9 yr9Var2 = new yr9(richText2, identityHashMap2, vr9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = yr9Var2;
        return yr9Var2;
    }
}
