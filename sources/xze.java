// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xze extends hn6 {
    public static final eb4[] w = {m08.c};
    public static final esf x = esf.c;
    public final Context d;
    public final vlb e;
    public final urf f;
    public final bec h;
    public boolean n;
    public boolean r;
    public nsf s;

    public xze(gl7 gl7Var, vlb vlbVar, urf urfVar, bec becVar) {
        super((byte) 1);
        this.n = true;
        r4f.i(gl7Var, "MlKitContext can not be null");
        r4f.i(vlbVar, "SubjectSegmenterOptions can not be null");
        this.d = gl7Var.b();
        this.e = vlbVar;
        this.f = urfVar;
        this.h = becVar;
    }

    @Override // us2
    public final synchronized void d() {
        rsf psfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((rl7) Tasks.await(new wd4(this.d, wd4.p, po.g, f45.c).f(new gif(w, (byte) 1)).addOnFailureListener(new jjd()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                m08.b(this.d, w);
                this.r = true;
            }
            i(pif.c, elapsedRealtime);
            throw new hl7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            nsf nsfVar = this.s;
            if (nsfVar == null) {
                IBinder b = dv3.c(this.d, dv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = qsf.a;
                if (b == null) {
                    psfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    psfVar = queryLocalInterface instanceof rsf ? (rsf) queryLocalInterface : new psf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                px7 px7Var = new px7(this.d);
                this.e.getClass();
                vlb vlbVar = this.e;
                nsfVar = ((psf) psfVar).Z(px7Var, new xsf(false, vlbVar.a, vlbVar.b, false, vlbVar.c));
                this.s = nsfVar;
            }
            try {
                nsfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(nsfVar.c);
                nsfVar.V(obtain, 1);
                i(pif.b, elapsedRealtime);
            } catch (RemoteException e2) {
                i(pif.d, elapsedRealtime);
                throw new hl7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(pif.f, elapsedRealtime);
            throw new hl7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // us2
    public final synchronized void e() {
        try {
            try {
                nsf nsfVar = this.s;
                if (nsfVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(nsfVar.c);
                    nsfVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            urf urfVar = this.f;
            sif sifVar = sif.R4;
            urfVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (urfVar.d(sifVar, elapsedRealtime)) {
                urfVar.i.put(sifVar, Long.valueOf(elapsedRealtime));
                ng4 ng4Var = new ng4();
                ng4Var.c = yhf.b;
                pvb.c(1, new je1(urfVar, new jy(ng4Var, 0), sifVar, urfVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // hn6
    public final Object h(su5 su5Var) {
        tlb tlbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            nsf nsfVar = this.s;
            r4f.h(nsfVar);
            hsf hsfVar = new hsf(-1, su5Var.b, su5Var.c, SystemClock.elapsedRealtime(), k5e.a(su5Var.d));
            Bitmap bitmap = su5Var.a;
            r4f.h(bitmap);
            try {
                vsf Z = nsfVar.Z(new px7(bitmap), hsfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        tsf tsfVar = (tsf) obj;
                        float[] fArr = tsfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new slb(tsfVar.b, tsfVar.c, tsfVar.d, tsfVar.e, tsfVar.f));
                    }
                }
                j(pif.b, elapsedRealtime, this.n, su5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                tlbVar = new tlb(arrayList);
            } catch (RemoteException e) {
                j(pif.e, elapsedRealtime, this.n, su5Var, null);
                throw new hl7("Failed to run thin subject segmenter.", e);
            }
        }
        return tlbVar;
    }

    public final void i(pif pifVar, long j) {
        this.f.b(new p30(j, this, pifVar), sif.P4);
    }

    public final void j(pif pifVar, long j, boolean z, su5 su5Var, vsf vsfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new zqc(this, elapsedRealtime, pifVar, z, su5Var, vsfVar), sif.Q4);
        g0e g0eVar = new g0e((byte) 4);
        g0eVar.d = this.e.a();
        g0eVar.b = pifVar;
        g0eVar.c = Boolean.valueOf(z);
        l5e l5eVar = new l5e(g0eVar);
        sif sifVar = sif.b;
        pvb.c(1, new xgf(this.f, l5eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        bec becVar = this.h;
        short s = pifVar.a;
        synchronized (becVar) {
            AtomicLong atomicLong = (AtomicLong) becVar.c;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) becVar.c).get() > 1800000) {
                ((wd4) becVar.b).i(new asb(0, Arrays.asList(new yk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2((Object) becVar, elapsedRealtime2, (byte) 12));
            }
        }
    }
}
