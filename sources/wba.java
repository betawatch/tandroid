// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wba implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bca b;

    public /* synthetic */ wba(bca bcaVar, byte b) {
        this.a = b;
        this.b = bcaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bca bcaVar = this.b;
        switch (b) {
            case 0:
                bcaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                bcaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
