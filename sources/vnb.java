// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vnb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iob b;

    public /* synthetic */ vnb(iob iobVar, byte b) {
        this.a = b;
        this.b = iobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iob iobVar = this.b;
        switch (b) {
            case 0:
                iobVar.m1.f();
                break;
            case 1:
                iobVar.m1.f();
                break;
            case 2:
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 1, iobVar.E1, false, false);
                break;
            case 3:
                pq7.v1(iobVar.a).M3("stickers", iobVar.E1, 1, null);
                break;
            default:
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 1, iobVar.E1, false, false);
                break;
        }
    }
}
