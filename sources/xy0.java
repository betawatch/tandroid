// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xy0 extends sb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public xy0(h32 h32Var, Context context) {
        this.c = (byte) 1;
        this.f = h32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // bc9
    public final void B(dc9 dc9Var) {
        switch (this.c) {
            case 0:
                ((sb9) this.e).B(new wy0(this, dc9Var));
                break;
            default:
                super.B(dc9Var);
                break;
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                return ((sb9) this.e).D(yc9Var);
            default:
                return yc9Var.f == 0;
        }
    }

    @Override // bc9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sb9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // bc9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                zy0 zy0Var = (zy0) this.f;
                if (i == (zy0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((sb9) this.e).d(i - (!zy0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                zy0 zy0Var = (zy0) callback;
                if (i != (zy0Var.F1 ? b() - 1 : 0)) {
                    ((sb9) obj).t(yc9Var, i - (!zy0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                u0d u0dVar = (u0d) yc9Var.a;
                u0dVar.d(1, false, false);
                u0dVar.setSize(((h32) callback).K);
                u0dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new db9(new sb((zy0) this.f, context)) : ((sb9) this.e).x(viewGroup, i);
            default:
                g32 g32Var = new g32(this, context);
                g32Var.b = false;
                return new db9(g32Var);
        }
    }

    public xy0(zy0 zy0Var, sb9 sb9Var, Context context) {
        this.c = (byte) 0;
        this.f = zy0Var;
        this.e = sb9Var;
        this.d = context;
    }
}
