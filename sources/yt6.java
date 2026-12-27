// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yt6 extends vr6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ i5b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt6(au6 au6Var, Context context, byte b) {
        super(au6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = au6Var;
                super(au6Var.y0, context);
                break;
            default:
                this.f = au6Var;
                break;
        }
    }

    @Override // vr6
    public final boolean a() {
        byte b = this.e;
        i5b i5bVar = this.f;
        switch (b) {
            case 0:
                return ((au6) i5bVar).o0;
            case 1:
                return ((au6) i5bVar).o0;
            default:
                return ((ws6) i5bVar).Q;
        }
    }

    @Override // vr6
    public final boolean b() {
        byte b = this.e;
        i5b i5bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    au6 au6Var = (au6) i5bVar;
                    if (au6Var.e0 <= 0 || au6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                au6 au6Var2 = (au6) i5bVar;
                if (isClickable() && getVisibility() == 0 && !au6Var2.j0) {
                    yt6 yt6Var = au6Var2.w;
                    if ((yt6Var == null || yt6Var.getVisibility() == 8) && !au6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    ws6 ws6Var = (ws6) i5bVar;
                    if (ws6Var.T <= 0 || ws6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt6(ws6 ws6Var, Context context) {
        super(ws6Var.e0, context);
        this.e = (byte) 2;
        this.f = ws6Var;
    }
}
