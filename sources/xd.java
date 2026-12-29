// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
