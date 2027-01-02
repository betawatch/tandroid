// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w9f implements qy {
    public final int a;
    public final iv3 b;
    public final vq2 c;
    public final o9f d;
    public final asi e;
    public final ae3 f;
    public final ll2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ x9f j;

    public w9f(x9f x9fVar, int i, vq2 vq2Var, o9f o9fVar, asi asiVar, ae3 ae3Var, ll2 ll2Var, LogSessionId logSessionId) {
        this.j = x9fVar;
        this.a = i;
        this.b = (iv3) ((jv3) vq2Var.b.get(i)).a.get(0);
        this.c = vq2Var;
        this.d = o9fVar;
        this.e = asiVar;
        this.f = ae3Var;
        this.g = ll2Var;
        this.h = logSessionId;
    }

    @Override // qy
    public final void a(j74 j74Var) {
        this.j.c(j74Var);
    }

    public final void b(wo4 wo4Var) {
        wo4 wo4Var2;
        long j;
        int i;
        boolean z;
        String str = wo4Var.t;
        int b = nei.b(str);
        x9f x9fVar = this.j;
        yy6 yy6Var = x9fVar.d;
        m7g m7gVar = x9fVar.l;
        d7i.q(((ns9) ((SparseArray) m7gVar.c).get(b)) == null);
        SparseArray sparseArray = ((u9f) ((ArrayList) m7gVar.b).get(this.a)).a;
        String str2 = ojf.a;
        d7i.q(sparseArray.indexOfKey(b) >= 0);
        wo4 wo4Var3 = (wo4) sparseArray.get(b);
        boolean i2 = ch7.i(str);
        ll2 ll2Var = this.g;
        vq2 vq2Var = this.c;
        if (i2) {
            m7gVar.e0(1, new n50(wo4Var3, wo4Var, this.d, this.b, vq2Var.d.a, this.e, yy6Var, x9fVar.n, ll2Var, this.h));
            return;
        }
        if (ch7.m(str)) {
            boolean z2 = this.d.d == 1;
            nl2 nl2Var = wo4Var3.L;
            if (nl2Var == null || !nl2Var.f()) {
                nl2Var = nl2.h;
            }
            if (z2 && nl2.h(nl2Var)) {
                nl2Var = nl2.h;
            }
            vo4 a = wo4Var3.a();
            a.K = nl2Var;
            wo4Var2 = new wo4(a);
        } else {
            if (!ch7.k(str)) {
                throw j74.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            vo4 a2 = wo4Var.a();
            nl2 nl2Var2 = wo4Var.L;
            if (nl2Var2 == null || !nl2Var2.f()) {
                nl2Var2 = nl2.h;
            }
            a2.K = nl2Var2;
            wo4Var2 = new wo4(a2);
        }
        Context context = x9fVar.a;
        kfi kfiVar = vq2Var.c;
        xp5 xp5Var = vq2Var.d.b;
        el7 el7Var = x9fVar.n;
        d4b d4bVar = new d4b((Object) this, (byte) 15);
        wo4 wo4Var4 = wo4Var2;
        long j2 = x9fVar.g;
        ArrayList arrayList = (ArrayList) m7gVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((u9f) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                m7gVar.e0(i, new oof(context, wo4Var4, this.d, kfiVar, xp5Var, this.f, yy6Var, el7Var, d4bVar, ll2Var, j, z, x9fVar.t, this.h));
            }
        }
        z = false;
        m7gVar.e0(i, new oof(context, wo4Var4, this.d, kfiVar, xp5Var, this.f, yy6Var, el7Var, d4bVar, ll2Var, j, z, x9fVar.t, this.h));
    }

    @Override // qy
    public final void c(int i) {
        if (i <= 0) {
            a(j74.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            m7g m7gVar = this.j.l;
            ((u9f) ((ArrayList) m7gVar.b).get(this.a)).b = i;
        }
    }

    @Override // qy
    public final ks9 d(wo4 wo4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.G()) {
                return null;
            }
            final int b = nei.b(wo4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            d7i.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                m7g m7gVar = this.j.l;
                ArrayList arrayList = (ArrayList) m7gVar.b;
                d7i.p("Primary track can only be queried after all tracks are added.", m7gVar.G());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((u9f) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(wo4Var);
                }
            } else {
                e(b);
            }
            ns9 ns9Var = (ns9) ((SparseArray) this.j.l.c).get(b);
            if (ns9Var == null) {
                return null;
            }
            final t85 j = ns9Var.j(this.b, wo4Var, this.a);
            nv7 nv7Var = new nv7() { // from class: v9f
                @Override // nv7
                public final void c(iv3 iv3Var, long j2, wo4 wo4Var2, boolean z) {
                    w9f w9fVar = w9f.this;
                    int i2 = b;
                    t85 t85Var = j;
                    x9f x9fVar = w9fVar.j;
                    if (x9fVar.c) {
                        synchronized (x9fVar.k) {
                            if (((u9f) ((ArrayList) w9fVar.j.l.b).get(w9fVar.a)).a.size() <= 1 || i2 != 2) {
                                ((jv3) w9fVar.c.b.get(w9fVar.a)).getClass();
                                d7i.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                w9fVar.i += j2;
                                synchronized (w9fVar.j.p) {
                                    if (z) {
                                        w9fVar.j.x--;
                                    }
                                    x9f x9fVar2 = w9fVar.j;
                                    boolean z2 = x9fVar2.x == 0;
                                    long j3 = w9fVar.i;
                                    long j4 = x9fVar2.w;
                                    if (j3 > j4 || z2) {
                                        x9fVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < w9fVar.j.j.size(); i3++) {
                                            ((l7a) w9fVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    t85Var.c(iv3Var, j2, wo4Var2, z);
                }
            };
            HashMap hashMap = ((l7a) this.j.j.get(this.a)).h;
            d7i.f(b == 1 || b == 2);
            d7i.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), nv7Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ojf.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            m7g m7gVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) m7gVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((u9f) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) m7gVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, ns9Var).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        x9f x9fVar = this.j;
        m7g m7gVar = x9fVar.l;
        d7i.q(((ns9) ((SparseArray) m7gVar.c).get(i)) == null);
        xp5 xp5Var = this.c.b;
        int i2 = this.a;
        d7i.e("Gaps can not be transmuxed.", !((jv3) xp5Var.get(i2)).a());
        SparseArray sparseArray = ((u9f) ((ArrayList) m7gVar.b).get(i2)).a;
        String str = ojf.a;
        d7i.q(sparseArray.indexOfKey(i) >= 0);
        m7gVar.e0(i, new a34((wo4) sparseArray.get(i), this.d, x9fVar.n, this.g, x9fVar.g));
    }

    @Override // qy
    public final boolean g(int i, wo4 wo4Var) {
        boolean h;
        int b = nei.b(wo4Var.t);
        synchronized (this.j.k) {
            m7g m7gVar = this.j.l;
            int i2 = this.a;
            m7gVar.getClass();
            int b2 = nei.b(wo4Var.t);
            SparseArray sparseArray = ((u9f) ((ArrayList) m7gVar.b).get(i2)).a;
            d7i.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, wo4Var);
            if (this.j.l.G()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((u9f) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                el7 el7Var = this.j.n;
                if (el7Var.m != 2) {
                    d7i.p("The track count cannot be changed after adding track formats.", el7Var.d.size() == 0);
                    el7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, wo4Var);
            if (!h && nei.b(wo4Var.t) == 2) {
                el7 el7Var2 = this.j.n;
                float c = nei.c(wo4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    d7i.p("The additional rotation cannot be changed after adding track formats.", el7Var2.d.size() == 0 || el7Var2.r == round);
                    el7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                d7i.q(h == sparseBooleanArray.get(b));
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0139, code lost:
    
        if (r9.g == false) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i, wo4 wo4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        x9f x9fVar = this.j;
        boolean z4 = x9fVar.u;
        yy6 yy6Var = x9fVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = nei.b(wo4Var.t);
        if (!z6) {
            return true;
        }
        o9f o9fVar = this.d;
        int i2 = this.a;
        vq2 vq2Var = this.c;
        if (b == 1) {
            el7 el7Var = x9fVar.n;
            xp5 xp5Var = vq2Var.b;
            if (xp5Var.size() > 1 || ((jv3) xp5Var.get(i2)).a.d > 1) {
                return true;
            }
            xp5 xp5Var2 = vq2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= xp5Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((jv3) xp5Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || yy6Var.h()) {
                return true;
            }
            String str2 = o9fVar.b;
            if (str2 != null && !str2.equals(wo4Var.t)) {
                return true;
            }
            if ((o9fVar.b == null && !el7Var.d(wo4Var.t)) || !((iv3) ((jv3) xp5Var.get(i2)).a.get(0)).f.a.isEmpty() || !vq2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            el7 el7Var2 = x9fVar.n;
            xp5 xp5Var3 = vq2Var.b;
            if (xp5Var3.size() > 1 || ((jv3) xp5Var3.get(i2)).a.d > 1) {
                z = !vq2Var.e;
            } else {
                if (!yy6Var.b() && o9fVar.d == 0 && (((str = o9fVar.c) == null || str.equals(wo4Var.t) || str.equals(vo6.c(wo4Var))) && ((str != null || el7Var2.d(wo4Var.t) || el7Var2.d(vo6.c(wo4Var))) && wo4Var.I == 1.0f))) {
                    iv3 iv3Var = (iv3) ((jv3) xp5Var3.get(i2)).a.get(0);
                    vp5 vp5Var = new vp5(4);
                    vp5Var.d(iv3Var.f.b);
                    vp5Var.d(vq2Var.d.b);
                    da9 g = vp5Var.g();
                    if (g.isEmpty() || nei.c(wo4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                pu6 pu6Var = this.b.a;
                if (!z4) {
                    fu6 fu6Var = pu6Var.e;
                    if (fu6Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                d7i.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", wo4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            d7i.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", wo4Var);
            return z2;
        }
        return false;
    }

    @Override // qy
    public final void f(long j) {
    }
}
