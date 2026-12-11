// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y82 extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    @Override // df9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // df9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        Object obj;
        if (zf9Var.f != 0) {
            return;
        }
        u89 u89Var = (u89) zf9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof y89) {
                    return;
                }
                y89 y89Var = (y89) obj;
                u89Var.a(y89Var, this.e, z);
                u89Var.d.a(this.f.N.contains(Integer.valueOf(y89Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof y89) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View u89Var;
        Context context = this.c;
        if (i == 0) {
            u89Var = new u89(this.f.c, context, false);
        } else if (i != 1) {
            u89Var = new View(context);
            u89Var.setTag(-33024);
        } else {
            u89Var = new View(context);
            u89Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
            u89Var.setTag(-33024);
        }
        return new ie9(u89Var);
    }
}
