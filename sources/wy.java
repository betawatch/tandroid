// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ysb c;

    public /* synthetic */ wy(Context context, ysb ysbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = ysbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new c4b(this.b, this.c).show();
                break;
            case 1:
                new c4b(this.b, this.c).show();
                break;
            case 2:
                new c4b(this.b, this.c).show();
                break;
            default:
                new c4b(this.b, this.c).show();
                break;
        }
    }
}
