// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y1c extends na9 {
    public int a;
    public int b;
    public final /* synthetic */ u2c c;

    public y1c(u2c u2cVar) {
        this.c = u2cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // na9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        u2c u2cVar = this.c;
        int K0 = u2cVar.G.K0();
        if (K0 != -1) {
            xa9 L = recyclerView.L(K0);
            int top = L != null ? L.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        u2cVar.H0(z || !u2cVar.L, true);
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
