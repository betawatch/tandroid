// default package

import android.app.Activity;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo1 implements p06, yf7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wo1(ku1 ku1Var, String[] strArr, String str, String str2, boolean z, boolean z2, c8 c8Var, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.d = ku1Var;
        this.e = strArr;
        this.a = str;
        this.f = str2;
        this.b = z;
        this.c = z2;
        this.h = c8Var;
        this.n = atomicBoolean;
        this.r = atomicReference;
    }

    @Override // p06
    public final void a(String str) {
        jlb jlbVar;
        boolean z;
        ku1 ku1Var = (ku1) this.d;
        String[] strArr = (String[]) this.e;
        String str2 = (String) this.f;
        c8 c8Var = (c8) this.h;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.n;
        AtomicReference atomicReference = (AtomicReference) this.r;
        strArr[0] = str;
        if (str != null) {
            String str3 = this.a;
            if ((!str.equals(str3) || !strArr[0].equals(str2) || strArr[0].equals("und")) && (((this.b && !re9.i0().contains(strArr[0])) || ((((jlbVar = ku1Var.e) != null && (jlbVar.has_link || lc2.t0(jlbVar))) || ku1Var.A5.k.fwd_from != null) && ("uk".equals(strArr[0]) || "ru".equals(strArr[0])))) && (!(z = this.c) || LocalTranslate.i(strArr[0]) != null))) {
                c8Var.setVisibility(0);
                if (z) {
                    String str4 = strArr[0];
                    if (!str4.equals(str3)) {
                        str2 = str3;
                    }
                    ku1Var.ec(c8Var, str4, str2);
                }
            }
        }
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // yf7
    public final void o(boolean z) {
        Activity activity = (Activity) this.d;
        jlb jlbVar = (jlb) this.e;
        w8d w8dVar = (w8d) this.f;
        r2c r2cVar = (r2c) this.h;
        e eVar = (e) this.n;
        l5 l5Var = (l5) this.r;
        String str = this.a;
        boolean z2 = this.b;
        boolean z3 = this.c;
        if (z || str == null) {
            efi.b(w8dVar, jlbVar, str, r2cVar, !z, z2, z3, false, activity, eVar, l5Var, false, false, false);
            return;
        }
        utf utfVar = new utf(activity, jlbVar, w8dVar, jlbVar, str, r2cVar, z2, z3, activity, eVar, l5Var);
        if (eVar != null) {
            eVar.showDialog(utfVar);
        }
    }

    public /* synthetic */ wo1(String str, Activity activity, jlb jlbVar, w8d w8dVar, r2c r2cVar, boolean z, boolean z2, e eVar, l5 l5Var) {
        this.a = str;
        this.d = activity;
        this.e = jlbVar;
        this.f = w8dVar;
        this.h = r2cVar;
        this.b = z;
        this.c = z2;
        this.n = eVar;
        this.r = l5Var;
    }
}
