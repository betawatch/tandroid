// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vpa extends yp {
    public final /* synthetic */ tpa c;
    public final /* synthetic */ tsa d;

    public vpa(tsa tsaVar, tpa tpaVar) {
        this.d = tsaVar;
        this.c = tpaVar;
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
    @Override // yp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        tsa tsaVar = this.d;
        int[] iArr = tsaVar.p1;
        ira iraVar = tsaVar.R;
        tpa tpaVar = this.c;
        int i2 = iArr[tsa.m0(tpaVar.F) ? 1 : 0];
        lg9 adapter = tpaVar.h.getAdapter();
        yqa yqaVar = tsaVar.K;
        if (adapter != yqaVar) {
            int C1 = tsaVar.C1(tpaVar.h.getAdapter());
            wpa wpaVar = tpaVar.h;
            if (C1 == -1) {
                if (wpaVar.getAdapter() != iraVar) {
                    i2 = tpaVar.x.J;
                } else if (tpaVar.h.getAdapter() == iraVar && tsaVar.w1[5].a.isEmpty()) {
                    i2 = tpaVar.x.J;
                } else {
                    upa upaVar = tpaVar.x;
                    upaVar.z1();
                    i2 = upaVar.R.get(i);
                }
            }
        }
        return Math.min(i2, tpaVar.x.J);
    }
}
