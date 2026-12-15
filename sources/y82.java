// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y82 extends dg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 0;
    }

    @Override // jg9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // jg9
    public final void f() {
        super.f();
        this.f.e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        Object obj;
        if (fh9Var.f != 0) {
            return;
        }
        z99 z99Var = (z99) fh9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof da9) {
                    return;
                }
                da9 da9Var = (da9) obj;
                z99Var.a(da9Var, this.e, z);
                z99Var.d.a(this.f.N.contains(Integer.valueOf(da9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof da9) {
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View z99Var;
        Context context = this.c;
        if (i == 0) {
            z99Var = new z99(this.f.c, context, false);
        } else if (i != 1) {
            z99Var = new View(context);
            z99Var.setTag(-33024);
        } else {
            z99Var = new View(context);
            z99Var.setLayoutParams(new rg9(-1, bm.M(56.0f)));
            z99Var.setTag(-33024);
        }
        return new of9(z99Var);
    }
}
