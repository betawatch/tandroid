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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class woh extends op6 {
    public static final sc4[] w = {u28.c};
    public static final kl2 x = kl2.c;
    public final Context d;
    public final jmb e;
    public final sgi f;
    public final uyh h;
    public boolean n;
    public boolean r;
    public lhi s;

    public woh(ym7 ym7Var, jmb jmbVar, sgi sgiVar, uyh uyhVar) {
        super((byte) 1);
        this.n = true;
        dvh.i(ym7Var, "MlKitContext can not be null");
        dvh.i(jmbVar, "SubjectSegmenterOptions can not be null");
        this.d = ym7Var.b();
        this.e = jmbVar;
        this.f = sgiVar;
        this.h = uyhVar;
    }

    @Override // vs2
    public final synchronized void h() {
        phi nhiVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((jn7) Tasks.await(new hf4(this.d, hf4.p, jp.g, s75.c).f(new f7i(w, (byte) 1)).addOnFailureListener(new xlf()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                u28.b(this.d, w);
                this.r = true;
            }
            v(o7i.c, elapsedRealtime);
            throw new zm7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            lhi lhiVar = this.s;
            if (lhiVar == null) {
                IBinder b = kw3.c(this.d, kw3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = ohi.a;
                if (b == null) {
                    nhiVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    nhiVar = queryLocalInterface instanceof phi ? (phi) queryLocalInterface : new nhi(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                oz7 oz7Var = new oz7(this.d);
                this.e.getClass();
                jmb jmbVar = this.e;
                lhiVar = ((nhi) nhiVar).Z(oz7Var, new vhi(false, jmbVar.a, jmbVar.b, false, jmbVar.c));
                this.s = lhiVar;
            }
            try {
                lhiVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(lhiVar.c);
                lhiVar.V(obtain, 1);
                v(o7i.b, elapsedRealtime);
            } catch (RemoteException e2) {
                v(o7i.d, elapsedRealtime);
                throw new zm7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(o7i.f, elapsedRealtime);
            throw new zm7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // vs2
    public final synchronized void l() {
        try {
            try {
                lhi lhiVar = this.s;
                if (lhiVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(lhiVar.c);
                    lhiVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            sgi sgiVar = this.f;
            r7i r7iVar = r7i.U4;
            sgiVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (sgiVar.d(r7iVar, elapsedRealtime)) {
                sgiVar.i.put(r7iVar, Long.valueOf(elapsedRealtime));
                rse rseVar = new rse((byte) 4);
                rseVar.d = x6i.b;
                fhg.a(1, new te1(sgiVar, new cz(rseVar, 0), r7iVar, sgiVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // op6
    public final Object u(zw5 zw5Var) {
        hmb hmbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            lhi lhiVar = this.s;
            dvh.h(lhiVar);
            fhi fhiVar = new fhi(-1, zw5Var.b, zw5Var.c, SystemClock.elapsedRealtime(), tbh.a(zw5Var.d));
            Bitmap bitmap = zw5Var.a;
            dvh.h(bitmap);
            try {
                thi Z = lhiVar.Z(new oz7(bitmap), fhiVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        rhi rhiVar = (rhi) obj;
                        float[] fArr = rhiVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new gmb(rhiVar.b, rhiVar.c, rhiVar.d, rhiVar.e, rhiVar.f));
                    }
                }
                w(o7i.b, elapsedRealtime, this.n, zw5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                hmbVar = new hmb(arrayList);
            } catch (RemoteException e) {
                w(o7i.e, elapsedRealtime, this.n, zw5Var, null);
                throw new zm7("Failed to run thin subject segmenter.", e);
            }
        }
        return hmbVar;
    }

    public final void v(o7i o7iVar, long j) {
        this.f.b(new n40(j, this, o7iVar), r7i.S4);
    }

    public final void w(o7i o7iVar, long j, boolean z, zw5 zw5Var, thi thiVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new zff(this, elapsedRealtime, o7iVar, z, zw5Var, thiVar), r7i.T4);
        byte b = 15;
        y7g y7gVar = new y7g(b);
        y7gVar.d = this.e.a();
        y7gVar.b = o7iVar;
        y7gVar.c = Boolean.valueOf(z);
        mug mugVar = new mug(y7gVar);
        r7i r7iVar = r7i.b;
        fhg.a(1, new w5i(this.f, mugVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        uyh uyhVar = this.h;
        short s = o7iVar.a;
        synchronized (uyhVar) {
            AtomicLong atomicLong = (AtomicLong) uyhVar.b;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) uyhVar.b).get() > 1800000) {
                ((hf4) uyhVar.a).i(new hfe(0, Arrays.asList(new qm7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2(uyhVar, elapsedRealtime2, b));
            }
        }
    }
}
