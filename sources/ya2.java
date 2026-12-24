// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ya2 extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ ab2 f;

    public ya2(ab2 ab2Var, Context context) {
        this.f = ab2Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // zo9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        Object obj;
        if (vp9Var.f != 0) {
            return;
        }
        qi9 qi9Var = (qi9) vp9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof ui9) {
                    return;
                }
                ui9 ui9Var = (ui9) obj;
                qi9Var.a(ui9Var, this.e, z);
                qi9Var.d.a(this.f.Q.contains(Integer.valueOf(ui9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof ui9) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View qi9Var;
        Context context = this.c;
        if (i == 0) {
            qi9Var = new qi9(this.f.c, context, false);
        } else if (i != 1) {
            qi9Var = new View(context);
            qi9Var.setTag(-33024);
        } else {
            qi9Var = new View(context);
            qi9Var.setLayoutParams(new hp9(-1, cn.M(56.0f)));
            qi9Var.setTag(-33024);
        }
        return new eo9(qi9Var);
    }
}
