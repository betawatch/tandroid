// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
