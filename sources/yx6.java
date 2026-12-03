// default package

import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yx6 {
    public long b;
    public final ff9 c;
    public final lmf f;
    public BasePendingResult k;
    public BasePendingResult l;
    public final Set m = DesugarCollections.synchronizedSet(new HashSet());
    public final ji6 a = new ji6("MediaQueue", null);
    public ArrayList d = new ArrayList();
    public final SparseIntArray e = new SparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayDeque h = new ArrayDeque(20);
    public final le9 i = new le9(Looper.getMainLooper(), (byte) 3);
    public final yy3 j = new yy3(this, 4);

    public yx6(ff9 ff9Var) {
        this.c = ff9Var;
        ff9Var.p(new kmf(this, (byte) 1));
        this.f = new lmf(this);
        this.b = d();
        c();
    }

    public static /* bridge */ /* synthetic */ void a(yx6 yx6Var) {
        SparseIntArray sparseIntArray = yx6Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < yx6Var.d.size(); i++) {
            sparseIntArray.put(((Integer) yx6Var.d.get(i)).intValue(), i);
        }
    }

    public final void b() {
        h();
        this.d.clear();
        this.e.clear();
        this.f.evictAll();
        this.g.clear();
        this.i.removeCallbacks(this.j);
        this.h.clear();
        BasePendingResult basePendingResult = this.l;
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.c();
            this.k = null;
        }
        f();
        e();
    }

    public final void c() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        v2f.e("Must be called from the main thread.");
        if (this.b == 0 || (basePendingResult = this.l) != null) {
            return;
        }
        if (basePendingResult != null) {
            basePendingResult.c();
            this.l = null;
        }
        BasePendingResult basePendingResult3 = this.k;
        if (basePendingResult3 != null) {
            basePendingResult3.c();
            this.k = null;
        }
        ff9 ff9Var = this.c;
        ff9Var.getClass();
        v2f.e("Must be called from the main thread.");
        if (ff9Var.w()) {
            ihd ihdVar = new ihd(ff9Var);
            ff9.x(ihdVar);
            basePendingResult2 = ihdVar;
        } else {
            basePendingResult2 = ff9.t();
        }
        this.l = basePendingResult2;
        basePendingResult2.i(new tgf(this, (byte) 0));
    }

    public final long d() {
        g47 e = this.c.e();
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

    public final void e() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void f() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void g() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public final void h() {
        synchronized (this.m) {
            Iterator it = this.m.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }
}
