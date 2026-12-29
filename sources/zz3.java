// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zz3 extends zb6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // zb6, yh9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((b04) obj).m3 = true;
                break;
            case 1:
                ((u54) obj).j0 = true;
                break;
            case 4:
                ((qba) obj).B1 = true;
                break;
        }
    }

    @Override // zb6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((b04) obj).m3 = false;
                break;
            case 1:
                ((u54) obj).j0 = false;
                break;
            case 2:
                ((n34) obj).R.j0 = false;
                break;
            case 3:
                ((faa) obj).R.B1 = false;
                break;
            case 4:
                ((qba) obj).B1 = false;
                break;
            default:
                ((faa) obj).R.B1 = false;
                break;
        }
    }
}
