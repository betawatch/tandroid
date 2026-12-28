// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xd implements AdapterView.OnItemClickListener {
    public final /* synthetic */ be a;
    public final /* synthetic */ yd b;

    public xd(yd ydVar, be beVar) {
        this.b = ydVar;
        this.a = beVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        yd ydVar = this.b;
        DialogInterface.OnClickListener onClickListener = ydVar.j;
        be beVar = this.a;
        onClickListener.onClick(beVar.b, i);
        if (ydVar.l) {
            return;
        }
        beVar.b.dismiss();
    }
}
