// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ws6 extends vq6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ r4b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws6(ys6 ys6Var, Context context, byte b) {
        super(ys6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ys6Var;
                super(ys6Var.y0, context);
                break;
            default:
                this.f = ys6Var;
                break;
        }
    }

    @Override // vq6
    public final boolean a() {
        byte b = this.e;
        r4b r4bVar = this.f;
        switch (b) {
            case 0:
                return ((ys6) r4bVar).o0;
            case 1:
                return ((ys6) r4bVar).o0;
            default:
                return ((ur6) r4bVar).Q;
        }
    }

    @Override // vq6
    public final boolean b() {
        byte b = this.e;
        r4b r4bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    ys6 ys6Var = (ys6) r4bVar;
                    if (ys6Var.e0 <= 0 || ys6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                ys6 ys6Var2 = (ys6) r4bVar;
                if (isClickable() && getVisibility() == 0 && !ys6Var2.j0) {
                    ws6 ws6Var = ys6Var2.w;
                    if ((ws6Var == null || ws6Var.getVisibility() == 8) && !ys6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ur6 ur6Var = (ur6) r4bVar;
                    if (ur6Var.T <= 0 || ur6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws6(ur6 ur6Var, Context context) {
        super(ur6Var.e0, context);
        this.e = (byte) 2;
        this.f = ur6Var;
    }
}
