// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xlc implements my {
    public final int a;
    public final j04 b;
    public final av2 c;
    public final qlc d;
    public final pvf e;
    public final ui3 f;
    public final pp2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ ylc j;

    public xlc(ylc ylcVar, int i, av2 av2Var, qlc qlcVar, pvf pvfVar, ui3 ui3Var, pp2 pp2Var, LogSessionId logSessionId) {
        this.j = ylcVar;
        this.a = i;
        this.b = (j04) ((k04) av2Var.b.get(i)).a.get(0);
        this.c = av2Var;
        this.d = qlcVar;
        this.e = pvfVar;
        this.f = ui3Var;
        this.g = pp2Var;
        this.h = logSessionId;
    }

    @Override // my
    public final void a(td4 td4Var) {
        this.j.c(td4Var);
    }

    public final void b(ew4 ew4Var) {
        ew4 ew4Var2;
        long j;
        int i;
        boolean z;
        String str = ew4Var.t;
        int b = xnf.b(str);
        ylc ylcVar = this.j;
        p97 p97Var = ylcVar.d;
        zpa zpaVar = ylcVar.l;
        nif.q(((j9a) ((SparseArray) zpaVar.c).get(b)) == null);
        SparseArray sparseArray = ((vlc) ((ArrayList) zpaVar.b).get(this.a)).a;
        String str2 = ovc.a;
        nif.q(sparseArray.indexOfKey(b) >= 0);
        ew4 ew4Var3 = (ew4) sparseArray.get(b);
        boolean i2 = ns7.i(str);
        pp2 pp2Var = this.g;
        av2 av2Var = this.c;
        if (i2) {
            zpaVar.Y(1, new k50(ew4Var3, ew4Var, this.d, this.b, av2Var.d.a, this.e, p97Var, ylcVar.n, pp2Var, this.h));
            return;
        }
        if (ns7.m(str)) {
            boolean z2 = this.d.d == 1;
            rp2 rp2Var = ew4Var3.L;
            if (rp2Var == null || !rp2Var.f()) {
                rp2Var = rp2.h;
            }
            if (z2 && rp2.h(rp2Var)) {
                rp2Var = rp2.h;
            }
            dw4 a = ew4Var3.a();
            a.K = rp2Var;
            ew4Var2 = new ew4(a);
        } else {
            if (!ns7.k(str)) {
                throw td4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            dw4 a2 = ew4Var.a();
            rp2 rp2Var2 = ew4Var.L;
            if (rp2Var2 == null || !rp2Var2.f()) {
                rp2Var2 = rp2.h;
            }
            a2.K = rp2Var2;
            ew4Var2 = new ew4(a2);
        }
        Context context = ylcVar.a;
        jsf jsfVar = av2Var.c;
        uz5 uz5Var = av2Var.d.b;
        qw7 qw7Var = ylcVar.n;
        t6c t6cVar = new t6c((Object) this, (byte) 7);
        ew4 ew4Var4 = ew4Var2;
        long j2 = ylcVar.g;
        ArrayList arrayList = (ArrayList) zpaVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((vlc) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                zpaVar.Y(i, new p0d(context, ew4Var4, this.d, jsfVar, uz5Var, this.f, p97Var, qw7Var, t6cVar, pp2Var, j, z, ylcVar.t, this.h));
            }
        }
        z = false;
        zpaVar.Y(i, new p0d(context, ew4Var4, this.d, jsfVar, uz5Var, this.f, p97Var, qw7Var, t6cVar, pp2Var, j, z, ylcVar.t, this.h));
    }

    @Override // my
    public final void c(int i) {
        if (i <= 0) {
            a(td4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            zpa zpaVar = this.j.l;
            ((vlc) ((ArrayList) zpaVar.b).get(this.a)).b = i;
        }
    }

    @Override // my
    public final g9a d(ew4 ew4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.H()) {
                return null;
            }
            final int b = xnf.b(ew4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            nif.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                zpa zpaVar = this.j.l;
                ArrayList arrayList = (ArrayList) zpaVar.b;
                nif.p("Primary track can only be queried after all tracks are added.", zpaVar.H());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((vlc) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(ew4Var);
                }
            } else {
                e(b);
            }
            j9a j9aVar = (j9a) ((SparseArray) this.j.l.c).get(b);
            if (j9aVar == null) {
                return null;
            }
            final ng5 j = j9aVar.j(this.b, ew4Var, this.a);
            a78 a78Var = new a78() { // from class: wlc
                @Override // a78
                public final void c(j04 j04Var, long j2, ew4 ew4Var2, boolean z) {
                    xlc xlcVar = xlc.this;
                    int i2 = b;
                    ng5 ng5Var = j;
                    ylc ylcVar = xlcVar.j;
                    if (ylcVar.c) {
                        synchronized (ylcVar.k) {
                            if (((vlc) ((ArrayList) xlcVar.j.l.b).get(xlcVar.a)).a.size() <= 1 || i2 != 2) {
                                ((k04) xlcVar.c.b.get(xlcVar.a)).getClass();
                                nif.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                xlcVar.i += j2;
                                synchronized (xlcVar.j.p) {
                                    if (z) {
                                        xlcVar.j.x--;
                                    }
                                    ylc ylcVar2 = xlcVar.j;
                                    boolean z2 = ylcVar2.x == 0;
                                    long j3 = xlcVar.i;
                                    long j4 = ylcVar2.w;
                                    if (j3 > j4 || z2) {
                                        ylcVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < xlcVar.j.j.size(); i3++) {
                                            ((fpa) xlcVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ng5Var.c(j04Var, j2, ew4Var2, z);
                }
            };
            HashMap hashMap = ((fpa) this.j.j.get(this.a)).h;
            nif.f(b == 1 || b == 2);
            nif.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), a78Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ovc.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            zpa zpaVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) zpaVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((vlc) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) zpaVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, j9aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        ylc ylcVar = this.j;
        zpa zpaVar = ylcVar.l;
        nif.q(((j9a) ((SparseArray) zpaVar.c).get(i)) == null);
        uz5 uz5Var = this.c.b;
        int i2 = this.a;
        nif.e("Gaps can not be transmuxed.", !((k04) uz5Var.get(i2)).a());
        SparseArray sparseArray = ((vlc) ((ArrayList) zpaVar.b).get(i2)).a;
        String str = ovc.a;
        nif.q(sparseArray.indexOfKey(i) >= 0);
        zpaVar.Y(i, new e94((ew4) sparseArray.get(i), this.d, ylcVar.n, this.g, ylcVar.g));
    }

    @Override // my
    public final boolean g(int i, ew4 ew4Var) {
        boolean h;
        int b = xnf.b(ew4Var.t);
        synchronized (this.j.k) {
            zpa zpaVar = this.j.l;
            int i2 = this.a;
            zpaVar.getClass();
            int b2 = xnf.b(ew4Var.t);
            SparseArray sparseArray = ((vlc) ((ArrayList) zpaVar.b).get(i2)).a;
            nif.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, ew4Var);
            if (this.j.l.H()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((vlc) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                qw7 qw7Var = this.j.n;
                if (qw7Var.m != 2) {
                    nif.p("The track count cannot be changed after adding track formats.", qw7Var.d.size() == 0);
                    qw7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, ew4Var);
            if (!h && xnf.b(ew4Var.t) == 2) {
                qw7 qw7Var2 = this.j.n;
                float c = xnf.c(ew4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    nif.p("The additional rotation cannot be changed after adding track formats.", qw7Var2.d.size() == 0 || qw7Var2.r == round);
                    qw7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                nif.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, ew4 ew4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        ylc ylcVar = this.j;
        boolean z4 = ylcVar.u;
        p97 p97Var = ylcVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = xnf.b(ew4Var.t);
        if (!z6) {
            return true;
        }
        qlc qlcVar = this.d;
        int i2 = this.a;
        av2 av2Var = this.c;
        if (b == 1) {
            qw7 qw7Var = ylcVar.n;
            uz5 uz5Var = av2Var.b;
            if (uz5Var.size() > 1 || ((k04) uz5Var.get(i2)).a.d > 1) {
                return true;
            }
            uz5 uz5Var2 = av2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= uz5Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((k04) uz5Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || p97Var.c()) {
                return true;
            }
            String str2 = qlcVar.b;
            if (str2 != null && !str2.equals(ew4Var.t)) {
                return true;
            }
            if ((qlcVar.b == null && !qw7Var.d(ew4Var.t)) || !((j04) ((k04) uz5Var.get(i2)).a.get(0)).f.a.isEmpty() || !av2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            qw7 qw7Var2 = ylcVar.n;
            uz5 uz5Var3 = av2Var.b;
            if (uz5Var3.size() > 1 || ((k04) uz5Var3.get(i2)).a.d > 1) {
                z = !av2Var.e;
            } else {
                if (!p97Var.b() && qlcVar.d == 0 && (((str = qlcVar.c) == null || str.equals(ew4Var.t) || str.equals(mz6.c(ew4Var))) && ((str != null || qw7Var2.d(ew4Var.t) || qw7Var2.d(mz6.c(ew4Var))) && ew4Var.I == 1.0f))) {
                    j04 j04Var = (j04) ((k04) uz5Var3.get(i2)).a.get(0);
                    sz5 sz5Var = new sz5(4);
                    sz5Var.d(j04Var.f.b);
                    sz5Var.d(av2Var.d.b);
                    hp9 g = sz5Var.g();
                    if (g.isEmpty() || xnf.c(ew4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                g57 g57Var = this.b.a;
                if (!z4) {
                    w47 w47Var = g57Var.e;
                    if (w47Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                nif.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", ew4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            nif.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", ew4Var);
            return z2;
        }
        return false;
    }

    @Override // my
    public final void f(long j) {
    }
}
