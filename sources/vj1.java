// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vj1 extends krf {
    public final Activity a;
    public final int b;
    public final int c;
    public final ave d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ wj1 f;

    public vj1(wj1 wj1Var, Activity activity, int i, long j, int i2, ave aveVar) {
        this.f = wj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = aveVar;
        i();
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // krf
    public final View d(int i) {
        return new uj1(this.f, this.a, i, this.b, this.c, new ze((Object) this, i, (byte) 14), this.d);
    }

    @Override // krf
    public final int e() {
        return this.e.size();
    }

    @Override // krf
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : md6.M0(2131747953, null) : md6.M0(2131747954, null);
    }

    @Override // krf
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((zef) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        wj1 wj1Var = this.f;
        if (!wj1Var.r.isEmpty()) {
            arrayList.add(zef.F(1));
        }
        if (wj1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(zef.F(0));
    }
}
