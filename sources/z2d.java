// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b61 b;

    public /* synthetic */ z2d(b61 b61Var, byte b) {
        this.a = b;
        this.b = b61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        b61 b61Var = this.b;
        switch (b) {
            case 0:
                ve4.d("wear-auth: /answer send failed: " + exc.getMessage());
                b61Var.setLoading(false);
                break;
            default:
                ve4.d("wear-auth: /token send failed: " + exc.getMessage());
                b61Var.setLoading(false);
                break;
        }
    }
}
