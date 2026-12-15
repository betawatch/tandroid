// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ xm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                xac xacVar = (xac) obj;
                if (!firebaseMessaging.f.z() || xacVar.g.a() == null) {
                    return;
                }
                synchronized (xacVar) {
                    z = xacVar.f;
                }
                if (z) {
                    return;
                }
                xacVar.e(0L);
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    d5f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
