// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wca implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bda b;

    public /* synthetic */ wca(bda bdaVar, byte b) {
        this.a = b;
        this.b = bdaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bda bdaVar = this.b;
        switch (b) {
            case 0:
                bdaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                bdaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
