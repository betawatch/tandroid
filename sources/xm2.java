// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xm2 extends ie9 {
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

    @Override // ie9
    public final int b() {
        switch (this.c) {
            case 0:
                return vm2.a().size();
            default:
                return ((kb7) this.f).N.size();
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ym2 ym2Var = (ym2) ef9Var.a;
                vm2 vm2Var = (vm2) vm2.a().get(i);
                boolean z = i == ym2Var.s;
                ym2Var.setDrawable(new wm2(vm2Var, false));
                ym2Var.b(vm2Var.equals(((zm2) callback).b), z);
                ym2Var.s = i;
                break;
            default:
                kb7 kb7Var = (kb7) callback;
                ArrayList arrayList = kb7Var.N;
                k97 k97Var = (k97) arrayList.get((b() - 1) - i);
                qd2 qd2Var = (qd2) ef9Var.a;
                f97 j = kb7Var.j(k97Var);
                qd2Var.setInvalidatesParent(j != null);
                qd2Var.w3(k97Var, j, false, false, false, false);
                if (!kb7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !k97Var.o5()) {
                    kb7Var.Q = qd2Var;
                    Point point = ul.q;
                    qd2Var.y3(point.x, point.y);
                    kb7Var.R = k97Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ym2 ym2Var = new ym2((Activity) context);
                ym2Var.setLayoutParams(new qe9(ul.M(46.0f), ul.M(56.0f)));
                ym2Var.setBackground(svb.f0(553648127, 1, -1));
                return new md9(ym2Var);
            default:
                kb7 kb7Var = (kb7) this.f;
                jb7 jb7Var = new jb7(kb7Var, context, kb7Var.c, (nvb) this.e);
                jb7Var.setDelegate(new zj5((byte) 22));
                return new md9(jb7Var);
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                ym2 ym2Var = (ym2) ef9Var.a;
                ((un4) this.e).a(ym2Var);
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

    @Override // ie9
    public final void z(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                un4 un4Var = (un4) this.e;
                un4Var.d.remove((ym2) ef9Var.a);
                break;
        }
    }
}
