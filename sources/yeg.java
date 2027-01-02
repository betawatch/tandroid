// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yeg implements g35, h35 {
    public final /* synthetic */ zeg a;

    public /* synthetic */ yeg(zeg zegVar) {
        this.a = zegVar;
    }

    @Override // g35
    public final void onConnected(Bundle bundle) {
        zeg zegVar = this.a;
        c7i.h(zegVar.L);
        sia siaVar = zegVar.w;
        c7i.h(siaVar);
        siaVar.B(new xeg(zegVar));
    }

    @Override // h35
    public final void onConnectionFailed(ks2 ks2Var) {
        zeg zegVar = this.a;
        ReentrantLock reentrantLock = zegVar.b;
        reentrantLock.lock();
        try {
            if (zegVar.x && !ks2Var.b()) {
                zegVar.g();
                zegVar.c();
            } else {
                zegVar.h(ks2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // g35
    public final void onConnectionSuspended(int i) {
    }
}
