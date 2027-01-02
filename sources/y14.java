// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y14 implements Runnable {
    public String a;
    public int b;
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList(0);
    public final ArrayList s = new ArrayList(0);
    public final LongSparseArray w = new LongSparseArray(0);
    public final /* synthetic */ z14 x;

    public y14(z14 z14Var) {
        this.x = z14Var;
    }

    public final void a(Runnable runnable, boolean z) {
        String[] H0 = pm.H0();
        ut6.e0(this.x.U.g1).d2(false, H0.length == 0 ? "" : H0[0], this.a, new w42((Object) this, z, (Object) runnable, (byte) 1), z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        z14 z14Var = this.x;
        d24 d24Var = z14Var.U;
        if (TextUtils.isEmpty(z14Var.R)) {
            d89 adapter = d24Var.H0.getAdapter();
            w14 w14Var = d24Var.C0;
            if (adapter != w14Var) {
                d24Var.H0.setAdapter(w14Var);
            }
            z14Var.f();
            return;
        }
        byte b = 1;
        int i = z14Var.Q + 1;
        z14Var.Q = i;
        this.b = i;
        this.a = z14Var.R;
        z14Var.H = false;
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.w.clear();
        d24Var.K0.d(true);
        if ("premium".equalsIgnoreCase(this.a)) {
            Utilities.C(new c04(this, b), new x14(this, b));
        } else {
            Utilities.C(new c04(this, b), new x14(this, (byte) 2), new x14(this, (byte) 3), new x14(this, (byte) 4), new x14(this, (byte) 5), new x14(this, (byte) 6), new x14(this, (byte) 7));
        }
    }
}
