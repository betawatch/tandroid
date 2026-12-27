// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zw6 extends jpg {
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
    public final /* synthetic */ hx6 l;

    public zw6(hx6 hx6Var) {
        this.l = hx6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // jpg
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // jpg
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        hx6 hx6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = hx6Var.H) && i2 < hx6Var.I) || (i2 >= hx6Var.L && i2 < hx6Var.M))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= hx6Var.I) ? (TLRPC.TL_chatInviteExported) hx6Var.n0.get(i2 - hx6Var.L) : (TLRPC.TL_chatInviteExported) hx6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = hx6Var.Y) && i2 < hx6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // jpg
    public final int c() {
        return this.l.b0;
    }

    @Override // jpg
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        hx6 hx6Var = this.l;
        f(1, hx6Var.r, sparseIntArray);
        f(2, hx6Var.s, sparseIntArray);
        f(3, hx6Var.w, sparseIntArray);
        f(4, hx6Var.x, sparseIntArray);
        f(5, hx6Var.y, sparseIntArray);
        f(6, hx6Var.P, sparseIntArray);
        f(7, hx6Var.R, sparseIntArray);
        f(8, hx6Var.S, sparseIntArray);
        f(9, hx6Var.U, sparseIntArray);
        f(10, hx6Var.V, sparseIntArray);
        f(11, hx6Var.W, sparseIntArray);
        f(12, hx6Var.T, sparseIntArray);
        f(13, hx6Var.J, sparseIntArray);
    }
}
