// default package

import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ykd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mld b;

    public /* synthetic */ ykd(mld mldVar, byte b) {
        this.a = b;
        this.b = mldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mld mldVar = this.b;
        switch (b) {
            case 0:
                mf6 mf6Var = mld.i;
                Log.i(mf6Var.a, mf6Var.d("transfer with type = %d has timed out", Integer.valueOf(mldVar.e)));
                mldVar.b(101);
                break;
            default:
                gh9 gh9Var = new gh9((Object) mldVar, (byte) 26);
                oca ocaVar = mldVar.f;
                vye.h(ocaVar);
                ocaVar.a(gh9Var);
                break;
        }
    }
}
