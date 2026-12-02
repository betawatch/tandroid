// default package

import android.util.Log;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
