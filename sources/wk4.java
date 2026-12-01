// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                t5c t5cVar = (t5c) obj;
                if (!firebaseMessaging.f.z() || t5cVar.g.a() == null) {
                    return;
                }
                synchronized (t5cVar) {
                    z = t5cVar.f;
                }
                if (z) {
                    return;
                }
                t5cVar.e(0L);
                return;
            default:
                yk2 yk2Var = (yk2) obj;
                if (yk2Var != null) {
                    mze.b(yk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
