// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xv6 extends x4f {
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
    public final /* synthetic */ fw6 l;

    public xv6(fw6 fw6Var) {
        this.l = fw6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override // x4f
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // x4f
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.b;
        fw6 fw6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = fw6Var.H) && i2 < fw6Var.I) || (i2 >= fw6Var.L && i2 < fw6Var.M))) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = (i2 < i4 || i2 >= fw6Var.I) ? (TLRPC.TL_chatInviteExported) fw6Var.n0.get(i2 - fw6Var.L) : (TLRPC.TL_chatInviteExported) fw6Var.m0.get(i2 - i4);
            int i6 = this.b;
            return ((i < i6 || i >= this.c) ? (TLRPC.TL_chatInviteExported) this.k.get(i - this.d) : (TLRPC.TL_chatInviteExported) this.j.get(i - i6)).link.equals(tL_chatInviteExported.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = fw6Var.Y) && i2 < fw6Var.Z) {
            return i - i7 == i2 - i3;
        }
        int i8 = this.h.get(i, -1);
        return i8 >= 0 && i8 == this.i.get(i2, -1);
    }

    @Override // x4f
    public final int c() {
        return this.l.b0;
    }

    @Override // x4f
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        fw6 fw6Var = this.l;
        f(1, fw6Var.r, sparseIntArray);
        f(2, fw6Var.s, sparseIntArray);
        f(3, fw6Var.w, sparseIntArray);
        f(4, fw6Var.x, sparseIntArray);
        f(5, fw6Var.y, sparseIntArray);
        f(6, fw6Var.P, sparseIntArray);
        f(7, fw6Var.R, sparseIntArray);
        f(8, fw6Var.S, sparseIntArray);
        f(9, fw6Var.U, sparseIntArray);
        f(10, fw6Var.V, sparseIntArray);
        f(11, fw6Var.W, sparseIntArray);
        f(12, fw6Var.T, sparseIntArray);
        f(13, fw6Var.J, sparseIntArray);
    }
}
