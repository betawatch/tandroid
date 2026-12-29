// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xm2 extends gh9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ xm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // gh9
    public final int b() {
        switch (this.c) {
            case 0:
                return vm2.a().size();
            default:
                return ((be7) this.f).Q.size();
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ym2 ym2Var = (ym2) ci9Var.a;
                vm2 vm2Var = (vm2) vm2.a().get(i);
                boolean z = i == ym2Var.s;
                ym2Var.setDrawable(new wm2(vm2Var, false));
                ym2Var.b(vm2Var.equals(((zm2) callback).b), z);
                ym2Var.s = i;
                break;
            default:
                be7 be7Var = (be7) callback;
                ArrayList arrayList = be7Var.Q;
                dc7 dc7Var = (dc7) arrayList.get((b() - 1) - i);
                pd2 pd2Var = (pd2) ci9Var.a;
                xb7 j = be7Var.j(dc7Var);
                pd2Var.setInvalidatesParent(j != null);
                pd2Var.O3(dc7Var, j, false, false, false);
                if (!be7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !dc7Var.D5()) {
                    be7Var.T = pd2Var;
                    Point point = nm.q;
                    pd2Var.R3(point.x, point.y);
                    be7Var.U = dc7Var.j1();
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ym2 ym2Var = new ym2((Activity) context);
                ym2Var.setLayoutParams(new oh9(nm.M(46.0f), nm.M(56.0f)));
                ym2Var.setBackground(yle.d0(553648127, 1, -1));
                return new mg9(ym2Var);
            default:
                be7 be7Var = (be7) this.f;
                ae7 ae7Var = new ae7(be7Var, context, be7Var.c, (ule) this.e);
                ae7Var.setDelegate(new ach());
                return new mg9(ae7Var);
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                ym2 ym2Var = (ym2) ci9Var.a;
                ((jp4) this.e).a(ym2Var);
                int i = ym2Var.s;
                if (i >= 0 && i < vm2.a().size()) {
                    vm2 vm2Var = (vm2) vm2.a().get(ym2Var.s);
                    ym2Var.setDrawable(new wm2(vm2Var, false));
                    ym2Var.b(vm2Var.equals(((zm2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final void z(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                jp4 jp4Var = (jp4) this.e;
                jp4Var.d.remove((ym2) ci9Var.a);
                break;
        }
    }
}
