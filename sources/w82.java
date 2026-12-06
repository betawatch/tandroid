// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w82 extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ y82 f;

    public w82(y82 y82Var, Context context) {
        this.f = y82Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    @Override // ie9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // ie9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        Object obj;
        if (ef9Var.f != 0) {
            return;
        }
        y79 y79Var = (y79) ef9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof c89) {
                    return;
                }
                c89 c89Var = (c89) obj;
                y79Var.a(c89Var, this.e, z);
                y79Var.d.a(this.f.N.contains(Integer.valueOf(c89Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof c89) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View y79Var;
        Context context = this.c;
        if (i == 0) {
            y79Var = new y79(this.f.c, context, false);
        } else if (i != 1) {
            y79Var = new View(context);
            y79Var.setTag(-33024);
        } else {
            y79Var = new View(context);
            y79Var.setLayoutParams(new qe9(-1, ul.M(56.0f)));
            y79Var.setTag(-33024);
        }
        return new md9(y79Var);
    }
}
