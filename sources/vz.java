// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ yxb c;

    public /* synthetic */ vz(Context context, yxb yxbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = yxbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new z8b(this.b, this.c).show();
                break;
            case 1:
                new z8b(this.b, this.c).show();
                break;
            case 2:
                new z8b(this.b, this.c).show();
                break;
            default:
                new z8b(this.b, this.c).show();
                break;
        }
    }
}
