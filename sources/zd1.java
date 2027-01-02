// default package

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public zd1(yhg yhgVar, ae1 ae1Var, j37 j37Var, f37 f37Var) {
        this.a = (byte) 0;
        this.e = yhgVar;
        this.b = ae1Var;
        this.c = j37Var;
        this.d = f37Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        qui quiVar;
        vai vaiVar = (vai) this.b;
        xy xyVar = (xy) this.c;
        luh luhVar = (luh) this.d;
        String str2 = (String) this.e;
        m7g m7gVar = (m7g) xyVar.c;
        m7gVar.c = luhVar;
        c6i c6iVar = (c6i) m7gVar.b;
        if (c6iVar != null) {
            str = c6iVar.d;
            int i = rzh.a;
            if (str != null) {
            }
        }
        str = "NA";
        rlf rlfVar = new rlf();
        rlfVar.a = vaiVar.a;
        rlfVar.b = vaiVar.b;
        synchronized (vai.class) {
            quiVar = vai.j;
            if (quiVar == null) {
                od6 a = wph.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    k5 k5Var = um2.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                quiVar = hsi.m(i3, objArr);
                vai.j = quiVar;
            }
        }
        rlfVar.e = quiVar;
        rlfVar.h = Boolean.TRUE;
        rlfVar.d = str;
        rlfVar.c = str2;
        rlfVar.f = vaiVar.f.isSuccessful() ? (String) vaiVar.f.getResult() : vaiVar.d.a();
        rlfVar.j = 10;
        rlfVar.k = Integer.valueOf(vaiVar.h);
        xyVar.d = rlfVar;
        vaiVar.c.a(xyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0026, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        String str;
        psg psgVar;
        bhi bhiVar = (bhi) this.b;
        xy xyVar = (xy) this.c;
        f6i f6iVar = (f6i) this.d;
        String str2 = (String) this.e;
        sq sqVar = (sq) xyVar.c;
        sqVar.b = f6iVar;
        fei feiVar = (fei) sqVar.a;
        if (feiVar != null) {
            str = feiVar.d;
            int i = xni.a;
            if (str != null) {
            }
        }
        str = "NA";
        rlf rlfVar = new rlf();
        rlfVar.a = bhiVar.a;
        rlfVar.b = bhiVar.b;
        synchronized (bhi.class) {
            psgVar = bhi.k;
            if (psgVar == null) {
                od6 a = wph.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    k5 k5Var = um2.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                opg opgVar = xpg.f;
                psgVar = i3 == 0 ? psg.r : new psg(i3, objArr);
                bhi.k = psgVar;
            }
        }
        rlfVar.e = psgVar;
        rlfVar.h = Boolean.TRUE;
        rlfVar.d = str;
        rlfVar.c = str2;
        rlfVar.f = bhiVar.f.isSuccessful() ? (String) bhiVar.f.getResult() : bhiVar.d.a();
        rlfVar.j = 10;
        rlfVar.k = Integer.valueOf(bhiVar.h);
        xyVar.d = rlfVar;
        bhiVar.c.a(xyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r7.isEmpty() == false) goto L11;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        Task task;
        String str;
        crg crgVar;
        m9a m9aVar = null;
        int i = 0;
        switch (this.a) {
            case 0:
                be1 be1Var = (be1) ((yhg) this.e).b;
                j37 j37Var = (j37) this.c;
                ae1 ae1Var = (ae1) this.b;
                if (ae1Var != null) {
                    be1Var.T = true;
                    ae1Var.b.c(false);
                    be1Var.T = false;
                }
                if (j37Var.isEnabled() && j37Var.hasSubMenu()) {
                    ((f37) this.d).q(j37Var, null, 4);
                    return;
                }
                return;
            case 1:
                sag.h((View) this.b, (xag) this.c, (lq8) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 2:
                hpg hpgVar = (hpg) this.b;
                qx6 qx6Var = (qx6) this.c;
                qx6 qx6Var2 = (qx6) this.d;
                pa1 pa1Var = (pa1) this.e;
                grg grgVar = hpgVar.a;
                grgVar.getClass();
                dg6 dg6Var = grg.i;
                Set set = grgVar.b;
                if (new HashSet(set).isEmpty()) {
                    dg6Var.b("No need to prepare transfer without any callback", new Object[0]);
                    pa1Var.a();
                    return;
                }
                if (qx6Var.l != 1) {
                    dg6Var.b("No need to prepare transfer when transferring from local", new Object[0]);
                    pa1Var.a();
                    return;
                }
                pa9 a = grgVar.a();
                if (a == null || !a.h()) {
                    dg6Var.b("No need to prepare transfer when there is no media session", new Object[0]);
                    pa1Var.a();
                    return;
                }
                dg6Var.b("Prepare route transfer for changing endpoint", new Object[0]);
                if (qx6Var2.l == 0) {
                    kii.a(mei.k0);
                    b = 1;
                } else {
                    b = CastDevice.b(qx6Var2.s) == null ? (byte) 3 : (byte) 2;
                }
                grgVar.e = b;
                grgVar.g = pa1Var;
                dg6Var.b("notify transferring with type = %d", Integer.valueOf(b));
                Iterator it = new HashSet(set).iterator();
                while (it.hasNext()) {
                    a0i a0iVar = (a0i) it.next();
                    byte b2 = grgVar.e;
                    switch (a0iVar.a) {
                        case 0:
                            g5i.j.b("onTransferring with type = %d", Integer.valueOf(b2));
                            g5i g5iVar = (g5i) a0iVar.b;
                            g5iVar.i = true;
                            g5iVar.c();
                            ygi b3 = g5iVar.c.b(g5iVar.g);
                            mgi m = ngi.m(b3.d());
                            m.c();
                            ngi.v((ngi) m.b, b2);
                            b3.e((ngi) m.a());
                            g5iVar.a.a((ahi) b3.a(), jq7.G3);
                            break;
                        default:
                            eh8 eh8Var = new eh8(10);
                            ll2 ll2Var = (ll2) a0iVar.b;
                            eh8Var.c = Boolean.valueOf(((bkg) ll2Var.c).c == 2);
                            ll2.P(ll2Var, new vui(eh8Var));
                            kui R = ll2Var.R();
                            djg djgVar = new djg(new t10(b2));
                            djgVar.c = R.h;
                            R.c.add(djgVar);
                            break;
                    }
                }
                grgVar.h = null;
                c7i.e("Must be called from the main thread.");
                if (a.w()) {
                    a.g = new TaskCompletionSource();
                    pa9.k.b("create SessionState with cached mediaInfo and mediaStatus", new Object[0]);
                    MediaInfo d = a.d();
                    q17 e = a.e();
                    if (d != null && e != null) {
                        Boolean bool = Boolean.TRUE;
                        long a2 = a.a();
                        mv6 mv6Var = e.P;
                        double d2 = e.d;
                        if (Double.compare(d2, 2.0d) > 0 || Double.compare(d2, 0.5d) < 0) {
                            ld6.l("playbackRate must be between PLAYBACK_RATE_MIN and PLAYBACK_RATE_MAX");
                            return;
                        }
                        m9aVar = new m9a(new uu6(d, mv6Var, bool, a2, d2, e.w, e.I, null, null, null, null, 0L), null);
                    }
                    TaskCompletionSource taskCompletionSource = a.g;
                    if (m9aVar != null) {
                        taskCompletionSource.setResult(m9aVar);
                    } else {
                        taskCompletionSource.setException(new amg());
                    }
                    task = a.g.getTask();
                } else {
                    task = Tasks.forException(new amg());
                }
                task.addOnSuccessListener(new pqf((Object) grgVar, (byte) 7)).addOnFailureListener(new cla(grgVar, (byte) 18));
                grgVar.c.postDelayed(grgVar.d, 10000L);
                return;
            case 3:
                a();
                return;
            case 4:
                b();
                return;
            default:
                qri qriVar = (qri) this.b;
                xy xyVar = (xy) this.c;
                rii riiVar = (rii) this.d;
                String str2 = (String) this.e;
                s4f s4fVar = (s4f) xyVar.c;
                s4fVar.c = riiVar;
                zpi zpiVar = (zpi) s4fVar.b;
                if (zpiVar != null) {
                    str = zpiVar.d;
                    int i2 = hph.a;
                    if (str != null) {
                        break;
                    }
                }
                str = "NA";
                rlf rlfVar = new rlf();
                rlfVar.a = qriVar.a;
                rlfVar.b = qriVar.b;
                synchronized (qri.class) {
                    crgVar = qri.k;
                    if (crgVar == null) {
                        od6 a3 = wph.a(Resources.getSystem().getConfiguration());
                        Object[] objArr = new Object[4];
                        int i3 = 0;
                        while (i < a3.a.size()) {
                            Locale locale = a3.a.get(i);
                            k5 k5Var = um2.a;
                            String languageTag = locale.toLanguageTag();
                            languageTag.getClass();
                            int i4 = i3 + 1;
                            int length = objArr.length;
                            if (length < i4) {
                                int i5 = length + (length >> 1) + 1;
                                if (i5 < i4) {
                                    i5 = Integer.highestOneBit(i3) << 1;
                                }
                                if (i5 < 0) {
                                    i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                }
                                objArr = Arrays.copyOf(objArr, i5);
                            }
                            objArr[i3] = languageTag;
                            i++;
                            i3 = i4;
                        }
                        crgVar = nng.m(i3, objArr);
                        qri.k = crgVar;
                    }
                }
                rlfVar.e = crgVar;
                rlfVar.h = Boolean.TRUE;
                rlfVar.d = str;
                rlfVar.c = str2;
                rlfVar.f = qriVar.f.isSuccessful() ? (String) qriVar.f.getResult() : qriVar.d.a();
                rlfVar.j = 10;
                rlfVar.k = Integer.valueOf(qriVar.h);
                xyVar.d = rlfVar;
                qriVar.c.a(xyVar);
                return;
        }
    }

    public /* synthetic */ zd1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
