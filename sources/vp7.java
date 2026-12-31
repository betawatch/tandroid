// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vp7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vp7(int i, k61 k61Var, fyc fycVar, TLObject tLObject, boolean z, boolean z2, sy0[] sy0VarArr) {
        this.e = k61Var;
        this.h = sy0VarArr;
        this.d = i;
        this.b = z;
        this.n = fycVar;
        this.c = z2;
        this.f = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        ds9 ds9Var;
        File file2;
        switch (this.a) {
            case 0:
                ((rq7) this.e).n1((TLObject) this.f, (nq7) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                kt9 kt9Var = (kt9) this.e;
                ds9 ds9Var2 = (ds9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                ht9 ht9Var = (ht9) this.n;
                kt9Var.getClass();
                long nanoTime = System.nanoTime();
                try {
                    ds9Var2.g();
                    kt9Var.o.b("preview output finalized: size=" + ds9Var2.a.length() + ", replace=" + z + ", elapsedMs=" + kt9.i(nanoTime));
                    kt9Var.k();
                    if (z) {
                        kt9Var.D(file3, ds9Var2, kt9Var.S, kt9Var.T, z2, i);
                        file = file3;
                        ds9Var = ds9Var2;
                    } else {
                        file = file3;
                        ds9Var = ds9Var2;
                        try {
                            try {
                                File file4 = ds9Var.a;
                                long j = kt9Var.W;
                                if (j <= 0) {
                                    j = kt9Var.N;
                                }
                                kt9Var.d(ht9Var, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                kt9Var.i.post(new ws9(kt9Var, e, (byte) 0));
                                if (file != null) {
                                    i8i.c(file);
                                }
                                if (z) {
                                    file2 = ds9Var.a;
                                    i8i.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                i8i.c(file);
                            }
                            if (z) {
                                i8i.c(ds9Var.a);
                            }
                            throw th;
                        }
                    }
                    kt9Var.d0 = null;
                    if (file != null) {
                        i8i.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    ds9Var = ds9Var2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    ds9Var = ds9Var2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = ds9Var.a;
                    i8i.c(file2);
                    return;
                }
                return;
            case 2:
                hba hbaVar = (hba) this.e;
                boolean z3 = this.b;
                fac facVar = (fac) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                hbaVar.getMessagesController().Z(arrayList, null, null, facVar.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || facVar == null) ? 0 : facVar.id);
                hbaVar.getMessagesController().E5(z3 ? 1 : 0, facVar.dialog_id, arrayList2);
                hbaVar.getMediaDataController().y0(facVar.dialog_id);
                hbaVar.c0(i2);
                hbaVar.h0(i2, z4);
                return;
            default:
                k61 k61Var = (k61) this.e;
                sy0[] sy0VarArr = (sy0[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                fyc fycVar = (fyc) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                k61Var.setLoading(false);
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                }
                l0b.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    j41.b0(T).V(Collections.singletonList(tLObject), rf6.M0(2131744415, null), pm.X2((!z5 || TextUtils.isEmpty(fycVar.title)) ? (!z6 || TextUtils.isEmpty(fycVar.title)) ? rf6.a0(null, null, 2131744414, rf6.u(fycVar.until_date, false)) : rf6.a0(null, null, 2131744417, rf6.u(fycVar.until_date, false), fycVar.title) : rf6.a0(null, null, 2131744418, rf6.u(fycVar.until_date, false), fycVar.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vp7(rq7 rq7Var, TLObject tLObject, nq7 nq7Var, int i, boolean z, String str, boolean z2) {
        this.e = rq7Var;
        this.f = tLObject;
        this.h = nq7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ vp7(kt9 kt9Var, ds9 ds9Var, boolean z, File file, boolean z2, int i, ht9 ht9Var) {
        this.e = kt9Var;
        this.f = ds9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = ht9Var;
    }

    public /* synthetic */ vp7(hba hbaVar, boolean z, fac facVar, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = hbaVar;
        this.b = z;
        this.f = facVar;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
