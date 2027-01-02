// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vw3 extends j66 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vw3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // j66, v89
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((xw3) obj).m3 = true;
                break;
            case 1:
                ((d24) obj).j0 = true;
                break;
            case 4:
                ((d1a) obj).B1 = true;
                break;
        }
    }

    @Override // j66
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((xw3) obj).m3 = false;
                break;
            case 1:
                ((d24) obj).j0 = false;
                break;
            case 2:
                ((d04) obj).R.j0 = false;
                break;
            case 3:
                ((uz9) obj).R.B1 = false;
                break;
            case 4:
                ((d1a) obj).B1 = false;
                break;
            default:
                ((uz9) obj).R.B1 = false;
                break;
        }
    }
}
