// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zk6 extends nle {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final SparseIntArray h = new SparseIntArray();
    public final SparseIntArray i = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final /* synthetic */ hl6 l;

    public zk6(hl6 hl6Var) {
        this.l = hl6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // nle
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // nle
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        hl6 hl6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = hl6Var.E) && i2 < hl6Var.F) || (i2 >= hl6Var.I && i2 < hl6Var.J))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= hl6Var.F) ? (TLRPC.TL_chatInviteExported) hl6Var.k0.get(i2 - hl6Var.I) : (TLRPC.TL_chatInviteExported) hl6Var.j0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = hl6Var.V) && i2 < hl6Var.W) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // nle
    public final int c() {
        return this.l.Y;
    }

    @Override // nle
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        hl6 hl6Var = this.l;
        f(1, hl6Var.r, sparseIntArray);
        f(2, hl6Var.s, sparseIntArray);
        f(3, hl6Var.w, sparseIntArray);
        f(4, hl6Var.x, sparseIntArray);
        f(5, hl6Var.y, sparseIntArray);
        f(6, hl6Var.M, sparseIntArray);
        f(7, hl6Var.O, sparseIntArray);
        f(8, hl6Var.P, sparseIntArray);
        f(9, hl6Var.R, sparseIntArray);
        f(10, hl6Var.S, sparseIntArray);
        f(11, hl6Var.T, sparseIntArray);
        f(12, hl6Var.Q, sparseIntArray);
        f(13, hl6Var.G, sparseIntArray);
    }
}
