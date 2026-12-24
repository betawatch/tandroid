// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x52 extends cjd {
    public final /* synthetic */ byte x;
    public final /* synthetic */ to9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(i11 i11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = i11Var;
    }

    @Override // cjd
    public final void a(int i, Object obj) {
        byte b = this.x;
        to9 to9Var = this.y;
        switch (b) {
            case 0:
                oy2 oy2Var = ((y52) ((i11) to9Var).f).R;
                if (oy2Var != null) {
                    oy2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((bkd) to9Var).d.N0(this, obj, i);
                break;
            default:
                ((ckd) to9Var).I.presentFragment(new hbc(obj, null, true));
                break;
        }
    }

    @Override // cjd
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((bkd) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x52(to9 to9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = to9Var;
    }
}
