// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class wk4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ wk4(FirebaseMessaging firebaseMessaging, byte b) {
        this.a = b;
        this.b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z;
        byte b = this.a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (b) {
            case 0:
                v5c v5cVar = (v5c) obj;
                if (!firebaseMessaging.f.z() || v5cVar.g.a() == null) {
                    return;
                }
                synchronized (v5cVar) {
                    z = v5cVar.f;
                }
                if (z) {
                    return;
                }
                v5cVar.e(0L);
                return;
            default:
                yk2 yk2Var = (yk2) obj;
                if (yk2Var != null) {
                    nze.b(yk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
