// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v4d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g61 b;

    public /* synthetic */ v4d(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                if4.d("wear-auth: /answer send failed: " + exc.getMessage());
                g61Var.setLoading(false);
                break;
            default:
                if4.d("wear-auth: /token send failed: " + exc.getMessage());
                g61Var.setLoading(false);
                break;
        }
    }
}
