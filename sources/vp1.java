// default package

import android.app.Activity;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp1 implements d66, tm7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ vp1(yv1 yv1Var, String[] strArr, String str, String str2, boolean z, boolean z2, a8 a8Var, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.d = yv1Var;
        this.e = strArr;
        this.a = str;
        this.f = str2;
        this.b = z;
        this.c = z2;
        this.h = a8Var;
        this.n = atomicBoolean;
        this.r = atomicReference;
    }

    @Override // d66
    public final void a(String str) {
        bxb bxbVar;
        boolean z;
        yv1 yv1Var = (yv1) this.d;
        String[] strArr = (String[]) this.e;
        String str2 = (String) this.f;
        a8 a8Var = (a8) this.h;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.n;
        AtomicReference atomicReference = (AtomicReference) this.r;
        strArr[0] = str;
        if (str != null) {
            String str3 = this.a;
            if ((!str.equals(str3) || !strArr[0].equals(str2) || strArr[0].equals("und")) && (((this.b && !zn9.k0().contains(strArr[0])) || ((((bxbVar = yv1Var.e) != null && (bxbVar.has_link || qe2.t0(bxbVar))) || yv1Var.A5.k.fwd_from != null) && ("uk".equals(strArr[0]) || "ru".equals(strArr[0])))) && (!(z = this.c) || LocalTranslate.i(strArr[0]) != null))) {
                a8Var.setVisibility(0);
                if (z) {
                    String str4 = strArr[0];
                    if (!str4.equals(str3)) {
                        str2 = str3;
                    }
                    yv1Var.ec(a8Var, str4, str2);
                }
            }
        }
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // tm7
    public final void n(boolean z) {
        Activity activity = (Activity) this.d;
        bxb bxbVar = (bxb) this.e;
        k2d k2dVar = (k2d) this.f;
        g8c g8cVar = (g8c) this.h;
        e eVar = (e) this.n;
        j5 j5Var = (j5) this.r;
        String str = this.a;
        boolean z2 = this.b;
        boolean z3 = this.c;
        if (z || str == null) {
            ulf.b(k2dVar, bxbVar, str, g8cVar, !z, z2, z3, false, activity, eVar, j5Var, false, false, false);
            return;
        }
        slf slfVar = new slf(activity, bxbVar, k2dVar, bxbVar, str, g8cVar, z2, z3, activity, eVar, j5Var);
        if (eVar != null) {
            eVar.showDialog(slfVar);
        }
    }

    public /* synthetic */ vp1(String str, Activity activity, bxb bxbVar, k2d k2dVar, g8c g8cVar, boolean z, boolean z2, e eVar, j5 j5Var) {
        this.a = str;
        this.d = activity;
        this.e = bxbVar;
        this.f = k2dVar;
        this.h = g8cVar;
        this.b = z;
        this.c = z2;
        this.n = eVar;
        this.r = j5Var;
    }
}
