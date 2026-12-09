// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ iwb c;

    public /* synthetic */ vz(Context context, iwb iwbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = iwbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new o7b(this.b, this.c).show();
                break;
            case 1:
                new o7b(this.b, this.c).show();
                break;
            case 2:
                new o7b(this.b, this.c).show();
                break;
            default:
                new o7b(this.b, this.c).show();
                break;
        }
    }
}
