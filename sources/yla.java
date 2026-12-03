// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yla extends lp {
    public final /* synthetic */ wla c;
    public final /* synthetic */ uoa d;

    public yla(uoa uoaVar, wla wlaVar) {
        this.d = uoaVar;
        this.c = wlaVar;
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
    @Override // lp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        uoa uoaVar = this.d;
        int[] iArr = uoaVar.p1;
        kna knaVar = uoaVar.R;
        wla wlaVar = this.c;
        int i2 = iArr[uoa.m0(wlaVar.F) ? 1 : 0];
        sc9 adapter = wlaVar.h.getAdapter();
        bna bnaVar = uoaVar.K;
        if (adapter != bnaVar) {
            int C1 = uoaVar.C1(wlaVar.h.getAdapter());
            zla zlaVar = wlaVar.h;
            if (C1 == -1) {
                if (zlaVar.getAdapter() != knaVar) {
                    i2 = wlaVar.x.J;
                } else if (wlaVar.h.getAdapter() == knaVar && uoaVar.w1[5].a.isEmpty()) {
                    i2 = wlaVar.x.J;
                } else {
                    xla xlaVar = wlaVar.x;
                    xlaVar.z1();
                    i2 = xlaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, wlaVar.x.J);
    }
}
