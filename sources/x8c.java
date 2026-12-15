// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x8c extends rg9 {
    public int a;
    public int b;
    public final /* synthetic */ s9c c;

    public x8c(s9c s9cVar) {
        this.c = s9cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // rg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        s9c s9cVar = this.c;
        int K0 = s9cVar.G.K0();
        if (K0 != -1) {
            bh9 M = recyclerView.M(K0);
            int top = M != null ? M.a.getTop() : 0;
            int i3 = this.a;
            if (i3 == K0) {
                int i4 = this.b;
                int i5 = i4 - top;
                z = top < i4;
                if (Math.abs(i5) <= 1) {
                    z2 = false;
                    if (z2) {
                        s9cVar.I0(z || !s9cVar.L, true);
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
