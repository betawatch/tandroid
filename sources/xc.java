// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xc implements AdapterView.OnItemClickListener {
    public final /* synthetic */ bd a;
    public final /* synthetic */ yc b;

    public xc(yc ycVar, bd bdVar) {
        this.b = ycVar;
        this.a = bdVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        yc ycVar = this.b;
        DialogInterface.OnClickListener onClickListener = ycVar.j;
        bd bdVar = this.a;
        onClickListener.onClick(bdVar.b, i);
        if (ycVar.l) {
            return;
        }
        bdVar.b.dismiss();
    }
}
