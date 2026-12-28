// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class yee {
    public final sc4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public yee(sc4[] sc4VarArr, boolean z, int i) {
        this.a = sc4VarArr;
        boolean z2 = false;
        if (sc4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static xee b() {
        xee xeeVar = new xee();
        xeeVar.b = true;
        xeeVar.d = (char) 0;
        return xeeVar;
    }

    public abstract void c(p75 p75Var, TaskCompletionSource taskCompletionSource);
}
