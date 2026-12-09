// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zbd implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zbd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                bcd bcdVar = (bcd) obj2;
                if (((i36) obj) == i36.d && ((b = bcdVar.s) == 2 || b == 3)) {
                    bcdVar.s = (byte) 1;
                }
                bcdVar.h.run();
                break;
            default:
                ((yh3) obj2).k0(true);
                break;
        }
    }
}
