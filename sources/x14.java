// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x14 extends wg6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x14(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // wg6, yn9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((z14) obj).n3 = true;
                break;
            case 1:
                ((i84) obj).j0 = true;
                break;
            case 4:
                ((iia) obj).B1 = true;
                break;
        }
    }

    @Override // wg6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((z14) obj).n3 = false;
                break;
            case 1:
                ((i84) obj).j0 = false;
                break;
            case 2:
                ((k64) obj).Q.j0 = false;
                break;
            case 3:
                ((wga) obj).R.B1 = false;
                break;
            case 4:
                ((iia) obj).B1 = false;
                break;
            default:
                ((wga) obj).R.B1 = false;
                break;
        }
    }
}
