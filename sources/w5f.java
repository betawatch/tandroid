// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w5f extends hc9 {
    public int a;
    public int b;
    public final /* synthetic */ l6f c;

    public w5f(l6f l6fVar) {
        this.c = l6fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // hc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        l6f l6fVar = this.c;
        int K0 = l6fVar.J.K0();
        if (K0 != -1) {
            rc9 N = recyclerView.N(K0);
            int top = N != null ? N.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        l6fVar.P0(z || !l6fVar.O, true);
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
