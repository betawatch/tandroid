// default package

import android.net.Uri;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y57 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f = new z57();
    public Object g = new c67();
    public Object h = Collections.EMPTY_LIST;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public y57() {
        vv4 vv4Var = t06.b;
        this.i = tq9.e;
        this.l = new e67();
        this.m = h67.d;
        this.a = -9223372036854775807L;
    }

    public static /* bridge */ /* synthetic */ void b(y57 y57Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) y57Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) y57Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) y57Var.d).get(i)).intValue(), i);
        }
    }

    public final l67 a() {
        g67 g67Var;
        c67 c67Var = (c67) this.g;
        i4h.q(c67Var.b == null || c67Var.a != null);
        Uri uri = (Uri) this.e;
        if (uri != null) {
            String str = (String) this.c;
            c67 c67Var2 = (c67) this.g;
            g67Var = new g67(uri, str, c67Var2.a != null ? new d67(c67Var2) : null, (x57) this.j, (List) this.h, (String) this.d, (t06) this.i, this.a);
        } else {
            g67Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        z57 z57Var = (z57) this.f;
        z57Var.getClass();
        b67 b67Var = new b67(z57Var);
        e67 e67Var = (e67) this.l;
        e67Var.getClass();
        f67 f67Var = new f67(e67Var);
        t67 t67Var = (t67) this.k;
        if (t67Var == null) {
            t67Var = t67.M;
        }
        return new l67(str3, b67Var, g67Var, f67Var, t67Var, (h67) this.m);
    }

    public final void c() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((vmh) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((lq9) this.i).removeCallbacks((u34) this.j);
        ((ArrayDeque) this.h).clear();
        BasePendingResult basePendingResult = (BasePendingResult) this.l;
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = (BasePendingResult) this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.c();
            this.k = null;
        }
        g();
        f();
    }

    public final void d() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        g4h.e("Must be called from the main thread.");
        if (this.a == 0 || (basePendingResult = (BasePendingResult) this.l) != null) {
            return;
        }
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult3 = (BasePendingResult) this.k;
        if (basePendingResult3 != null) {
            basePendingResult3.c();
            this.k = null;
        }
        fr9 fr9Var = (fr9) this.c;
        fr9Var.getClass();
        g4h.e("Must be called from the main thread.");
        if (fr9Var.w()) {
            cif cifVar = new cif(fr9Var);
            fr9.x(cifVar);
            basePendingResult2 = cifVar;
        } else {
            basePendingResult2 = fr9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new ehh(this, (byte) 0));
    }

    public final long e() {
        ld7 e = ((fr9) this.c).e();
        if (e == null) {
            return 0L;
        }
        MediaInfo mediaInfo = e.a;
        int i = mediaInfo == null ? -1 : mediaInfo.b;
        int i2 = e.e;
        int i3 = e.f;
        int i4 = e.x;
        if (i2 == 1) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        return 0L;
                    }
                } else if (i != 2) {
                    return 0L;
                }
            }
            if (i4 == 0) {
                return 0L;
            }
        }
        return e.b;
    }

    public final void f() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void g() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void h() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void i() {
        synchronized (((Set) this.m)) {
            Iterator it = ((Set) this.m).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }
}
