// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wla extends kp {
    public final /* synthetic */ ula c;
    public final /* synthetic */ toa d;

    public wla(toa toaVar, ula ulaVar) {
        this.d = toaVar;
        this.c = ulaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r4.getAdapter().d(r9) != 2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0020, code lost:
    
        if (r4.d(r9) == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x003c, code lost:
    
        r1 = 1;
     */
    @Override // kp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        toa toaVar = this.d;
        int[] iArr = toaVar.p1;
        ina inaVar = toaVar.R;
        ula ulaVar = this.c;
        int i2 = iArr[toa.j0(ulaVar.F) ? 1 : 0];
        rc9 adapter = ulaVar.h.getAdapter();
        zma zmaVar = toaVar.K;
        if (adapter != zmaVar) {
            int x1 = toaVar.x1(ulaVar.h.getAdapter());
            xla xlaVar = ulaVar.h;
            if (x1 == -1) {
                if (xlaVar.getAdapter() != inaVar) {
                    i2 = ulaVar.x.J;
                } else if (ulaVar.h.getAdapter() == inaVar && toaVar.w1[5].a.isEmpty()) {
                    i2 = ulaVar.x.J;
                } else {
                    vla vlaVar = ulaVar.x;
                    vlaVar.z1();
                    i2 = vlaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, ulaVar.x.J);
    }
}
