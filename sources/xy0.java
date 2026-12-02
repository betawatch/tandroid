// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xy0 extends tb9 {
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

    @Override // cc9
    public final void B(ec9 ec9Var) {
        switch (this.c) {
            case 0:
                ((tb9) this.e).B(new wy0(this, ec9Var));
                break;
            default:
                super.B(ec9Var);
                break;
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                return ((tb9) this.e).D(zc9Var);
            default:
                return zc9Var.f == 0;
        }
    }

    @Override // cc9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((tb9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // cc9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                zy0 zy0Var = (zy0) this.f;
                if (i == (zy0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((tb9) this.e).d(i - (!zy0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                zy0 zy0Var = (zy0) callback;
                if (i != (zy0Var.F1 ? b() - 1 : 0)) {
                    ((tb9) obj).t(zc9Var, i - (!zy0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                v0d v0dVar = (v0d) zc9Var.a;
                v0dVar.d(1, false, false);
                v0dVar.setSize(((h32) callback).K);
                v0dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new eb9(new sb((zy0) this.f, context)) : ((tb9) this.e).x(viewGroup, i);
            default:
                g32 g32Var = new g32(this, context);
                g32Var.b = false;
                return new eb9(g32Var);
        }
    }

    public xy0(zy0 zy0Var, tb9 tb9Var, Context context) {
        this.c = (byte) 0;
        this.f = zy0Var;
        this.e = tb9Var;
        this.d = context;
    }
}
