// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w2a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3a b;

    public /* synthetic */ w2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b3a b3aVar = this.b;
        switch (b) {
            case 0:
                b3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                b3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
