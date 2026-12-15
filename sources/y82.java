// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y82 extends fg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    @Override // lg9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // lg9
    public final void f() {
        super.f();
        this.f.e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        Object obj;
        if (hh9Var.f != 0) {
            return;
        }
        ba9 ba9Var = (ba9) hh9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof fa9) {
                    return;
                }
                fa9 fa9Var = (fa9) obj;
                ba9Var.a(fa9Var, this.e, z);
                ba9Var.d.a(this.f.N.contains(Integer.valueOf(fa9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof fa9) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ba9Var;
        Context context = this.c;
        if (i == 0) {
            ba9Var = new ba9(this.f.c, context, false);
        } else if (i != 1) {
            ba9Var = new View(context);
            ba9Var.setTag(-33024);
        } else {
            ba9Var = new View(context);
            ba9Var.setLayoutParams(new tg9(-1, bm.M(56.0f)));
            ba9Var.setTag(-33024);
        }
        return new qf9(ba9Var);
    }
}
