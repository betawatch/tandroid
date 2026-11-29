// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ymb {
    public final da4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public ymb(da4[] da4VarArr, boolean z, int i) {
        this.a = da4VarArr;
        boolean z2 = false;
        if (da4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static xmb b() {
        xmb xmbVar = new xmb();
        xmbVar.b = true;
        xmbVar.d = (char) 0;
        return xmbVar;
    }

    public abstract void c(w15 w15Var, TaskCompletionSource taskCompletionSource);
}
