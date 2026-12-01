// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ atb c;

    public /* synthetic */ wy(Context context, atb atbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = atbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new d4b(this.b, this.c).show();
                break;
            case 1:
                new d4b(this.b, this.c).show();
                break;
            case 2:
                new d4b(this.b, this.c).show();
                break;
            default:
                new d4b(this.b, this.c).show();
                break;
        }
    }
}
