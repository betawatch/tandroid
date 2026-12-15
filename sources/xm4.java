// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                zac zacVar = (zac) obj;
                if (!firebaseMessaging.f.z() || zacVar.g.a() == null) {
                    return;
                }
                synchronized (zacVar) {
                    z = zacVar.f;
                }
                if (z) {
                    return;
                }
                zacVar.e(0L);
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    f5f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
