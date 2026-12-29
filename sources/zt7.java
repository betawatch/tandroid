// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class zt7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ zt7(int i, w61 w61Var, itc itcVar, TLObject tLObject, boolean z, boolean z2, dz0[] dz0VarArr) {
        this.e = w61Var;
        this.h = dz0VarArr;
        this.d = i;
        this.b = z;
        this.n = itcVar;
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
        cy9 cy9Var;
        File file2;
        switch (this.a) {
            case 0:
                ((xu7) this.e).n1((TLObject) this.f, (tu7) this.h, this.d, this.b, (String) this.n, this.c);
                return;
            case 1:
                iz9 iz9Var = (iz9) this.e;
                cy9 cy9Var2 = (cy9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                boolean z2 = this.c;
                int i = this.d;
                fz9 fz9Var = (fz9) this.n;
                iz9Var.getClass();
                long nanoTime = System.nanoTime();
                try {
                    cy9Var2.g();
                    iz9Var.o.b("preview output finalized: size=" + cy9Var2.a.length() + ", replace=" + z + ", elapsedMs=" + iz9.i(nanoTime));
                    iz9Var.k();
                    if (z) {
                        iz9Var.D(file3, cy9Var2, iz9Var.S, iz9Var.T, z2, i);
                        file = file3;
                        cy9Var = cy9Var2;
                    } else {
                        file = file3;
                        cy9Var = cy9Var2;
                        try {
                            try {
                                File file4 = cy9Var.a;
                                long j = iz9Var.W;
                                if (j <= 0) {
                                    j = iz9Var.N;
                                }
                                iz9Var.d(fz9Var, file4, j, true);
                            } catch (Exception e) {
                                e = e;
                                iz9Var.i.post(new vy9(iz9Var, e, (byte) 0));
                                if (file != null) {
                                    g0i.c(file);
                                }
                                if (z) {
                                    file2 = cy9Var.a;
                                    g0i.c(file2);
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (file != null) {
                                g0i.c(file);
                            }
                            if (z) {
                                g0i.c(cy9Var.a);
                            }
                            throw th;
                        }
                    }
                    iz9Var.d0 = null;
                    if (file != null) {
                        g0i.c(file);
                    }
                } catch (Exception e2) {
                    e = e2;
                    file = file3;
                    cy9Var = cy9Var2;
                } catch (Throwable th2) {
                    th = th2;
                    file = file3;
                    cy9Var = cy9Var2;
                    if (file != null) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file2 = cy9Var.a;
                    g0i.c(file2);
                    return;
                }
                return;
            case 2:
                oha ohaVar = (oha) this.e;
                boolean z3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i2 = this.d;
                ohaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z4 ? 1 : 0, false, 0L, null, 0, !z4 && z3, (!z3 || message == null) ? 0 : message.id);
                ohaVar.getMessagesController().E5(z3 ? 1 : 0, message.dialog_id, arrayList2);
                ohaVar.getMediaDataController().y0(message.dialog_id);
                ohaVar.c0(i2);
                ohaVar.h0(i2, z4);
                return;
            default:
                w61 w61Var = (w61) this.e;
                dz0[] dz0VarArr = (dz0[]) this.h;
                int i3 = this.d;
                boolean z5 = this.b;
                itc itcVar = (itc) this.n;
                boolean z6 = this.c;
                TLObject tLObject = (TLObject) this.f;
                w61Var.setLoading(false);
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                h7b.v(i3, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    v41.b0(T).V(Collections.singletonList(tLObject), fj6.M0(2131744417, null), nm.X2((!z5 || TextUtils.isEmpty(itcVar.title)) ? (!z6 || TextUtils.isEmpty(itcVar.title)) ? fj6.a0(null, null, 2131744416, fj6.u(itcVar.until_date, false)) : fj6.a0(null, null, 2131744419, fj6.u(itcVar.until_date, false), itcVar.title) : fj6.a0(null, null, 2131744420, fj6.u(itcVar.until_date, false), itcVar.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ zt7(xu7 xu7Var, TLObject tLObject, tu7 tu7Var, int i, boolean z, String str, boolean z2) {
        this.e = xu7Var;
        this.f = tLObject;
        this.h = tu7Var;
        this.d = i;
        this.b = z;
        this.n = str;
        this.c = z2;
    }

    public /* synthetic */ zt7(iz9 iz9Var, cy9 cy9Var, boolean z, File file, boolean z2, int i, fz9 fz9Var) {
        this.e = iz9Var;
        this.f = cy9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = fz9Var;
    }

    public /* synthetic */ zt7(oha ohaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = ohaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
