// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                mebVar.m1.f();
                break;
            case 1:
                mebVar.m1.f();
                break;
            case 2:
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 1, mebVar.E1, false, false);
                break;
            case 3:
                mk7.w1(mebVar.a).M3("stickers", mebVar.E1, 1, null);
                break;
            default:
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 1, mebVar.E1, false, false);
                break;
        }
    }
}
