// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vsb extends zsb {
    public int d;

    @Override // zsb
    public final int a(itb itbVar, btb btbVar, usb usbVar, int i, boolean z) {
        return Math.max(0, this.a - usbVar.a(btbVar, i));
    }

    @Override // zsb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // zsb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // zsb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
