// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wm2 extends of9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ wm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // of9
    public final int b() {
        switch (this.c) {
            case 0:
                return um2.a().size();
            default:
                return ((vc7) this.f).Q.size();
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                xm2 xm2Var = (xm2) kg9Var.a;
                um2 um2Var = (um2) um2.a().get(i);
                boolean z = i == xm2Var.s;
                xm2Var.setDrawable(new vm2(um2Var, false));
                xm2Var.b(um2Var.equals(((ym2) callback).b), z);
                xm2Var.s = i;
                break;
            default:
                vc7 vc7Var = (vc7) callback;
                ArrayList arrayList = vc7Var.Q;
                xa7 xa7Var = (xa7) arrayList.get((b() - 1) - i);
                od2 od2Var = (od2) kg9Var.a;
                ra7 j = vc7Var.j(xa7Var);
                od2Var.setInvalidatesParent(j != null);
                od2Var.M3(xa7Var, j, false, false, false);
                if (!vc7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !xa7Var.C5()) {
                    vc7Var.T = od2Var;
                    Point point = nm.q;
                    od2Var.P3(point.x, point.y);
                    vc7Var.U = xa7Var.j1();
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                xm2 xm2Var = new xm2((Activity) context);
                xm2Var.setLayoutParams(new wf9(nm.M(46.0f), nm.M(56.0f)));
                xm2Var.setBackground(aje.d0(553648127, 1, -1));
                return new ue9(xm2Var);
            default:
                vc7 vc7Var = (vc7) this.f;
                uc7 uc7Var = new uc7(vc7Var, context, vc7Var.c, (wie) this.e);
                uc7Var.setDelegate(new g8h());
                return new ue9(uc7Var);
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                xm2 xm2Var = (xm2) kg9Var.a;
                ((ip4) this.e).a(xm2Var);
                int i = xm2Var.s;
                if (i >= 0 && i < um2.a().size()) {
                    um2 um2Var = (um2) um2.a().get(xm2Var.s);
                    xm2Var.setDrawable(new vm2(um2Var, false));
                    xm2Var.b(um2Var.equals(((ym2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final void z(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                ip4 ip4Var = (ip4) this.e;
                ip4Var.d.remove((xm2) kg9Var.a);
                break;
        }
    }
}
