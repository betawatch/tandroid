// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ w0d(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                ed4.d("wear-auth: /answer send failed: " + exc.getMessage());
                d51Var.setLoading(false);
                break;
            default:
                ed4.d("wear-auth: /token send failed: " + exc.getMessage());
                d51Var.setLoading(false);
                break;
        }
    }
}
