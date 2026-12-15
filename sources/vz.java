// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ayb c;

    public /* synthetic */ vz(Context context, ayb aybVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = aybVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new a9b(this.b, this.c).show();
                break;
            case 1:
                new a9b(this.b, this.c).show();
                break;
            case 2:
                new a9b(this.b, this.c).show();
                break;
            default:
                new a9b(this.b, this.c).show();
                break;
        }
    }
}
