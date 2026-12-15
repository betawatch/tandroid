// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ytb {
    public final xb4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public ytb(xb4[] xb4VarArr, boolean z, int i) {
        this.a = xb4VarArr;
        boolean z2 = false;
        if (xb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static xtb b() {
        xtb xtbVar = new xtb();
        xtbVar.b = true;
        xtbVar.d = (char) 0;
        return xtbVar;
    }

    public abstract void c(y55 y55Var, TaskCompletionSource taskCompletionSource);
}
