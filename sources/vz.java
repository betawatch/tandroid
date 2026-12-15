// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rxb c;

    public /* synthetic */ vz(Context context, rxb rxbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = rxbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new w8b(this.b, this.c).show();
                break;
            case 1:
                new w8b(this.b, this.c).show();
                break;
            case 2:
                new w8b(this.b, this.c).show();
                break;
            default:
                new w8b(this.b, this.c).show();
                break;
        }
    }
}
