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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xzh extends ok6 {
    public static final a94[] w = {lx7.c};
    public static final cj2 x = cj2.c;
    public final Context d;
    public final ybb e;
    public final qri f;
    public final slg h;
    public boolean n;
    public boolean r;
    public jsi s;

    public xzh(ih7 ih7Var, ybb ybbVar, qri qriVar, slg slgVar) {
        super((byte) 1);
        this.n = true;
        c7i.i(ih7Var, "MlKitContext can not be null");
        c7i.i(ybbVar, "SubjectSegmenterOptions can not be null");
        this.d = ih7Var.b();
        this.e = ybbVar;
        this.f = qriVar;
        this.h = slgVar;
    }

    @Override // kq2
    public final synchronized void h() {
        nsi lsiVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((th7) Tasks.await(new mb4(this.d, mb4.p, lp.g, c35.c).f(new fii(w, (byte) 1)).addOnFailureListener(new sxf()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                lx7.b(this.d, w);
                this.r = true;
            }
            w(oii.c, elapsedRealtime);
            throw new jh7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            jsi jsiVar = this.s;
            if (jsiVar == null) {
                IBinder b = lt3.c(this.d, lt3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = msi.a;
                if (b == null) {
                    lsiVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    lsiVar = queryLocalInterface instanceof nsi ? (nsi) queryLocalInterface : new lsi(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                xt7 xt7Var = new xt7(this.d);
                this.e.getClass();
                ybb ybbVar = this.e;
                jsiVar = ((lsi) lsiVar).Z(xt7Var, new tsi(false, ybbVar.a, ybbVar.b, false, ybbVar.c));
                this.s = jsiVar;
            }
            try {
                jsiVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(jsiVar.c);
                jsiVar.V(obtain, 1);
                w(oii.b, elapsedRealtime);
            } catch (RemoteException e2) {
                w(oii.d, elapsedRealtime);
                throw new jh7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            w(oii.f, elapsedRealtime);
            throw new jh7("Failed to load subject segmentation module", e3);
        }
    }

    @Override // kq2
    public final synchronized void m() {
        try {
            try {
                jsi jsiVar = this.s;
                if (jsiVar != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(jsiVar.c);
                    jsiVar.V(obtain, 2);
                }
                this.s = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.n = true;
            qri qriVar = this.f;
            rii riiVar = rii.U4;
            qriVar.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (qriVar.d(riiVar, elapsedRealtime)) {
                qriVar.i.put(riiVar, Long.valueOf(elapsedRealtime));
                s4f s4fVar = new s4f((byte) 4);
                s4fVar.d = xhi.b;
                zlg.a(1, new zd1(qriVar, new xy(s4fVar, 0), riiVar, qriVar.c(), (byte) 5));
            }
        } finally {
            this.s = null;
        }
    }

    @Override // ok6
    public final Object v(tr5 tr5Var) {
        wbb wbbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            jsi jsiVar = this.s;
            c7i.h(jsiVar);
            dsi dsiVar = new dsi(-1, tr5Var.b, tr5Var.c, SystemClock.elapsedRealtime(), eoh.a(tr5Var.d));
            Bitmap bitmap = tr5Var.a;
            c7i.h(bitmap);
            try {
                rsi Z = jsiVar.Z(new xt7(bitmap), dsiVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        psi psiVar = (psi) obj;
                        float[] fArr = psiVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new vbb(psiVar.b, psiVar.c, psiVar.d, psiVar.e, psiVar.f));
                    }
                }
                x(oii.b, elapsedRealtime, this.n, tr5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                wbbVar = new wbb(arrayList);
            } catch (RemoteException e) {
                x(oii.e, elapsedRealtime, this.n, tr5Var, null);
                throw new jh7("Failed to run thin subject segmenter.", e);
            }
        }
        return wbbVar;
    }

    public final void w(oii oiiVar, long j) {
        this.f.b(new h40(j, this, oiiVar), rii.S4);
    }

    public final void x(oii oiiVar, long j, boolean z, tr5 tr5Var, rsi rsiVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new yrf(this, elapsedRealtime, oiiVar, z, tr5Var, rsiVar), rii.T4);
        mlf mlfVar = new mlf((byte) 22);
        mlfVar.d = this.e.a();
        mlfVar.b = oiiVar;
        mlfVar.c = Boolean.valueOf(z);
        o5h o5hVar = new o5h(mlfVar);
        rii riiVar = rii.b;
        zlg.a(1, new vgi(this.f, o5hVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        slg slgVar = this.h;
        short s = oiiVar.a;
        synchronized (slgVar) {
            AtomicLong atomicLong = (AtomicLong) slgVar.b;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - ((AtomicLong) slgVar.b).get() > 1800000) {
                ((mb4) slgVar.a).i(new kre(0, Arrays.asList(new ah7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mg2((Object) slgVar, elapsedRealtime2, (byte) 15));
            }
        }
    }
}
