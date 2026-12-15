// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements g62, vd, yl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;

    public /* synthetic */ z72(zmc zmcVar, byte b) {
        this.a = b;
        this.b = zmcVar;
    }

    @Override // yl7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new bq8(messageMedia));
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        zmc zmcVar = this.b;
        switch (b) {
            case 1:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                zmcVar.a(deVar.h(i, true, true));
                break;
        }
    }
}
