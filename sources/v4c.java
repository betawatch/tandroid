// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v4c extends fd9 {
    public int a;
    public int b;
    public final /* synthetic */ r5c c;

    public v4c(r5c r5cVar) {
        this.c = r5cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // fd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        r5c r5cVar = this.c;
        int K0 = r5cVar.G.K0();
        if (K0 != -1) {
            pd9 L = recyclerView.L(K0);
            int top = L != null ? L.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        r5cVar.H0(z || !r5cVar.L, true);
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
