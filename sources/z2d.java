// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a61 b;

    public /* synthetic */ z2d(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        a61 a61Var = this.b;
        switch (b) {
            case 0:
                ve4.d("wear-auth: /answer send failed: " + exc.getMessage());
                a61Var.setLoading(false);
                break;
            default:
                ve4.d("wear-auth: /token send failed: " + exc.getMessage());
                a61Var.setLoading(false);
                break;
        }
    }
}
