// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mab b;

    public /* synthetic */ y9b(mab mabVar, byte b) {
        this.a = b;
        this.b = mabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mab mabVar = this.b;
        switch (b) {
            case 0:
                mabVar.j1.f();
                break;
            case 1:
                mabVar.j1.f();
                break;
            case 2:
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 1, mabVar.B1, false, false);
                break;
            case 3:
                yg7.s1(mabVar.a).G3("stickers", mabVar.B1, 1, null);
                break;
            default:
                mabVar.dismiss();
                gw6.d0(mabVar.a).i2(mabVar.getContext(), mabVar.I1, 1, mabVar.B1, false, false);
                break;
        }
    }
}
