// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vjc extends lp9 {
    public int a;
    public int b;
    public final /* synthetic */ qkc c;

    public vjc(qkc qkcVar) {
        this.c = qkcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // lp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        qkc qkcVar = this.c;
        int K0 = qkcVar.J.K0();
        if (K0 != -1) {
            vp9 N = recyclerView.N(K0);
            int top = N != null ? N.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        qkcVar.P0(z || !qkcVar.O, true);
                    }
                    this.a = K0;
                    this.b = top;
                }
            } else {
                z = K0 > i3;
            }
            z2 = true;
            if (z2) {
            }
            this.a = K0;
            this.b = top;
        }
    }
}
