// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class xqe {
    public final sa4[] a;
    public final boolean b;
    public final char c;

    /* JADX WARN: Multi-variable type inference failed */
    public xqe(sa4[] sa4VarArr, boolean z, int i) {
        this.a = sa4VarArr;
        boolean z2 = false;
        if (sa4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static wqe b() {
        wqe wqeVar = new wqe();
        wqeVar.b = true;
        wqeVar.d = (char) 0;
        return wqeVar;
    }

    public abstract void c(w45 w45Var, TaskCompletionSource taskCompletionSource);
}
