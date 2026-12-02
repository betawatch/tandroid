// default package

import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class vnd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jod b;

    public /* synthetic */ vnd(jod jodVar, byte b) {
        this.a = b;
        this.b = jodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jod jodVar = this.b;
        switch (b) {
            case 0:
                oh6 oh6Var = jod.i;
                Log.i(oh6Var.a, oh6Var.d("transfer with type = %d has timed out", Integer.valueOf(jodVar.e)));
                jodVar.b(101);
                break;
            default:
                jc9 jc9Var = new jc9(jodVar, (byte) 28);
                zea zeaVar = jodVar.f;
                x1f.h(zeaVar);
                zeaVar.a(jc9Var);
                break;
        }
    }
}
