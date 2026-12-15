// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ zdb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.j1.f();
                break;
            case 1:
                mebVar.j1.f();
                break;
            case 2:
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 1, mebVar.B1, false, false);
                break;
            case 3:
                ij7.s1(mebVar.a).I3("stickers", mebVar.B1, 1, null);
                break;
            default:
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 1, mebVar.B1, false, false);
                break;
        }
    }
}
