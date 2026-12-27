// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z24 extends xh6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z24(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // xh6, mo9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((b34) obj).m3 = true;
                break;
            case 1:
                ((i94) obj).j0 = true;
                break;
            case 4:
                ((pia) obj).B1 = true;
                break;
        }
    }

    @Override // xh6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((b34) obj).m3 = false;
                break;
            case 1:
                ((i94) obj).j0 = false;
                break;
            case 2:
                ((k74) obj).Q.j0 = false;
                break;
            case 3:
                ((eha) obj).R.B1 = false;
                break;
            case 4:
                ((pia) obj).B1 = false;
                break;
            default:
                ((eha) obj).R.B1 = false;
                break;
        }
    }
}
