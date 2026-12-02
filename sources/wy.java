// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
