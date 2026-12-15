// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cyb c;

    public /* synthetic */ vz(Context context, cyb cybVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = cybVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new c9b(this.b, this.c).show();
                break;
            case 1:
                new c9b(this.b, this.c).show();
                break;
            case 2:
                new c9b(this.b, this.c).show();
                break;
            default:
                new c9b(this.b, this.c).show();
                break;
        }
    }
}
