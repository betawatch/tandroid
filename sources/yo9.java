// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yo9 {
    public final wo9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final zo9 e;
    public int f;
    public int g;
    public zo9 h;

    public yo9(wo9 wo9Var, ArrayList arrayList, int i, int i2, zo9 zo9Var, int i3, int i4, zo9 zo9Var2) {
        this.a = wo9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = zo9Var;
        this.f = i3;
        this.g = i4;
        this.h = zo9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final zo9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        wo9 wo9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new zo9(richText, identityHashMap, wo9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        zo9 zo9Var = this.h;
        if (zo9Var != null) {
            return zo9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        zo9 zo9Var2 = new zo9(richText2, identityHashMap2, wo9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = zo9Var2;
        return zo9Var2;
    }
}
