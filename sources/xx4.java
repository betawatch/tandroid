// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xx4 implements m3b {
    public final ckf a;
    public final TaskCompletionSource b;

    public xx4(ckf ckfVar, TaskCompletionSource taskCompletionSource) {
        this.a = ckfVar;
        this.b = taskCompletionSource;
    }

    @Override // m3b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // m3b
    public final boolean b(fc0 fc0Var) {
        if (fc0Var.b == 4 && !this.a.a(fc0Var)) {
            String str = fc0Var.c;
            if (str != null) {
                this.b.setResult(new wb0(fc0Var.e, fc0Var.f, str));
                return true;
            }
            scg.i("Null token");
        }
        return false;
    }
}
